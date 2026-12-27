package edu.hm.hafner.analysis.parser;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import java.io.Serial;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * A parser for Checkov JSON reports.
 *
 * @author Akash Manna
 * @see <a href="https://www.checkov.io/">Checkov</a>
 * @see <a href="https://github.com/bridgecrewio/checkov">Checkov on GitHub</a>
 */
public class CheckovParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = 1066649332927543406L;

    private static final String RESULTS = "results";
    private static final String FAILED_CHECKS = "failed_checks";
    private static final String CHECK_ID = "check_id";
    private static final String CHECK_NAME = "check_name";
    private static final String SEVERITY = "severity";
    private static final String FILE_PATH = "file_path";
    private static final String REPO_FILE_PATH = "repo_file_path";
    private static final String FILE_LINE_RANGE = "file_line_range";
    private static final String RESOURCE = "resource";
    private static final String GUIDELINE = "guideline";

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        var failedChecks = getFailedChecks(jsonReport);

        for (int i = 0; i < failedChecks.length(); i++) {
            var failedCheck = failedChecks.optJSONObject(i);
            if (failedCheck != null) {
                report.add(convertToIssue(failedCheck, issueBuilder));
            }
        }
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        for (int i = 0; i < jsonReport.length(); i++) {
            var frameworkReport = jsonReport.optJSONObject(i);
            if (frameworkReport != null) {
                parseJsonObject(report, frameworkReport, issueBuilder);
            }
        }
    }

    private JSONArray getFailedChecks(final JSONObject jsonReport) {
        var topLevelFailedChecks = jsonReport.optJSONArray(FAILED_CHECKS);
        if (topLevelFailedChecks != null) {
            return topLevelFailedChecks;
        }

        var results = jsonReport.optJSONObject(RESULTS);
        if (results != null) {
            var nestedFailedChecks = results.optJSONArray(FAILED_CHECKS);
            if (nestedFailedChecks != null) {
                return nestedFailedChecks;
            }
        }

        return new JSONArray();
    }

    private Issue convertToIssue(final JSONObject failedCheck, final IssueBuilder issueBuilder) {
        issueBuilder
                .setType(failedCheck.optString(CHECK_ID, "-"))
                .setMessage(failedCheck.optString(CHECK_NAME, "-"))
                .guessSeverity(failedCheck.optString(SEVERITY, "warning"))
                .setFileName(getFileName(failedCheck))
                .setCategory(failedCheck.optString(RESOURCE))
                .setDescription(failedCheck.optString(GUIDELINE));

        applyLineRange(failedCheck.optJSONArray(FILE_LINE_RANGE), issueBuilder);

        return issueBuilder.buildAndClean();
    }

    /**
     * Returns the file name of the failed check as a relative path. Checkov writes all paths with a leading slash, even
     * though they are relative: {@code repo_file_path} is relative to the working directory, {@code file_path} is
     * relative to the scanned directory.
     *
     * @param failedCheck the failed check
     * @return the relative path of the file, or an empty string if there is no path
     */
    private String getFileName(final JSONObject failedCheck) {
        return StringUtils.stripStart(firstNonBlank(failedCheck, REPO_FILE_PATH, FILE_PATH), "/");
    }

    private void applyLineRange(final JSONArray fileLineRange, final IssueBuilder issueBuilder) {
        if (fileLineRange == null || fileLineRange.isEmpty()) {
            return;
        }

        var lineStart = fileLineRange.optInt(0, 0);
        var lineEnd = fileLineRange.optInt(1, lineStart);

        issueBuilder.setLineStart(lineStart).setLineEnd(lineEnd);
    }
}
