package edu.hm.hafner.analysis;

import static org.assertj.core.api.Assertions.assertThat;

import edu.hm.hafner.analysis.registry.ParserRegistry;
import java.io.Reader;
import java.io.Serial;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/**
 * Tests the utilities of {@link IssueParser}.
 *
 * @author Ullrich Hafner
 */
class IssueParserTest {
    @Test
    void shouldCompareWithoutConsideringCase() {
        assertThat(IssueParser.equalsIgnoreCase("a", "b")).isFalse();
        assertThat(IssueParser.equalsIgnoreCase("a", " a")).isFalse();
        assertThat(IssueParser.equalsIgnoreCase("a", "a ")).isFalse();

        assertThat(IssueParser.equalsIgnoreCase("a", "a")).isTrue();
        assertThat(IssueParser.equalsIgnoreCase("a", "A")).isTrue();
        assertThat(IssueParser.equalsIgnoreCase("A", "a")).isTrue();
        assertThat(IssueParser.equalsIgnoreCase("Aa", "aA")).isTrue();

        assertThat(IssueParser.equalsIgnoreCase(null, "a")).isFalse();
        assertThat(IssueParser.equalsIgnoreCase("a", null)).isFalse();
        assertThat(IssueParser.equalsIgnoreCase(null, null)).isTrue();
    }

    @Test
    void shouldDetectXmlFileOnlyAtStart() {
        var parser = new DummyIssueParser();

        assertThat(parser.isXmlFile(stringReader("eslint.xml", "<?xml version=\"1.0\"?>")))
                .isTrue();
        assertThat(parser.isXmlFile(stringReader("eslint.xml", "\uFEFF  \n\t<?xml version=\"1.0\"?>")))
                .isTrue();
        assertThat(parser.isXmlFile(stringReader("empty.xml", "   \n"))).isFalse();
        assertThat(parser.isXmlFile(stringReader(
                        "eslint.json",
                        "[{\"filePath\":\"/tmp/example.ts\",\"source\":\"<?xml version=\\\"1.0\\\"?>\"}]")))
                .isFalse();
    }

    @Test
    void shouldParseEsLintJsonContainingXmlPrologInSource() {
        var esLintJson = "[{\"filePath\":\"/tmp/example.ts\",\"messages\":[{\"ruleId\":\"no-console\","
                + "\"severity\":1,\"message\":\"Unexpected console statement.\",\"line\":1,\"column\":1,"
                + "\"endLine\":1,\"endColumn\":10}],\"suppressedMessages\":[],\"errorCount\":0,"
                + "\"warningCount\":1,\"fixableErrorCount\":0,\"fixableWarningCount\":0,"
                + "\"source\":\"const buildXml = () => `<?xml version=\\\"1.0\\\" encoding=\\\"UTF-8\\\"?>`;\\n\"}]";

        var parser = new ParserRegistry().get("eslint").createParser();
        Report report = parser.parse(stringReader("reports/eslint.json", esLintJson));

        assertThat(report).hasSize(1);
        assertThat(report.get(0).getMessage()).isEqualTo("Unexpected console statement.");
    }

    private static ReaderFactory stringReader(final String fileName, final String content) {
        return new StringReaderFactory(fileName, content);
    }

    private static class StringReaderFactory extends ReaderFactory {
        private final String fileName;
        private final String content;

        StringReaderFactory(final String fileName, final String content) {
            super(StandardCharsets.UTF_8);
            this.fileName = fileName;
            this.content = content;
        }

        @Override
        public String getFileName() {
            return fileName;
        }

        @Override
        public Reader create() {
            return new StringReader(content);
        }
    }

    private static class DummyIssueParser extends IssueParser {
        @Serial
        private static final long serialVersionUID = 1L;

        @Override
        protected Report parseReport(final ReaderFactory readerFactory) {
            return new Report();
        }
    }
}
