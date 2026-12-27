package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.assertions.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;

import edu.hm.hafner.analysis.Categories;
import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.analysis.assertions.SoftAssertions;
import edu.hm.hafner.analysis.registry.AbstractParserTest;
import java.time.Duration;
import java.util.Iterator;
import org.junit.jupiter.api.Test;

/** Tests the class {@link JavacParser}. */
class JavacParserTest extends AbstractParserTest {
    JavacParserTest() {
        super("javac.txt");
    }

    @Override
    protected JavacParser createParser() {
        return new JavacParser();
    }

    @Test
    void shouldIgnoreSurefireMessages() {
        var report = parseStringContent(
                "[\u001B[1;33mWARNING\u001B[m] 'build.plugins.plugin.version' for org.sonatype.plugins:nexus-staging-maven-plugin is missing. @ edu.hm.hafner:analysis-model:${revision}${changelist}, /home/runner/work/analysis-model/analysis-model/pom.xml, line 303, column 15");

        assertThat(report).isEmpty();
    }

    @Test
    void issue70658RemovePrefixAndSuffixFromMavenPlugins() {
        var warnings = parse("maven.3.9.1.log");

        assertThat(warnings).hasSize(1);
    }

    @Test
    @org.junitpioneer.jupiter.Issue("JENKINS-72077")
    void issue72077IgnoreTestWarnings() {
        var warnings = parse("issue72077.txt");

        assertThat(warnings).isEmpty();
    }

    @Test
    void issue67521IgnoreJavaDocWarnings() {
        var warnings = parse("javadoc-in-java.log");

        assertThat(warnings).isEmpty();
    }

    @Override
    protected void assertThatIssuesArePresent(final Report report, final SoftAssertions softly) {
        assertThat(report).hasSize(2);

        softly.assertThat(report.get(1))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasCategory(Categories.DEPRECATION)
                .hasLineStart(40)
                .hasLineEnd(40)
                .hasMessage(
                        "org.eclipse.ui.contentassist.ContentAssistHandler in org.eclipse.ui.contentassist has been deprecated")
                .hasFileName(
                        "C:/Build/Results/jobs/ADT-Base/workspace/com.avaloq.adt.ui/src/main/java/com/avaloq/adt/ui/elements/AvaloqDialog.java")
                .hasColumnStart(36);
    }

    /**
     * Parses a warning log with JavaDoc warnings.
     *
     * @see <a href="https://issues.jenkins-ci.org/browse/JENKINS-63346">Issue 63346</a>
     */
    @Test
    void issue63346() {
        var report = parse("issue63346.txt");

        assertThat(report).isEmpty();
    }

    /**
     * Parses a warning log with two warnings generated on windows.
     *
     * @see <a href="https://issues.jenkins-ci.org/browse/JENKINS-66737">Issue 66738</a>
     */
    @Test
    void issue66738() {
        var report = parse("issue66738.txt");
        assertThat(report).hasSize(2);

        try (var softly = new SoftAssertions()) {
            softly.assertThat(report.get(1))
                    .hasSeverity(Severity.WARNING_NORMAL)
                    .hasCategory("")
                    .hasLineStart(12)
                    .hasLineEnd(12)
                    .hasType("maven-compiler-plugin:compile")
                    .hasMessage("found raw type: java.util.ArrayList")
                    .hasFileName("C:/Users/user1/JENKINS-66738/src/main/java/simple/HelloWorld.java")
                    .hasColumnStart(42);
        }
    }

    /**
     * Parses a warning log with two false positives.
     *
     * @see <a href="https://issues.jenkins-ci.org/browse/JENKINS-55805">Issue 55805</a>
     */
    @Test
    void issue55805() {
        assertTimeoutPreemptively(Duration.ofSeconds(5), () -> parse("issue55805.txt"));
    }

    /**
     * Parses a file with ANSI colors.
     *
     * @see <a href="https://github.com/jenkinsci/analysis-model/pull/118">PR #118</a>
     */
    @Test
    void shouldParseAnsiColorCodedLog() {
        var report = parse("maven-ansi.txt");

        assertThat(report).hasSize(4);
    }

    /** Parses a warning log with 4 compile errors. */
    @Test
    void shouldParseErrors() {
        var warnings = parse("javac-errors.txt");

        assertThat(warnings).hasSize(4);
        assertThat(warnings.get(0)).hasSeverity(Severity.ERROR);
    }

    /**
     * Parses a log with 3 valid and 3 invalid timestamp preceding warnings.
     *
     * @see <a href="https://issues.jenkins-ci.org/browse/JENKINS-56737">JENKINS-56737</a>
     */
    @Test
    void shouldParseTimestamps() {
        var warnings = parse("javac-timestamps.txt");

        assertThat(warnings).hasSize(5);
        assertThat(warnings.get(0)).hasMessage("Test1");
        assertThat(warnings.get(1)).hasMessage("Test2");
        assertThat(warnings.get(2)).hasMessage("Test3");
        assertThat(warnings.get(3)).hasMessage("Test4");
        assertThat(warnings.get(4)).hasMessage("Test8");
    }

    /**
     * Parses a warning log with two false positives.
     *
     * @see <a href="https://issues.jenkins-ci.org/browse/JENKINS-14043">Issue 14043</a>
     */
    @Test
    void issue14043() {
        var warnings = parse("issue14043.txt");

        assertThat(warnings).isEmpty();
    }

    /** Verifies that the Kotlin maven plugin warnings are correctly parsed. */
    @Test
    void kotlinMavenPlugin() {
        var warnings = parse("kotlin-maven-plugin.txt");

        assertThat(warnings).hasSize(4);
    }

    /** Parses a warning log written by Gradle containing 4 Kotlin warnings. */
    @Test
    void kotlinGradle() {
        var warnings = parse("kotlin-gradle.txt");

        assertThat(warnings).hasSize(4);
    }

    /** Parses an error log written by Gradle containing 1 Kotlin error. */
    @Test
    void kotlinGradleError() {
        var errors = parse("kotlin-gradle-error.txt");

        assertThat(errors).hasSize(1);
        assertThat(errors.get(0))
                .hasSeverity(Severity.ERROR)
                .hasLineStart(214)
                .hasColumnStart(35)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt")
                .hasMessage("Unresolved reference: feth");
    }

    /** Verifies that arrays in deprecated methods are correctly handled. */
    @Test
    void parseArrayInDeprecatedMethod() {
        var warnings = parse("issue5868.txt");

        assertThat(warnings).hasSize(1);

        try (var softly = new SoftAssertions()) {
            softly.assertThat(warnings.get(0))
                    .hasSeverity(Severity.WARNING_NORMAL)
                    .hasCategory("Deprecation")
                    .hasLineStart(14)
                    .hasLineEnd(14)
                    .hasMessage(
                            "loadAvailable(java.lang.String,int,int,java.lang.String[]) in my.OtherClass has been deprecated")
                    .hasFileName("D:/path/to/my/Class.java");
        }
    }

    /** Parses parallel pipeline output based on 'javac.txt'. */
    @Test
    void parseParallelPipelineOutput() {
        var warnings = parse("javac-parallel-pipeline.txt");

        assertThat(warnings).hasSize(2);

        try (var softly = new SoftAssertions()) {
            softly.assertThat(warnings.get(0))
                    .hasSeverity(Severity.WARNING_NORMAL)
                    .hasCategory(Categories.DEPRECATION)
                    .hasLineStart(12)
                    .hasLineEnd(12)
                    .hasMessage(
                            "org.eclipse.jface.contentassist.SubjectControlContentAssistant in org.eclipse.jface.contentassist has been deprecated")
                    .hasFileName(
                            "C:/Build/Results/jobs/ADT-Base/workspace/com.avaloq.adt.ui/src/main/java/com/avaloq/adt/ui/elements/AvaloqDialog.java");
            softly.assertThat(warnings.get(1))
                    .hasSeverity(Severity.WARNING_NORMAL)
                    .hasCategory(Categories.DEPRECATION)
                    .hasLineStart(40)
                    .hasLineEnd(40)
                    .hasMessage(
                            "org.eclipse.ui.contentassist.ContentAssistHandler in org.eclipse.ui.contentassist has been deprecated")
                    .hasFileName(
                            "C:/Build/Results/jobs/ADT-Base/workspace/com.avaloq.adt.ui/src/main/java/com/avaloq/adt/ui/elements/AvaloqDialog.java");
        }
    }

    /** Parses a file with five deprecation warnings. */
    @Test
    void parseMaven() {
        var warnings = parse("maven.txt");

        assertThat(warnings).hasSize(5);

        Iterator<? extends Issue> iterator = warnings.iterator();
        assertThatWarningIsAtLine(iterator.next(), 3);
        assertThatWarningIsAtLine(iterator.next(), 36);
        assertThatWarningIsAtLine(iterator.next(), 47);
        assertThatWarningIsAtLine(iterator.next(), 69);
        assertThatWarningIsAtLine(iterator.next(), 105);
    }

    @Test
    void shouldNotIncludeErrorprone() {
        var warnings = parse("javac-errorprone.txt");

        assertThat(warnings).hasSize(2);
        assertThat(warnings.get(0)).hasSeverity(Severity.ERROR);
        assertThat(warnings.get(1)).hasSeverity(Severity.ERROR);

        warnings = parse("errorprone-maven.log");

        assertThat(warnings).hasSize(0);
    }

    /**
     * Verifies the annotation content.
     *
     * @param annotation the annotation to check
     * @param lineNumber the line number of the warning
     */
    private void assertThatWarningIsAtLine(final Issue annotation, final int lineNumber) {
        try (var softly = new SoftAssertions()) {
            softly.assertThat(annotation)
                    .hasSeverity(Severity.WARNING_NORMAL)
                    .hasCategory(Categories.PROPRIETARY_API)
                    .hasLineStart(lineNumber)
                    .hasLineEnd(lineNumber)
                    .hasMessage(
                            "com.sun.org.apache.xerces.internal.impl.dv.util.Base64 is Sun proprietary API and may be removed in a future release")
                    .hasFileName(
                            "/home/hudson/hudson/data/jobs/Hudson main/workspace/remoting/src/test/java/hudson/remoting/BinarySafeStreamTest.java");
        }
    }

    @Test
    void shouldParseJavaWarningsInMavenCompilerPlugin() {
        var warnings = parse("issue63346.log");
        assertThat(warnings).hasSize(4);

        assertThat(warnings.get(0))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(216)
                .hasFileName(
                        "/home/runner/work/warnings-ng-plugin/warnings-ng-plugin/plugin/src/main/java/io/jenkins/plugins/analysis/warnings/axivion/AxivionSuite.java");

        assertThat(warnings.get(1))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(372)
                .hasFileName(
                        "/home/runner/work/warnings-ng-plugin/warnings-ng-plugin/plugin/src/main/java/io/jenkins/plugins/analysis/warnings/axivion/AxivionSuite.java");

        assertThat(warnings.get(2))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(407)
                .hasFileName(
                        "/home/runner/work/warnings-ng-plugin/warnings-ng-plugin/plugin/src/main/java/io/jenkins/plugins/analysis/warnings/axivion/AxivionSuite.java");

        assertThat(warnings.get(3))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(194)
                .hasFileName(
                        "/home/runner/work/warnings-ng-plugin/warnings-ng-plugin/plugin/target/generated-test-sources/assertj-assertions/io/jenkins/plugins/analysis/core/assertions/Assertions.java");
    }

    /**
     * Parses a log written by Gradle containing 6 Kotlin warnings and 1 Kotlin error, in Kotlin 1.8 style and in the
     * old style.
     */
    @Test
    void kotlin18WarningStyle() {
        var warnings = parse("kotlin-1_8.txt");

        assertThat(warnings).hasSize(7);

        assertThat(warnings.get(0))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(214)
                .hasColumnStart(35)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt");
        assertThat(warnings.get(1))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(424)
                .hasColumnStart(29)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt");
        assertThat(warnings.get(2))
                .hasSeverity(Severity.ERROR)
                .hasLineStart(425)
                .hasColumnStart(29)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt")
                .hasCategory("Deprecation")
                .hasMessage(
                        "deprecated: Serializable! to kotlin.collections.HashMap<String, String> /* = java.util.HashMap<String, String> */");
        assertThat(warnings.get(3))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(424)
                .hasColumnStart(29)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt");
        assertThat(warnings.get(4))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(123)
                .hasColumnStart(456);
        assertThat(warnings.get(5))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(426)
                .hasColumnStart(29)
                .hasMessage(
                        "Unchecked cast: Serializable! to kotlin.collections.HashMap<String, String> /* = java.util.HashMap<String, String> */");
        assertThat(warnings.get(6))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(8)
                .hasColumnStart(27)
                .hasCategory("Deprecation")
                .hasFileName("file:///project/src/main/java/com/app/ui/model/Activity.kt")
                .hasMessage("'PackageStats' is deprecated. Deprecated in Java");
    }

    /**
     * Parses a warning log written by Gradle containing 3 Kotlin warnings and 1 error. Having a cmake directory switch
     * log in between. Following duplicated Kotlin errors should still be treated as duplicates.
     */
    @Test
    void kotlinAndCmakeDirectoryOutput() {
        var warnings = parse("kotlin-cmake.txt");

        assertThat(warnings).hasSize(5);

        assertThat(warnings.get(0))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(214)
                .hasColumnStart(35)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt");
        assertThat(warnings.get(1))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(424)
                .hasColumnStart(29)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt");
        assertThat(warnings.get(2))
                .hasSeverity(Severity.ERROR)
                .hasLineStart(425)
                .hasColumnStart(29)
                .hasFileName("/project/app/src/main/java/ui/Activity.kt")
                .hasCategory("Deprecation")
                .hasMessage(
                        "deprecated: Serializable! to kotlin.collections.HashMap<String, String> /* = java.util.HashMap<String, String> */");
        assertThat(warnings.get(3))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(200)
                .hasColumnStart(2)
                .hasFileName("C:/project/app/src/main/java/ui/Activity.kt");
        assertThat(warnings.get(4))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(8)
                .hasColumnStart(27)
                .hasCategory("Deprecation")
                .hasFileName("file:///project/src/main/java/com/app/ui/model/Activity.kt")
                .hasMessage("'PackageStats' is deprecated. Deprecated in Java");
    }

    /**
     * Parses gradle build-tools warnings.
     *
     * @see <a href="https://issues.jenkins.io/browse/JENKINS-70153">Issue 70153</a>
     */
    @Test
    void issue70153() {
        var warnings = parse("issue70153.txt");

        assertThat(warnings).hasSize(3);

        int index = 0;
        assertThat(warnings.get(index))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(35)
                .hasColumnStart(35)
                .hasFileName("/var/lib/jenkins/workspace/.../CountryFavoriteRepositoryImpl.kt")
                .hasMessage("Type mismatch: inferred type is CountryFavoriteDto? but CountryFavoriteDto was expected");

        index++;
        assertThat(warnings.get(index))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(86)
                .hasColumnStart(39)
                .hasFileName("/var/lib/jenkins/workspace/.../CountryFavoriteUseCase.kt")
                .hasMessage("Name shadowed: favoriteCountry");

        index++;
        assertThat(warnings.get(index))
                .hasSeverity(Severity.WARNING_NORMAL)
                .hasLineStart(48)
                .hasColumnStart(30)
                .hasFileName("/var/lib/jenkins/workspace/.../CountryDetailActivity.kt")
                .hasMessage("'getParcelableExtra(String!): T?' is deprecated. Deprecated in Java");
    }
}
