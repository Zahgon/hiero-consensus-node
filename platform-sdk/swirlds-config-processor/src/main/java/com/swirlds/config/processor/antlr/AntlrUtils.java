// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.processor.antlr;

import com.swirlds.config.processor.ConfigDataRecordDefinition;
import com.swirlds.config.processor.antlr.generated.JavaLexer;
import com.swirlds.config.processor.antlr.generated.JavaParser;
import com.swirlds.config.processor.antlr.generated.JavaParser.AnnotationContext;
import com.swirlds.config.processor.antlr.generated.JavaParser.ClassOrInterfaceModifierContext;
import com.swirlds.config.processor.antlr.generated.JavaParser.CompilationUnitContext;
import com.swirlds.config.processor.antlr.generated.JavaParser.ElementValueContext;
import com.swirlds.config.processor.antlr.generated.JavaParser.ImportDeclarationContext;
import com.swirlds.config.processor.antlr.generated.JavaParser.RecordComponentContext;
import com.swirlds.config.processor.antlr.generated.JavaParser.RecordDeclarationContext;
import com.swirlds.config.processor.antlr.generated.JavaParser.TypeDeclarationContext;
import com.swirlds.config.processor.antlr.generated.JavadocLexer;
import com.swirlds.config.processor.antlr.generated.JavadocParser;
import com.swirlds.config.processor.antlr.generated.JavadocParser.BlockTagContext;
import com.swirlds.config.processor.antlr.generated.JavadocParser.DocumentationContentContext;
import com.swirlds.config.processor.antlr.generated.JavadocParser.DocumentationContext;
import com.swirlds.config.processor.antlr.generated.JavadocParser.TagSectionContext;
import edu.umd.cs.findbugs.annotations.NonNull;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.RuleContext;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 * Utils for antlr4 parsing of Java source code
 */
public final class AntlrUtils {

    public static final String JAVADOC_PARAM = "param";

    public static final String ANNOTATION_VALUE_PROPERTY_NAME = "value";

    private AntlrUtils() {
    }

    @NonNull
    public static List<AnnotationContext> getAllAnnotations(@NonNull final RecordDeclarationContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static List<AnnotationContext> getAllAnnotations(@NonNull RecordComponentContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static <A extends Annotation> Optional<AnnotationContext> findAnnotationOfType(@NonNull final Class<A> annotation, @NonNull final List<AnnotationContext> annotations, @NonNull final String packageName, @NonNull final List<String> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Checks if the annotationContext is a valid usage of the annotation.
     *
     * @param annotationContext the annotation context
     * @param annotation        the annotation class
     * @param packageName       the package name of the context in that all contexts life in
     * @param imports           the imports of the context in that all contexts life in
     * @param <A>               the annotation type
     * @return true if the annotation is valid
     */
    private static <A extends Annotation> boolean isValid(@NonNull final AnnotationContext annotationContext, @NonNull final Class<A> annotation, @NonNull final String packageName, @NonNull final List<String> imports) {
        Objects.requireNonNull(annotationContext, "annotationContext must not be null");
        Objects.requireNonNull(annotation, "annotation must not be null");
        Objects.requireNonNull(packageName, "packageName must not be null");
        Objects.requireNonNull(imports, "imports must not be null");
        return imports.contains(annotation.getName()) || annotationContext.qualifiedName().getText().equals(annotation.getName()) || annotationContext.qualifiedName().getText().equals(packageName + "." + annotation.getSimpleName());
    }

    @NonNull
    public static CompilationUnitContext getCompilationUnit(@NonNull final ParserRuleContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static List<String> getImports(@NonNull final ParserRuleContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static String getPackage(@NonNull final ParserRuleContext ctx) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Optional<String> getAnnotationValue(@NonNull final AnnotationContext annotationContext, @NonNull final String identifier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isJavaDocNode(@NonNull final ParseTree node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<RecordDeclarationContext> getRecordDeclarationContext(@NonNull final CompilationUnitContext compilationUnitContext) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @NonNull
    public static Map<String, String> getJavaDocParams(@NonNull String rawDocContent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String extractFullText(@NonNull final BlockTagContext c) {
        final String[] split = c.getText().trim().split("\n \\*");
        final String result = Arrays.stream(split).map(String::trim).filter(s -> !s.isBlank()).reduce((a, b) -> a + " " + b).orElse("");
        if (result.startsWith("@param")) {
            return result.substring("@param".length()).trim();
        }
        return result.trim();
    }

    public static CompilationUnitContext parse(@NonNull final String fileContent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
