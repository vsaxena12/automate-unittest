package com.automate.unittest.tools;

import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.symbolsolver.JavaSymbolSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.CombinedTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.JavaParserTypeSolver;
import com.github.javaparser.symbolsolver.resolution.typesolvers.ReflectionTypeSolver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Small helper to scan the codebase and print
 * classes, methods, and field types (dependencies).
 */
public class JavaCodeAnalyzer {

    public static void main(String[] args) throws IOException {
        // Root of your main source code
        Path srcRoot = Paths.get("src/main/java");

        // --- Configure JavaParser + Symbol Solver ---
        CombinedTypeSolver typeSolver = new CombinedTypeSolver();
        typeSolver.add(new ReflectionTypeSolver());      // JDK classes
        typeSolver.add(new JavaParserTypeSolver(srcRoot.toFile())); // your project classes

        ParserConfiguration config = new ParserConfiguration()
                .setSymbolResolver(new JavaSymbolSolver(typeSolver));

        StaticJavaParser.setConfiguration(config);

        // Walk all .java files under src/main/java
        Files.walk(srcRoot)
                .filter(p -> p.toString().endsWith(".java"))
                .forEach(JavaCodeAnalyzer::analyzeFile);
    }

    private static void analyzeFile(Path path) {
        try {
            CompilationUnit cu = StaticJavaParser.parse(path);

            cu.findAll(ClassOrInterfaceDeclaration.class).forEach(clazz -> {
                String fqcn = getFullyQualifiedName(clazz);
                System.out.println("==================================================");
                System.out.println("Class: " + fqcn);

                // Fields (dependencies: what this class holds)
                for (FieldDeclaration field : clazz.getFields()) {
                    String fieldType = field.getElementType().asString();
                    String fieldNames = field.getVariables().toString();
                    System.out.println("  Field: " + fieldType + " " + fieldNames);
                }

                // Methods (signatures)
                for (MethodDeclaration method : clazz.getMethods()) {
                    System.out.println("  Method: " + method.getDeclarationAsString(false, false, false));
                }

                System.out.println();
            });

        } catch (Exception e) {
            System.err.println("Failed to parse: " + path + " -> " + e.getMessage());
        }
    }

    private static String getFullyQualifiedName(ClassOrInterfaceDeclaration clazz) {
        return clazz.getFullyQualifiedName().orElse(clazz.getNameAsString());
    }
}