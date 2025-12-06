#!/usr/bin/env python3
import os
import sys
import json
import pathlib
import subprocess
import textwrap
import http.client

ROOT = pathlib.Path(__file__).resolve().parents[1]  # repo root
SRC_MAIN = ROOT / "src" / "main" / "java"
SRC_TEST = ROOT / "src" / "test" / "java"
PROMPT_TEMPLATE = ROOT / "tools" / "prompt_template.txt"

OLLAMA_HOST = os.environ.get("OLLAMA_HOST", "localhost")
OLLAMA_PORT = int(os.environ.get("OLLAMA_PORT", 11434))
MODEL_NAME = os.environ.get("MODEL_NAME", "qwen2.5-coder:7b")


def fail(msg: str, code: int = 1):
    print(f"[ERROR] {msg}", file=sys.stderr)
    sys.exit(code)


def fqcn_to_path(fqcn: str, src_root: pathlib.Path) -> pathlib.Path:
    # com.example.Foo -> src_root/com/example/Foo.java
    parts = fqcn.split(".")
    return src_root.joinpath(*parts[:-1], f"{parts[-1]}.java")


def fqcn_to_test_path(fqcn: str, src_root: pathlib.Path) -> pathlib.Path:
    parts = fqcn.split(".")
    cls = parts[-1] + "Test"
    return src_root.joinpath(*parts[:-1], f"{cls}.java")


def load_prompt_template() -> str:
    if not PROMPT_TEMPLATE.exists():
        fail(f"prompt_template.txt not found at {PROMPT_TEMPLATE}")
    return PROMPT_TEMPLATE.read_text(encoding="utf-8")


def build_prompt(template: str, fqcn: str, source_code: str) -> str:
    # You can add more context later (e.g. interfaces, DTOs) if needed
    return textwrap.dedent(f"""
    {template}

    Class under test: {fqcn}

    Source code:
    ```java
    {source_code}
    ```

    Now generate the complete JUnit 5 test class.
    """)


def call_ollama(prompt: str) -> str:
    conn = http.client.HTTPConnection(OLLAMA_HOST, OLLAMA_PORT, timeout=300)
    payload = {
        "model": MODEL_NAME,
        "prompt": prompt,
        "stream": False,
    }
    conn.request("POST", "/api/generate", body=json.dumps(payload), headers={
        "Content-Type": "application/json"
    })
    resp = conn.getresponse()
    if resp.status != 200:
        fail(f"Ollama responded with status {resp.status}: {resp.read().decode('utf-8')}")
    data = json.loads(resp.read().decode("utf-8"))
    # Ollama /api/generate returns {"response": "..."} by default
    return data.get("response", "")


def main():
    if len(sys.argv) < 2:
        fail("Usage: generate_test.py <FullyQualifiedClassName>")

    fqcn = sys.argv[1].strip()
    src_path = fqcn_to_path(fqcn, SRC_MAIN)
    if not src_path.exists():
        fail(f"Source file not found for {fqcn}: {src_path}")

    source_code = src_path.read_text(encoding="utf-8")
    template = load_prompt_template()
    prompt = build_prompt(template, fqcn, source_code)

    print(f"[INFO] Generating test for {fqcn} using model {MODEL_NAME} ...")
    test_code = call_ollama(prompt)

    test_path = fqcn_to_test_path(fqcn, SRC_TEST)
    test_path.parent.mkdir(parents=True, exist_ok=True)
    test_path.write_text(test_code.strip() + "\n", encoding="utf-8")
    print(f"[OK] Wrote test: {test_path}")


if __name__ == "__main__":
    main()