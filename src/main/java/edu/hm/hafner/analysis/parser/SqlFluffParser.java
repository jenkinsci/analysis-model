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

    private static final String UNDEFINED = "-";
    private static final String VIOLATIONS = "violations";
    private static final String FILE_PATH = "filepath";
    private static final String CODE = "code";
    private static final String NAME = "name";
    private static final String START_LINE_NO = "start_line_no";
    private static final String START_LINE_POS = "start_line_pos";
    private static final String RULE_CODE = "rule_code";
    private static final String RULE_NAME = "rule_name";
    private static final String RULE_DESCRIPTION = "rule_description";
    private static final String DESCRIPTION = "description";
    private static final String PATH = "path";
    private static final String LINE_NO = "line_no";
    private static final String END_LINE_NO = "end_line_no";
    private static final String LINE_POS = "line_pos";
    private static final String END_LINE_POS = "end_line_pos";

    @Override
    protected void parseJsonObject(final Report report, final JSONObject jsonReport, final IssueBuilder issueBuilder) {
        if (jsonReport.has(VIOLATIONS)) {
            var violations = jsonReport.getJSONArray(VIOLATIONS);
            parseViolationsArray(report, violations, UNDEFINED, issueBuilder);
        }
    }

    @Override
    protected void parseJsonArray(final Report report, final JSONArray jsonReport, final IssueBuilder issueBuilder) {
        parseViolationsArray(report, jsonReport, UNDEFINED, issueBuilder);
    }

    private void parseViolationsArray(
            final Report report, final JSONArray array, final String fileName, final IssueBuilder issueBuilder) {
        for (int i = 0; i < array.length(); i++) {
            var element = array.getJSONObject(i);
            if (element.has(VIOLATIONS)) { // SQLFluff groups the violations by file
                parseViolationsArray(
                        report,
                        element.getJSONArray(VIOLATIONS),
                        element.optString(FILE_PATH, UNDEFINED),
                        issueBuilder);
            } else {
                report.add(convertToIssue(element, fileName, issueBuilder));
            }
        }
    }

    private Issue convertToIssue(final JSONObject violation, final String fileName, final IssueBuilder issueBuilder) {
        var ruleName = violation.optString(RULE_NAME, violation.optString(NAME, ""));
        issueBuilder
                .setType(violation.optString(RULE_CODE, violation.optString(CODE, UNDEFINED)))
                .setMessage(StringUtils.firstNonBlank(
                        violation.optString(DESCRIPTION, ""), ruleName, violation.optString(RULE_DESCRIPTION, "")))
                .setFileName(violation.optString(PATH, fileName));

        if (violation.has(LINE_NO)) {
            issueBuilder.setLineStart(violation.optInt(LINE_NO));
        } else if (violation.has(START_LINE_NO)) {
            issueBuilder.setLineStart(violation.optInt(START_LINE_NO));
        }

        if (violation.has(END_LINE_NO)) {
            issueBuilder.setLineEnd(violation.optInt(END_LINE_NO));
        }

        if (violation.has(LINE_POS)) {
            issueBuilder.setColumnStart(violation.optInt(LINE_POS));
        } else if (violation.has(START_LINE_POS)) {
            issueBuilder.setColumnStart(violation.optInt(START_LINE_POS));
        }

        if (violation.has(END_LINE_POS)) {
            issueBuilder.setColumnEnd(getColumnEnd(violation));
        }

        return issueBuilder
                .setCategory(ruleName)
                .setSeverity(Severity.WARNING_NORMAL)
                .buildAndClean();
    }

    private int getColumnEnd(final JSONObject violation) {
        var columnEnd = violation.optInt(END_LINE_POS);
        if (!violation.has(START_LINE_POS)) {
            return columnEnd;
        }

        // the end position in SQLFluff is exclusive, and equal to the start position if the range is empty
        var isSingleLine = violation.optInt(START_LINE_NO) == violation.optInt(END_LINE_NO);
        return Math.max(columnEnd - 1, isSingleLine ? violation.optInt(START_LINE_POS) : 1);
    }
}
