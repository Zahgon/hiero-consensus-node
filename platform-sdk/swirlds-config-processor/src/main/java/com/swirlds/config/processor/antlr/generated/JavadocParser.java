// SPDX-License-Identifier: Apache-2.0
package com.swirlds.config.processor.antlr.generated;

import java.util.List;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;

@SuppressWarnings({ "all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue" })
public class JavadocParser extends Parser {

    static {
        RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION);
    }

    protected static final DFA[] _decisionToDFA;

    protected static final PredictionContextCache _sharedContextCache = new PredictionContextCache();

    public static final int NAME = 1, NEWLINE = 2, SPACE = 3, TEXT_CONTENT = 4, AT = 5, STAR = 6, SLASH = 7, JAVADOC_START = 8, JAVADOC_END = 9, INLINE_TAG_START = 10, BRACE_OPEN = 11, BRACE_CLOSE = 12;

    public static final int RULE_documentation = 0, RULE_documentationContent = 1, RULE_skipWhitespace = 2, RULE_description = 3, RULE_descriptionLine = 4, RULE_descriptionLineStart = 5, RULE_descriptionLineNoSpaceNoAt = 6, RULE_descriptionLineElement = 7, RULE_descriptionLineText = 8, RULE_descriptionNewline = 9, RULE_tagSection = 10, RULE_blockTag = 11, RULE_blockTagName = 12, RULE_blockTagContent = 13, RULE_blockTagText = 14, RULE_blockTagTextElement = 15, RULE_inlineTag = 16, RULE_inlineTagName = 17, RULE_inlineTagContent = 18, RULE_braceExpression = 19, RULE_braceContent = 20, RULE_braceText = 21;

    private static String[] makeRuleNames() {
        return new String[] { "documentation", "documentationContent", "skipWhitespace", "description", "descriptionLine", "descriptionLineStart", "descriptionLineNoSpaceNoAt", "descriptionLineElement", "descriptionLineText", "descriptionNewline", "tagSection", "blockTag", "blockTagName", "blockTagContent", "blockTagText", "blockTagTextElement", "inlineTag", "inlineTagName", "inlineTagContent", "braceExpression", "braceContent", "braceText" };
    }

    public static final String[] ruleNames = makeRuleNames();

    private static String[] makeLiteralNames() {
        return new String[] { null, null, null, null, null, "'@'", "'*'", "'/'", null, null, "'{@'", "'{'", "'}'" };
    }

    private static final String[] _LITERAL_NAMES = makeLiteralNames();

    private static String[] makeSymbolicNames() {
        return new String[] { null, "NAME", "NEWLINE", "SPACE", "TEXT_CONTENT", "AT", "STAR", "SLASH", "JAVADOC_START", "JAVADOC_END", "INLINE_TAG_START", "BRACE_OPEN", "BRACE_CLOSE" };
    }

    private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();

    public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

    /**
     * @deprecated Use {@link #VOCABULARY} instead.
     */
    @Deprecated
    public static final String[] tokenNames;

    static {
        tokenNames = new String[_SYMBOLIC_NAMES.length];
        for (int i = 0; i < tokenNames.length; i++) {
            tokenNames[i] = VOCABULARY.getLiteralName(i);
            if (tokenNames[i] == null) {
                tokenNames[i] = VOCABULARY.getSymbolicName(i);
            }
            if (tokenNames[i] == null) {
                tokenNames[i] = "<INVALID>";
            }
        }
    }

    @Override
    @Deprecated
    public String[] getTokenNames() {
        return tokenNames;
    }

    @Override
    public Vocabulary getVocabulary() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getGrammarFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String[] getRuleNames() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getSerializedATN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ATN getATN() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavadocParser(TokenStream input) {
        super(input);
        _interp = new ParserATNSimulator(this, _ATN, _decisionToDFA, _sharedContextCache);
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DocumentationContext extends ParserRuleContext {

        public TerminalNode EOF() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode JAVADOC_START() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DocumentationContentContext documentationContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode JAVADOC_END() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<SkipWhitespaceContext> skipWhitespace() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SkipWhitespaceContext skipWhitespace(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DocumentationContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DocumentationContext documentation() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DocumentationContentContext extends ParserRuleContext {

        public DescriptionContext description() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<SkipWhitespaceContext> skipWhitespace() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SkipWhitespaceContext skipWhitespace(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TagSectionContext tagSection() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<TerminalNode> NEWLINE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NEWLINE(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DocumentationContentContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DocumentationContentContext documentationContent() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class SkipWhitespaceContext extends ParserRuleContext {

        public TerminalNode SPACE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NEWLINE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public SkipWhitespaceContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final SkipWhitespaceContext skipWhitespace() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DescriptionContext extends ParserRuleContext {

        public List<DescriptionLineContext> descriptionLine() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineContext descriptionLine(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<DescriptionNewlineContext> descriptionNewline() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionNewlineContext descriptionNewline(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DescriptionContext description() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DescriptionLineContext extends ParserRuleContext {

        public DescriptionLineStartContext descriptionLineStart() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<DescriptionLineElementContext> descriptionLineElement() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineElementContext descriptionLineElement(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineTagContext inlineTag() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DescriptionLineContext descriptionLine() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DescriptionLineStartContext extends ParserRuleContext {

        public List<TerminalNode> SPACE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SPACE(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<DescriptionLineNoSpaceNoAtContext> descriptionLineNoSpaceNoAt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineNoSpaceNoAtContext descriptionLineNoSpaceNoAt(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<TerminalNode> AT() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode AT(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineStartContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DescriptionLineStartContext descriptionLineStart() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DescriptionLineNoSpaceNoAtContext extends ParserRuleContext {

        public TerminalNode TEXT_CONTENT() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NAME() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode STAR() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SLASH() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode BRACE_OPEN() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode BRACE_CLOSE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineNoSpaceNoAtContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DescriptionLineNoSpaceNoAtContext descriptionLineNoSpaceNoAt() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DescriptionLineElementContext extends ParserRuleContext {

        public InlineTagContext inlineTag() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineTextContext descriptionLineText() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineElementContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DescriptionLineElementContext descriptionLineElement() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DescriptionLineTextContext extends ParserRuleContext {

        public List<DescriptionLineNoSpaceNoAtContext> descriptionLineNoSpaceNoAt() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineNoSpaceNoAtContext descriptionLineNoSpaceNoAt(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<TerminalNode> SPACE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SPACE(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<TerminalNode> AT() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode AT(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionLineTextContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DescriptionLineTextContext descriptionLineText() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class DescriptionNewlineContext extends ParserRuleContext {

        public TerminalNode NEWLINE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DescriptionNewlineContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final DescriptionNewlineContext descriptionNewline() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class TagSectionContext extends ParserRuleContext {

        public List<BlockTagContext> blockTag() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagContext blockTag(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TagSectionContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final TagSectionContext tagSection() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BlockTagContext extends ParserRuleContext {

        public TerminalNode AT() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagNameContext blockTagName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<TerminalNode> SPACE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SPACE(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<BlockTagContentContext> blockTagContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagContentContext blockTagContent(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BlockTagContext blockTag() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BlockTagNameContext extends ParserRuleContext {

        public TerminalNode NAME() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagNameContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BlockTagNameContext blockTagName() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BlockTagContentContext extends ParserRuleContext {

        public BlockTagTextContext blockTagText() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineTagContext inlineTag() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NEWLINE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagContentContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BlockTagContentContext blockTagContent() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BlockTagTextContext extends ParserRuleContext {

        public List<BlockTagTextElementContext> blockTagTextElement() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagTextElementContext blockTagTextElement(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagTextContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BlockTagTextContext blockTagText() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BlockTagTextElementContext extends ParserRuleContext {

        public TerminalNode TEXT_CONTENT() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NAME() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SPACE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode STAR() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SLASH() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode BRACE_OPEN() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode BRACE_CLOSE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BlockTagTextElementContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BlockTagTextElementContext blockTagTextElement() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class InlineTagContext extends ParserRuleContext {

        public TerminalNode INLINE_TAG_START() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineTagNameContext inlineTagName() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode BRACE_CLOSE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<TerminalNode> SPACE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SPACE(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineTagContentContext inlineTagContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineTagContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final InlineTagContext inlineTag() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class InlineTagNameContext extends ParserRuleContext {

        public TerminalNode NAME() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineTagNameContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final InlineTagNameContext inlineTagName() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class InlineTagContentContext extends ParserRuleContext {

        public List<BraceContentContext> braceContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BraceContentContext braceContent(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InlineTagContentContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final InlineTagContentContext inlineTagContent() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BraceExpressionContext extends ParserRuleContext {

        public TerminalNode BRACE_OPEN() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode BRACE_CLOSE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<BraceContentContext> braceContent() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BraceContentContext braceContent(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BraceExpressionContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BraceExpressionContext braceExpression() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BraceContentContext extends ParserRuleContext {

        public BraceExpressionContext braceExpression() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<BraceTextContext> braceText() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BraceTextContext braceText(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public List<TerminalNode> NEWLINE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NEWLINE(int i) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BraceContentContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BraceContentContext braceContent() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("CheckReturnValue")
    public static class BraceTextContext extends ParserRuleContext {

        public TerminalNode TEXT_CONTENT() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NAME() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SPACE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode STAR() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode SLASH() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public TerminalNode NEWLINE() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BraceTextContext(ParserRuleContext parent, int invokingState) {
            super(parent, invokingState);
        }

        @Override
        public int getRuleIndex() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void enterRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public void exitRule(ParseTreeListener listener) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public final BraceTextContext braceText() throws RecognitionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final String _serializedATN = "\u0004\u0001\f\u00f0\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002" + "\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002" + "\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002" + "\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002" + "\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f" + "\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012" + "\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015" + "\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u00000\b\u0000\n\u0000\f\u0000" + "3\t\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000" + "\u0005\u0000:\b\u0000\n\u0000\f\u0000=\t\u0000\u0001\u0000\u0001\u0000" + "\u0001\u0000\u0003\u0000B\b\u0000\u0001\u0001\u0001\u0001\u0005\u0001" + "F\b\u0001\n\u0001\f\u0001I\t\u0001\u0001\u0001\u0005\u0001L\b\u0001\n" + "\u0001\f\u0001O\t\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0004\u0001" + "T\b\u0001\u000b\u0001\f\u0001U\u0001\u0001\u0005\u0001Y\b\u0001\n\u0001" + "\f\u0001\\\t\u0001\u0001\u0001\u0001\u0001\u0003\u0001`\b\u0001\u0001" + "\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0004\u0003f\b\u0003\u000b" + "\u0003\f\u0003g\u0001\u0003\u0001\u0003\u0005\u0003l\b\u0003\n\u0003\f" + "\u0003o\t\u0003\u0001\u0004\u0001\u0004\u0005\u0004s\b\u0004\n\u0004\f" + "\u0004v\t\u0004\u0001\u0004\u0001\u0004\u0005\u0004z\b\u0004\n\u0004\f" + "\u0004}\t\u0004\u0003\u0004\u007f\b\u0004\u0001\u0005\u0003\u0005\u0082" + "\b\u0005\u0001\u0005\u0004\u0005\u0085\b\u0005\u000b\u0005\f\u0005\u0086" + "\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005\u008c\b\u0005\n\u0005" + "\f\u0005\u008f\t\u0005\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007" + "\u0003\u0007\u0095\b\u0007\u0001\b\u0001\b\u0001\b\u0004\b\u009a\b\b\u000b" + "\b\f\b\u009b\u0001\t\u0001\t\u0001\n\u0004\n\u00a1\b\n\u000b\n\f\n\u00a2" + "\u0001\u000b\u0003\u000b\u00a6\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b" + "\u0003\u000b\u00ab\b\u000b\u0001\u000b\u0005\u000b\u00ae\b\u000b\n\u000b" + "\f\u000b\u00b1\t\u000b\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0003\r" + "\u00b8\b\r\u0001\u000e\u0004\u000e\u00bb\b\u000e\u000b\u000e\f\u000e\u00bc" + "\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010" + "\u00c4\b\u0010\n\u0010\f\u0010\u00c7\t\u0010\u0001\u0010\u0003\u0010\u00ca" + "\b\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0012\u0004" + "\u0012\u00d1\b\u0012\u000b\u0012\f\u0012\u00d2\u0001\u0013\u0001\u0013" + "\u0005\u0013\u00d7\b\u0013\n\u0013\f\u0013\u00da\t\u0013\u0001\u0013\u0001" + "\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014\u00e1\b\u0014\n" + "\u0014\f\u0014\u00e4\t\u0014\u0001\u0014\u0005\u0014\u00e7\b\u0014\n\u0014" + "\f\u0014\u00ea\t\u0014\u0003\u0014\u00ec\b\u0014\u0001\u0015\u0001\u0015" + "\u0001\u0015\u0000\u0000\u0016\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010" + "\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*\u0000\u0004\u0001\u0000" + "\u0002\u0003\u0004\u0000\u0001\u0001\u0004\u0004\u0006\u0007\u000b\f\u0004" + "\u0000\u0001\u0001\u0003\u0004\u0006\u0007\u000b\f\u0002\u0000\u0001\u0004" + "\u0006\u0007\u00ff\u0000A\u0001\u0000\u0000\u0000\u0002_\u0001\u0000\u0000" + "\u0000\u0004a\u0001\u0000\u0000\u0000\u0006c\u0001\u0000\u0000\u0000\b" + "~\u0001\u0000\u0000\u0000\n\u0081\u0001\u0000\u0000\u0000\f\u0090\u0001" + "\u0000\u0000\u0000\u000e\u0094\u0001\u0000\u0000\u0000\u0010\u0099\u0001" + "\u0000\u0000\u0000\u0012\u009d\u0001\u0000\u0000\u0000\u0014\u00a0\u0001" + "\u0000\u0000\u0000\u0016\u00a5\u0001\u0000\u0000\u0000\u0018\u00b2\u0001" + "\u0000\u0000\u0000\u001a\u00b7\u0001\u0000\u0000\u0000\u001c\u00ba\u0001" + "\u0000\u0000\u0000\u001e\u00be\u0001\u0000\u0000\u0000 \u00c0\u0001\u0000" + "\u0000\u0000\"\u00cd\u0001\u0000\u0000\u0000$\u00d0\u0001\u0000\u0000" + "\u0000&\u00d4\u0001\u0000\u0000\u0000(\u00eb\u0001\u0000\u0000\u0000*" + "\u00ed\u0001\u0000\u0000\u0000,B\u0005\u0000\u0000\u0001-1\u0005\b\u0000" + "\u0000.0\u0003\u0004\u0002\u0000/.\u0001\u0000\u0000\u000003\u0001\u0000" + "\u0000\u00001/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u000024\u0001" + "\u0000\u0000\u000031\u0001\u0000\u0000\u000045\u0003\u0002\u0001\u0000" + "56\u0005\t\u0000\u000067\u0005\u0000\u0000\u00017B\u0001\u0000\u0000\u0000" + "8:\u0003\u0004\u0002\u000098\u0001\u0000\u0000\u0000:=\u0001\u0000\u0000" + "\u0000;9\u0001\u0000\u0000\u0000;<\u0001\u0000\u0000\u0000<>\u0001\u0000" + "\u0000\u0000=;\u0001\u0000\u0000\u0000>?\u0003\u0002\u0001\u0000?@\u0005" + "\u0000\u0000\u0001@B\u0001\u0000\u0000\u0000A,\u0001\u0000\u0000\u0000" + "A-\u0001\u0000\u0000\u0000A;\u0001\u0000\u0000\u0000B\u0001\u0001\u0000" + "\u0000\u0000CG\u0003\u0006\u0003\u0000DF\u0003\u0004\u0002\u0000ED\u0001" + "\u0000\u0000\u0000FI\u0001\u0000\u0000\u0000GE\u0001\u0000\u0000\u0000" + "GH\u0001\u0000\u0000\u0000H`\u0001\u0000\u0000\u0000IG\u0001\u0000\u0000" + "\u0000JL\u0003\u0004\u0002\u0000KJ\u0001\u0000\u0000\u0000LO\u0001\u0000" + "\u0000\u0000MK\u0001\u0000\u0000\u0000MN\u0001\u0000\u0000\u0000NP\u0001" + "\u0000\u0000\u0000OM\u0001\u0000\u0000\u0000P`\u0003\u0014\n\u0000QS\u0003" + "\u0006\u0003\u0000RT\u0005\u0002\u0000\u0000SR\u0001\u0000\u0000\u0000" + "TU\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000UV\u0001\u0000\u0000" + "\u0000VZ\u0001\u0000\u0000\u0000WY\u0003\u0004\u0002\u0000XW\u0001\u0000" + "\u0000\u0000Y\\\u0001\u0000\u0000\u0000ZX\u0001\u0000\u0000\u0000Z[\u0001" + "\u0000\u0000\u0000[]\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000" + "]^\u0003\u0014\n\u0000^`\u0001\u0000\u0000\u0000_C\u0001\u0000\u0000\u0000" + "_M\u0001\u0000\u0000\u0000_Q\u0001\u0000\u0000\u0000`\u0003\u0001\u0000" + "\u0000\u0000ab\u0007\u0000\u0000\u0000b\u0005\u0001\u0000\u0000\u0000" + "cm\u0003\b\u0004\u0000df\u0003\u0012\t\u0000ed\u0001\u0000\u0000\u0000" + "fg\u0001\u0000\u0000\u0000ge\u0001\u0000\u0000\u0000gh\u0001\u0000\u0000" + "\u0000hi\u0001\u0000\u0000\u0000ij\u0003\b\u0004\u0000jl\u0001\u0000\u0000" + "\u0000ke\u0001\u0000\u0000\u0000lo\u0001\u0000\u0000\u0000mk\u0001\u0000" + "\u0000\u0000mn\u0001\u0000\u0000\u0000n\u0007\u0001\u0000\u0000\u0000" + "om\u0001\u0000\u0000\u0000pt\u0003\n\u0005\u0000qs\u0003\u000e\u0007\u0000" + "rq\u0001\u0000\u0000\u0000sv\u0001\u0000\u0000\u0000tr\u0001\u0000\u0000" + "\u0000tu\u0001\u0000\u0000\u0000u\u007f\u0001\u0000\u0000\u0000vt\u0001" + "\u0000\u0000\u0000w{\u0003 \u0010\u0000xz\u0003\u000e\u0007\u0000yx\u0001" + "\u0000\u0000\u0000z}\u0001\u0000\u0000\u0000{y\u0001\u0000\u0000\u0000" + "{|\u0001\u0000\u0000\u0000|\u007f\u0001\u0000\u0000\u0000}{\u0001\u0000" + "\u0000\u0000~p\u0001\u0000\u0000\u0000~w\u0001\u0000\u0000\u0000\u007f" + "\t\u0001\u0000\u0000\u0000\u0080\u0082\u0005\u0003\u0000\u0000\u0081\u0080" + "\u0001\u0000\u0000\u0000\u0081\u0082\u0001\u0000\u0000\u0000\u0082\u0084" + "\u0001\u0000\u0000\u0000\u0083\u0085\u0003\f\u0006\u0000\u0084\u0083\u0001" + "\u0000\u0000\u0000\u0085\u0086\u0001\u0000\u0000\u0000\u0086\u0084\u0001" + "\u0000\u0000\u0000\u0086\u0087\u0001\u0000\u0000\u0000\u0087\u008d\u0001" + "\u0000\u0000\u0000\u0088\u008c\u0003\f\u0006\u0000\u0089\u008c\u0005\u0003" + "\u0000\u0000\u008a\u008c\u0005\u0005\u0000\u0000\u008b\u0088\u0001\u0000" + "\u0000\u0000\u008b\u0089\u0001\u0000\u0000\u0000\u008b\u008a\u0001\u0000" + "\u0000\u0000\u008c\u008f\u0001\u0000\u0000\u0000\u008d\u008b\u0001\u0000" + "\u0000\u0000\u008d\u008e\u0001\u0000\u0000\u0000\u008e\u000b\u0001\u0000" + "\u0000\u0000\u008f\u008d\u0001\u0000\u0000\u0000\u0090\u0091\u0007\u0001" + "\u0000\u0000\u0091\r\u0001\u0000\u0000\u0000\u0092\u0095\u0003 \u0010" + "\u0000\u0093\u0095\u0003\u0010\b\u0000\u0094\u0092\u0001\u0000\u0000\u0000" + "\u0094\u0093\u0001\u0000\u0000\u0000\u0095\u000f\u0001\u0000\u0000\u0000" + "\u0096\u009a\u0003\f\u0006\u0000\u0097\u009a\u0005\u0003\u0000\u0000\u0098" + "\u009a\u0005\u0005\u0000\u0000\u0099\u0096\u0001\u0000\u0000\u0000\u0099" + "\u0097\u0001\u0000\u0000\u0000\u0099\u0098\u0001\u0000\u0000\u0000\u009a" + "\u009b\u0001\u0000\u0000\u0000\u009b\u0099\u0001\u0000\u0000\u0000\u009b" + "\u009c\u0001\u0000\u0000\u0000\u009c\u0011\u0001\u0000\u0000\u0000\u009d" + "\u009e\u0005\u0002\u0000\u0000\u009e\u0013\u0001\u0000\u0000\u0000\u009f" + "\u00a1\u0003\u0016\u000b\u0000\u00a0\u009f\u0001\u0000\u0000\u0000\u00a1" + "\u00a2\u0001\u0000\u0000\u0000\u00a2\u00a0\u0001\u0000\u0000\u0000\u00a2" + "\u00a3\u0001\u0000\u0000\u0000\u00a3\u0015\u0001\u0000\u0000\u0000\u00a4" + "\u00a6\u0005\u0003\u0000\u0000\u00a5\u00a4\u0001\u0000\u0000\u0000\u00a5" + "\u00a6\u0001\u0000\u0000\u0000\u00a6\u00a7\u0001\u0000\u0000\u0000\u00a7" + "\u00a8\u0005\u0005\u0000\u0000\u00a8\u00aa\u0003\u0018\f\u0000\u00a9\u00ab" + "\u0005\u0003\u0000\u0000\u00aa\u00a9\u0001\u0000\u0000\u0000\u00aa\u00ab" + "\u0001\u0000\u0000\u0000\u00ab\u00af\u0001\u0000\u0000\u0000\u00ac\u00ae" + "\u0003\u001a\r\u0000\u00ad\u00ac\u0001\u0000\u0000\u0000\u00ae\u00b1\u0001" + "\u0000\u0000\u0000\u00af\u00ad\u0001\u0000\u0000\u0000\u00af\u00b0\u0001" + "\u0000\u0000\u0000\u00b0\u0017\u0001\u0000\u0000\u0000\u00b1\u00af\u0001" + "\u0000\u0000\u0000\u00b2\u00b3\u0005\u0001\u0000\u0000\u00b3\u0019\u0001" + "\u0000\u0000\u0000\u00b4\u00b8\u0003\u001c\u000e\u0000\u00b5\u00b8\u0003" + " \u0010\u0000\u00b6\u00b8\u0005\u0002\u0000\u0000\u00b7\u00b4\u0001\u0000" + "\u0000\u0000\u00b7\u00b5\u0001\u0000\u0000\u0000\u00b7\u00b6\u0001\u0000" + "\u0000\u0000\u00b8\u001b\u0001\u0000\u0000\u0000\u00b9\u00bb\u0003\u001e" + "\u000f\u0000\u00ba\u00b9\u0001\u0000\u0000\u0000\u00bb\u00bc\u0001\u0000" + "\u0000\u0000\u00bc\u00ba\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000" + "\u0000\u0000\u00bd\u001d\u0001\u0000\u0000\u0000\u00be\u00bf\u0007\u0002" + "\u0000\u0000\u00bf\u001f\u0001\u0000\u0000\u0000\u00c0\u00c1\u0005\n\u0000" + "\u0000\u00c1\u00c5\u0003\"\u0011\u0000\u00c2\u00c4\u0005\u0003\u0000\u0000" + "\u00c3\u00c2\u0001\u0000\u0000\u0000\u00c4\u00c7\u0001\u0000\u0000\u0000" + "\u00c5\u00c3\u0001\u0000\u0000\u0000\u00c5\u00c6\u0001\u0000\u0000\u0000" + "\u00c6\u00c9\u0001\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000\u0000" + "\u00c8\u00ca\u0003$\u0012\u0000\u00c9\u00c8\u0001\u0000\u0000\u0000\u00c9" + "\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cb\u0001\u0000\u0000\u0000\u00cb" + "\u00cc\u0005\f\u0000\u0000\u00cc!\u0001\u0000\u0000\u0000\u00cd\u00ce" + "\u0005\u0001\u0000\u0000\u00ce#\u0001\u0000\u0000\u0000\u00cf\u00d1\u0003" + "(\u0014\u0000\u00d0\u00cf\u0001\u0000\u0000\u0000\u00d1\u00d2\u0001\u0000" + "\u0000\u0000\u00d2\u00d0\u0001\u0000\u0000\u0000\u00d2\u00d3\u0001\u0000" + "\u0000\u0000\u00d3%\u0001\u0000\u0000\u0000\u00d4\u00d8\u0005\u000b\u0000" + "\u0000\u00d5\u00d7\u0003(\u0014\u0000\u00d6\u00d5\u0001\u0000\u0000\u0000" + "\u00d7\u00da\u0001\u0000\u0000\u0000\u00d8\u00d6\u0001\u0000\u0000\u0000" + "\u00d8\u00d9\u0001\u0000\u0000\u0000\u00d9\u00db\u0001\u0000\u0000\u0000" + "\u00da\u00d8\u0001\u0000\u0000\u0000\u00db\u00dc\u0005\f\u0000\u0000\u00dc" + "\'\u0001\u0000\u0000\u0000\u00dd\u00ec\u0003&\u0013\u0000\u00de\u00e8" + "\u0003*\u0015\u0000\u00df\u00e1\u0005\u0002\u0000\u0000\u00e0\u00df\u0001" + "\u0000\u0000\u0000\u00e1\u00e4\u0001\u0000\u0000\u0000\u00e2\u00e0\u0001" + "\u0000\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000\u00e3\u00e5\u0001" + "\u0000\u0000\u0000\u00e4\u00e2\u0001\u0000\u0000\u0000\u00e5\u00e7\u0003" + "*\u0015\u0000\u00e6\u00e2\u0001\u0000\u0000\u0000\u00e7\u00ea\u0001\u0000" + "\u0000\u0000\u00e8\u00e6\u0001\u0000\u0000\u0000\u00e8\u00e9\u0001\u0000" + "\u0000\u0000\u00e9\u00ec\u0001\u0000\u0000\u0000\u00ea\u00e8\u0001\u0000" + "\u0000\u0000\u00eb\u00dd\u0001\u0000\u0000\u0000\u00eb\u00de\u0001\u0000" + "\u0000\u0000\u00ec)\u0001\u0000\u0000\u0000\u00ed\u00ee\u0007\u0003\u0000" + "\u0000\u00ee+\u0001\u0000\u0000\u0000!1;AGMUZ_gmt{~\u0081\u0086\u008b" + "\u008d\u0094\u0099\u009b\u00a2\u00a5\u00aa\u00af\u00b7\u00bc\u00c5\u00c9" + "\u00d2\u00d8\u00e2\u00e8\u00eb";

    public static final ATN _ATN = new ATNDeserializer().deserialize(_serializedATN.toCharArray());

    static {
        _decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
        for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
            _decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
        }
    }
}
