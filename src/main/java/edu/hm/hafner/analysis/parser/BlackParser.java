package edu.hm.hafner.analysis.parser;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.LookaheadParser;
import edu.hm.hafner.analysis.Severity;
import edu.hm.hafner.util.LookaheadStream;
import java.io.Serial;
import java.util.Optional;
import java.util.regex.Matcher;

/**
 * A parser for Black (Python code formatter) output.
 *
 * @author Akash Manna
 * @see <a href="https://black.readthedocs.io/">Black documentation</a>
 * @see <a href="https://github.com/psf/black">Black on GitHub</a>
 */
public class BlackParser extends LookaheadParser {
    @Serial
    private static final long serialVersionUID = -8266015919240804585L;

    private static final String DEFAULT_MESSAGE = "cannot parse";
    private static final String TARGET_VERSION = "(?: for target version Python [^:]+)?";
    private static final String BLACK_WARNING_PATTERN =
            "(?:error: cannot format (?<file>.+): Cannot parse" + TARGET_VERSION
                    + ": (?<line>\\d+):(?<col>\\d+)(?:: (?<msg>.+))?$"
                    + "|error: cannot parse" + TARGET_VERSION + ": (?<path>.+):(?<row>\\d+):(?<column>\\d+)$"
                    + "|(?<action>would reformat|reformatted) (?<rfile>.+))";

    /** Creates a new instance of {@link BlackParser}. */
    public BlackParser() {
        super(BLACK_WARNING_PATTERN);
    }

    @Override
    protected boolean isLineInteresting(final String line) {
        return line.contains("format") || line.contains("error: cannot parse");
    }

    @Override
    protected Optional<Issue> createIssue(
            final Matcher matcher, final LookaheadStream lookahead, final IssueBuilder builder) {
        if (matcher.group("action") != null) {
            var action = matcher.group("action");
            var fileName = matcher.group("rfile");
            return builder.setFileName(fileName)
                    .setMessage("\"" + fileName + "\" " + action + " by black")
                    .setCategory("formatting")
                    .setSeverity(Severity.WARNING_NORMAL)
                    .buildOptional();
        }

        if (matcher.group("file") != null) {
            builder.setFileName(matcher.group("file"))
                    .setLineStart(matcher.group("line"))
                    .setColumnStart(matcher.group("col"))
                    .setMessage(matcher.group("msg") == null ? readMessage(lookahead) : matcher.group("msg"));
        } else {
            builder.setFileName(matcher.group("path"))
                    .setLineStart(matcher.group("row"))
                    .setColumnStart(matcher.group("column"))
                    .setMessage(readMessage(lookahead));
        }
        return builder.setCategory("syntax-error").setSeverity(Severity.ERROR).buildOptional();
    }

    private String readMessage(final LookaheadStream lookahead) {
        if (!lookahead.hasNext("^    .*")) {
            return DEFAULT_MESSAGE;
        }
        lookahead.next();
        if (!lookahead.hasNext("^\\s*\\^\\s*$")) {
            return DEFAULT_MESSAGE;
        }
        lookahead.next();
        return lookahead.hasNext("^(?:ParseError|TokenError):.*") ? lookahead.next() : DEFAULT_MESSAGE;
    }
}
