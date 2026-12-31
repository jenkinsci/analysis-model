package edu.hm.hafner.analysis.parser;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.Report;
import edu.hm.hafner.analysis.Severity;
import java.io.Serial;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 * Parser for SQLFluff JSON reports.
 *
 * @author Akash Manna
 * @see <a href="https://www.sqlfluff.com/">SQLFluff</a>
 * @see <a href="https://github.com/sqlfluff/sqlfluff">SQLFluff on GitHub</a>
 */
public class SqlFluffParser extends JsonIssueParser {
    @Serial
    private static final long serialVersionUID = -1234567890123456789L;

    private static final String VIOLATIONS = "violations";
    private static final String RULE_CODE = "rule_code";
    private static final String RULE_NAME = "rule_name";
    private static final String RULE_DESCRIPTION = "rule_description";
    private static final String DESCRIPTION = "description";
    private static final String PATH = "path";
    private static final String LINE_NO = "line_no";
    private static final String END_LINE_NO = "end_line_no";
    private static final String LINE_POS = "line_pos";
    private static final String END_LINE_POS = "end_line_pos";
    private static final String FILEPATH = "filepath";
    private static final String CODE = "code";
    private static final String NAME = "name";
    private static final String START_LINE_NO = "start_line_no";
    private static final String START_LINE_POS = "start_line_pos";

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        if (jsonReport.has(VIOLATIONS)) {
            var violations = jsonReport.getJSONArray(VIOLATIONS);
            parseViolationsArray(report, violations, issueBuilder);
        }
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        parseViolationsArray(report, jsonReport, issueBuilder);
    }

    private void parseViolationsArray(final Report report, final JSONArray array, final IssueBuilder issueBuilder) {
        for (int i = 0; i < array.length(); i++) {
            var entry = array.getJSONObject(i);
            if (entry.has(VIOLATIONS) && entry.opt(VIOLATIONS) instanceof JSONArray nested) {
                var fileName = entry.optString(FILEPATH, entry.optString(PATH, "-"));
                for (int j = 0; j < nested.length(); j++) {
                    report.add(convertToIssue(nested.getJSONObject(j), issueBuilder, fileName));
                }
            } else {
                report.add(convertToIssue(entry, issueBuilder, entry.optString(PATH, "-")));
            }
        }
    }

    private Issue convertToIssue(
            final JSONObject violation, final IssueBuilder issueBuilder, final String defaultFileName) {
        var type = StringUtils.firstNonBlank(violation.optString(CODE, ""), violation.optString(RULE_CODE, ""), "-");
        var ruleName = StringUtils.firstNonBlank(violation.optString(NAME, ""), violation.optString(RULE_NAME, ""));
        var fileName = StringUtils.firstNonBlank(
                violation.optString(FILEPATH, ""), violation.optString(PATH, ""), defaultFileName);

        issueBuilder
                .setType(type)
                .setMessage(StringUtils.firstNonBlank(
                        violation.optString(DESCRIPTION, ""), ruleName, violation.optString(RULE_DESCRIPTION, "")))
                .setFileName(fileName);

        if (violation.has(START_LINE_NO)) {
            issueBuilder.setLineStart(violation.optInt(START_LINE_NO));
        } else if (violation.has(LINE_NO)) {
            issueBuilder.setLineStart(violation.optInt(LINE_NO));
        }

        if (violation.has(END_LINE_NO)) {
            issueBuilder.setLineEnd(violation.optInt(END_LINE_NO));
        }

        if (violation.has(START_LINE_POS)) {
            issueBuilder.setColumnStart(violation.optInt(START_LINE_POS));
        } else if (violation.has(LINE_POS)) {
            issueBuilder.setColumnStart(violation.optInt(LINE_POS));
        }

        if (violation.has(END_LINE_POS)) {
            issueBuilder.setColumnEnd(violation.optInt(END_LINE_POS));
        }

        return issueBuilder
                .setCategory(ruleName)
                .setSeverity(Severity.WARNING_NORMAL)
                .buildAndClean();
    }
}
