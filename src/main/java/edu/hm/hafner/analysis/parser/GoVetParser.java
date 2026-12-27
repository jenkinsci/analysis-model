package edu.hm.hafner.analysis.parser;

import static edu.hm.hafner.analysis.Categories.guessCategory;

import edu.hm.hafner.analysis.Issue;
import edu.hm.hafner.analysis.IssueBuilder;
import edu.hm.hafner.analysis.LookaheadParser;
import edu.hm.hafner.util.LookaheadStream;
import java.io.Serial;
import java.util.Optional;
import java.util.regex.Matcher;

/**
 * A parser for the go vet tool in the Go toolchain.
 *
 * @author Ryan Cox
 */
public class GoVetParser extends LookaheadParser {
    @Serial
    private static final long serialVersionUID = 1451787851164850844L;

    // ui_colored_test.go:59: missing argument for Fatalf("%#v"): format reads arg 2, have only 1 args
    // ./main.go:12:5: unreachable code
    // vet: ./main.go:3:7: undefined: x
    private static final String GOVET_WARNING_PATTERN = "^(?:vet: )?(.+?):(\\d+):(?:(\\d+):)?\\s*(.*)$";

    /** Creates a new instance of {@link GoVetParser}. */
    public GoVetParser() {
        super(GOVET_WARNING_PATTERN);
    }

    @Override
    protected Optional<Issue> createIssue(
            final Matcher matcher, final LookaheadStream lookahead, final IssueBuilder builder) {
        var message = matcher.group(4);
        return builder.setFileName(matcher.group(1))
                .setLineStart(matcher.group(2))
                .setColumnStart(matcher.group(3))
                .setCategory(guessCategory(message))
                .setMessage(message)
                .buildOptional();
    }
}
