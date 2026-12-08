package edu.hm.hafner.analysis.parser;

import static j2html.TagCreator.a;
import static j2html.TagCreator.join;
import static j2html.TagCreator.p;
import static j2html.TagCreator.strong;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import edu.umd.cs.findbugs.annotations.CheckForNull;
import j2html.tags.Text;
import j2html.tags.UnescapedText;
import java.io.Serial;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONObject;

/**
 * A parser for cargo audit JSON output.
 *
 * @author Akash Manna
 * @see <a href="https://github.com/rustsec/cargo-audit">cargo-audit on GitHub</a>
 * @see <a href="https://crates.io/crates/cargo-audit/">cargo-audit on crates.io</a>
 */
public class CargoAuditParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = 5329184956473295822L;

    private static final String VULNERABILITIES = "vulnerabilities";
    private static final String LIST = "list";
    private static final String ADVISORY = "advisory";
    private static final String ID = "id";
    private static final String PACKAGE = "package";
    private static final String TITLE = "title";
    private static final String DESCRIPTION = "description";
    private static final String SEVERITY = "severity";
    private static final String URL = "url";
    private static final String CVSS = "cvss";
    private static final String DATE = "date";

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        var vulnerabilities = jsonReport.optJSONObject(VULNERABILITIES);
        if (vulnerabilities == null) {
            return;
        }
        var list = vulnerabilities.optJSONArray(LIST);
        if (list != null) {
            for (int i = 0; i < list.length(); i++) {
                addVulnerability(report, issueBuilder, list.optJSONObject(i));
            }
            return;
        }
        vulnerabilities
                .keys()
                .forEachRemaining(key -> addVulnerability(report, issueBuilder, vulnerabilities.optJSONObject(key)));
    }

    private void addVulnerability(
            final Report report, final IssueBuilder issueBuilder, @CheckForNull final JSONObject vulnerability) {
        if (vulnerability != null && vulnerability.optJSONObject(ADVISORY) != null) {
            report.add(createIssue(issueBuilder, vulnerability));
        }
    }

    private Issue createIssue(final IssueBuilder issueBuilder, final JSONObject vulnerability) {
        var advisory = vulnerability.optJSONObject(ADVISORY);
        var packageName = advisory.optString(PACKAGE, "unknown");

        return issueBuilder
                .setFileName(packageName)
                .setType(advisory.optString(ID, "-"))
                .setMessage(advisory.optString(TITLE, ""))
                .setDescription(
                        buildDescription(advisory.optString(TITLE, ""), advisory.optString(DESCRIPTION, ""), advisory))
                .setSeverity(mapSeverity(advisory.optString(SEVERITY, "")))
                .build();
    }

    /**
     * Maps cargo audit severity levels to analysis model severities. Cargo audit vulnerability severities in a security
     * context require higher priority mapping: "high" vulnerabilities are treated as ERROR (critical issues), and
     * unknown severities default to NORMAL (not LOW) to avoid minimizing unknowns.
     *
     * @param severityString the severity string from cargo audit
     * @return the mapped Severity
     */
    private Severity mapSeverity(final String severityString) {
        var severity = Severity.guessFromString(severityString);

        if (severity.equals(Severity.WARNING_HIGH)) {
            return Severity.ERROR;
        }

        if (severity.equals(Severity.WARNING_LOW)
                && !severityString.toLowerCase(Locale.ENGLISH).contains("low")) {
            return Severity.WARNING_NORMAL;
        }

        return severity;
    }

    private String buildDescription(final String title, final String description, final JSONObject advisory) {
        var tags = new ArrayList<>();

        if (!title.isEmpty()) {
            tags.add(p(strong(title)));
        }

        if (!description.isEmpty()) {
            tags.add(p(description));
        }

        if (advisory.has(CVSS) && !advisory.optString(CVSS, "").isEmpty()) {
            tags.add(p(strong("CVSS:"), new UnescapedText("&nbsp;"), new Text(advisory.optString(CVSS, ""))));
        }

        if (advisory.has(URL)) {
            var url = advisory.optString(URL, "");
            if (!url.isEmpty()) {
                tags.add(p(
                        strong("Reference:"),
                        new UnescapedText("&nbsp;"),
                        a().withHref(url).withText(url)));
            }
        }

        if (advisory.has(DATE) && !advisory.optString(DATE, "").isEmpty()) {
            tags.add(p(strong("Published:"), new UnescapedText("&nbsp;"), new Text(advisory.optString(DATE, ""))));
        }

        return join(tags.toArray()).render();
    }
}
