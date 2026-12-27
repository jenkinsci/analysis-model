package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.*;

import edu.hm.hafner.analysis.FileReaderFactory;
import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.ParsingException;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.analysis.assertions.SoftAssertions;
import edu.hm.hafner.analysis.registry.AbstractParserTest;
import edu.hm.hafner.analysis.registry.ParserRegistry;
import java.nio.file.FileSystems;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests the class {@link TruffleHogParser}.
 *
 * @author Akash Manna
 */
class TruffleHogParserTest extends AbstractParserTest {
    TruffleHogParserTest() {
        super("truffleHog.json");
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        assertThat(report).hasSize(3);

        softly.assertThat(report.get(0))
                .hasFileName("src/config.py")
                .hasLineStart(42)
                .hasType("Basic Auth Credentials")
                .hasMessage("Basic Auth Credentials (detected by: Basic Auth Credentials)")
                .hasSeverity(Severity.ERROR);

        softly.assertThat(report.get(1))
                .hasFileName("src/aws/credentials.json")
                .hasLineStart(5)
                .hasType("AWS Access Key")
                .hasMessage("AWS Access Key (detected by: AWS Key)")
                .hasSeverity(Severity.WARNING_NORMAL);

        softly.assertThat(report.get(2))
                .hasFileName("config/keys/id_rsa")
                .hasLineStart(1)
                .hasType("RSA Private Key")
                .hasMessage("RSA Private Key (detected by: Private Key)")
                .hasSeverity(Severity.ERROR);
    }

    @Override
    protected IssueParser createParser() {
        return new TruffleHogParser();
    }

    @Test
    void accepts() {
        assertThat(new TruffleHogParser()
                        .accepts(new FileReaderFactory(FileSystems.getDefault().getPath("truffleHog.json"))))
                .isTrue();
        assertThat(new TruffleHogParser()
                        .accepts(new FileReaderFactory(FileSystems.getDefault().getPath("foo.txt"))))
                .isFalse();
    }

    @Test
    void brokenInput() {
        assertThatThrownBy(() -> parse("eclipse.txt")).isInstanceOf(ParsingException.class);
    }

    @Test
    void emptyInput() throws ParsingException {
        var report = parse("truffleHog-no-issues.json");

        assertThat(report).isEmpty();
    }

    /**
     * The report has been created with TruffleHog 3.100.0: {@code trufflehog filesystem src --json --config demo.yaml}.
     * The scanned file contains only invented secrets: a URL with a password, and a token of a custom detector that has
     * been verified by a local server.
     */
    @Test
    void shouldReadFilesystemReportOfTruffleHog3() {
        var report = parse("truffleHog-3-filesystem.json");

        try (var softly = new SoftAssertions()) {
            softly.assertThat(report).hasSize(2).hasDuplicatesSize(0);
            softly.assertThat(report.get(0))
                    .hasFileName("src/config.yaml")
                    .hasLineStart(3)
                    .hasType("URI")
                    .hasCategory("")
                    .hasMessage("Secret detected by: URI")
                    .hasDescription("This detector identifies URLs with embedded credentials, which can be used to "
                            + "access web resources without explicit user interaction.")
                    .hasSeverity(Severity.WARNING_NORMAL);
            softly.assertThat(report.get(1))
                    .hasFileName("src/config.yaml")
                    .hasLineStart(2)
                    .hasType("CustomRegex")
                    .hasCategory("")
                    .hasMessage("Secret detected by: CustomRegex")
                    .hasDescription("Tokens of the demo service give access to the &lt;demo&gt; API &amp; its data.")
                    .hasSeverity(Severity.ERROR);
        }
    }

    /**
     * The report has been created with TruffleHog 3.100.0: {@code trufflehog git file://demo --json --no-verification}.
     * The commits contain only invented secrets. The paths of the repository have been replaced afterwards.
     */
    @Test
    void shouldReadGitReportOfTruffleHog3() {
        var report = parse("truffleHog-3-git.json");

        try (var softly = new SoftAssertions()) {
            softly.assertThat(report).hasSize(2).hasDuplicatesSize(0);
            softly.assertThat(report.get(0))
                    .hasFileName("src/mirror.yaml")
                    .hasLineStart(1)
                    .hasType("URI")
                    .hasMessage("Secret detected by: URI")
                    .hasSeverity(Severity.WARNING_NORMAL);
            softly.assertThat(report.get(1))
                    .hasFileName("src/config.yaml")
                    .hasLineStart(3)
                    .hasType("URI")
                    .hasMessage("Secret detected by: URI")
                    .hasSeverity(Severity.WARNING_NORMAL);
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"truffleHog-3-filesystem.json", "truffleHog-3-git.json"})
    void shouldNotShowSecretsOfTruffleHog3(final String fileName) {
        var report = parse(fileName);

        assertThat(report.stream())
                .isNotEmpty()
                .allSatisfy(issue -> assertThat(issue.getMessage()
                                + issue.getDescription()
                                + issue.getFileName()
                                + issue.getType()
                                + issue.getCategory()
                                + issue.getPackageName()
                                + issue.getModuleName())
                        .doesNotContain("not-a-real-secret", "demo-user"));
    }

    @Test
    void shouldHandleMissingFieldsOfTruffleHog3() {
        var report = parseStringContent("""
                {"SourceMetadata":{"Data":{"Stdin":{}}},"DetectorName":"Github","Verified":false}
                {"SourceMetadata":{"Data":null},"DetectorName":"Slack"}
                {"SourceMetadata":null,"DetectorName":"Stripe"}
                """);

        assertThat(report).hasSize(3);
        assertThat(report.stream())
                .allSatisfy(issue -> assertThat(issue)
                        .hasFileName("-")
                        .hasLineStart(0)
                        .hasDescription("")
                        .hasSeverity(Severity.WARNING_NORMAL));
        assertThat(report.get(0)).hasType("Github").hasMessage("Secret detected by: Github");
    }

    @Test
    void shouldSkipLogMessages() {
        var report = parseStringContent("""
                {"level":"info-0","ts":"2026-12-27T15:01:05+08:00","logger":"trufflehog","msg":"running source"}
                {"SourceMetadata":{"Data":{"Filesystem":{"file":"app.env","line":7}}},"DetectorName":"URI"}
                {"level":"info-0","ts":"2026-12-27T15:01:05+08:00","logger":"trufflehog","msg":"finished scanning"}
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasFileName("app.env").hasLineStart(7).hasType("URI");
    }

    @Test
    void shouldReturnEmptyReportForEmptyFile() {
        assertThat(parseStringContent("")).isEmpty();
        assertThat(parseStringContent("\n")).isEmpty();
    }

    @ParameterizedTest(name = "[{index}] Report with the content \"{0}\"")
    @ValueSource(strings = {"trufflehog command not found", "null", "42"})
    void shouldFailIfReportIsNotJsonObjectOrArray(final String content) {
        assertThatThrownBy(() -> parseStringContent(content))
                .isInstanceOf(ParsingException.class)
                .hasMessageContaining("Report contains a value that is not a JSON object or array")
                .hasMessageNotContaining(content);
    }

    @Test
    void shouldFailIfOneLineIsBroken() {
        assertThatThrownBy(() -> parseStringContent("""
                {"DetectorName":"Github","Verified":false}
                {"DetectorName":"Sla
                """)).isInstanceOf(ParsingException.class);
    }

    @Test
    void shouldHandleResultsArray() {
        var report = parse("truffleHog.json");

        assertThat(report).hasSize(3).hasDuplicatesSize(0);
    }

    @Test
    void shouldProvideDescriptorMetadata() {
        var descriptor = new ParserRegistry().get("truffleHog");

        assertThat(descriptor.getPattern()).isEqualTo("**/truffleHog.json");
        assertThat(descriptor.getHelp())
                .contains("trufflehog filesystem /path --json --results=verified &gt; truffleHog.json");
        assertThat(descriptor.getUrl()).isEqualTo("https://github.com/trufflesecurity/trufflehog");
        assertThat(descriptor.getIconUrl())
                .isEqualTo("https://storage.googleapis.com/trufflehog-static-sources/pixel_pig.png");
        assertThat(descriptor.hasHelp()).isTrue();
        assertThat(descriptor.hasUrl()).isTrue();
    }

    @Test
    void shouldVerifyDescriptorType() {
        var descriptor = new ParserRegistry().get("truffleHog");

        assertThat(descriptor.getType()).isEqualTo(Report.IssueType.VULNERABILITY);
    }

    @Test
    void shouldHandleMissingFields() {
        var report = parseStringContent("""
                {
                  "results": [
                    {
                      "findings": [
                        {
                          "secret": "test_secret"
                        }
                      ]
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasFileName("-")
                .hasLineStart(0)
                .hasType("-")
                .hasMessage("Secret detected")
                .hasSeverity(Severity.WARNING_NORMAL);
    }

    @Test
    void shouldHandleMultipleResultSources() {
        var report = parseStringContent("""
                {
                  "results": [
                    {
                      "sourceType": "git",
                      "findings": [
                        {
                          "type": "GitHub Token",
                          "found_by": "GitHub",
                          "file_path": "config.yml",
                          "line_number": 10,
                          "is_verified": false
                        }
                      ]
                    },
                    {
                      "sourceType": "filesystem",
                      "findings": [
                        {
                          "type": "Slack Token",
                          "found_by": "Slack",
                          "file_path": "env",
                          "line_number": 2,
                          "is_verified": true
                        }
                      ]
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(2);

        assertThat(report.get(0))
                .hasFileName("config.yml")
                .hasLineStart(10)
                .hasType("GitHub Token")
                .hasSeverity(Severity.WARNING_NORMAL);

        assertThat(report.get(1))
                .hasFileName("env")
                .hasLineStart(2)
                .hasType("Slack Token")
                .hasSeverity(Severity.ERROR);
    }

    @Test
    void shouldVerifyVerificationStatus() {
        var report = parse("truffleHog.json");

        assertThat(report.get(0)).hasSeverity(Severity.ERROR);

        assertThat(report.get(1)).hasSeverity(Severity.WARNING_NORMAL);

        assertThat(report.get(2)).hasSeverity(Severity.ERROR);
    }

    @Test
    void shouldHandleOnlyTypeField() {
        var report = parseStringContent("""
                {
                  "results": [
                    {
                      "findings": [
                        {
                          "type": "Secret Token",
                          "file_path": "app.py",
                          "line_number": 15,
                          "is_verified": true
                        }
                      ]
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasType("Secret Token").hasMessage("Secret Token");
    }

    @Test
    void shouldHandleOnlyFoundByField() {
        var report = parseStringContent("""
                {
                  "results": [
                    {
                      "findings": [
                        {
                          "found_by": "Custom Detector",
                          "file_path": "secrets.conf",
                          "line_number": 8,
                          "is_verified": false
                        }
                      ]
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasType("Custom Detector").hasMessage("Secret detected by: Custom Detector");
    }

    @Test
    void shouldHandleJsonWithoutResults() {
        var report = parseStringContent("""
                {
                  "metadata": {
                    "version": "1.0"
                  }
                }
                """);

        assertThat(report).isEmpty();
    }

    @Test
    void shouldHandleResultWithoutFindings() {
        var report = parseStringContent("""
                {
                  "results": [
                    {
                      "sourceType": "git"
                    },
                    {
                      "findings": [
                        {
                          "type": "API Key",
                          "found_by": "API Detector",
                          "file_path": "config.py",
                          "line_number": 20,
                          "is_verified": true
                        }
                      ]
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasType("API Key").hasFileName("config.py");
    }

    @Test
    void shouldHandleJsonArray() {
        var report = parseStringContent("""
                [
                  {
                    "findings": [
                      {
                        "type": "Database Password",
                        "found_by": "DB Detector",
                        "file_path": "db_config.yaml",
                        "line_number": 5,
                        "is_verified": false
                      }
                    ]
                  }
                ]
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0))
                .hasType("Database Password")
                .hasFileName("db_config.yaml")
                .hasSeverity(Severity.WARNING_NORMAL);
    }

    @Test
    void shouldHandleNullResultInArray() {
        var report = parseStringContent("""
                {
                  "results": [
                    null,
                    {
                      "findings": [
                        {
                          "type": "SSH Key",
                          "found_by": "SSH Detector",
                          "file_path": "id_rsa",
                          "line_number": 1,
                          "is_verified": true
                        }
                      ]
                    }
                  ]
                }
                """);

        assertThat(report).hasSize(1);
        assertThat(report.get(0)).hasType("SSH Key").hasFileName("id_rsa");
    }
}
