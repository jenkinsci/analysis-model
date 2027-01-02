package edu.hm.hafner.analysis.registry;

import edu.hm.hafner.analysis.IssueParser;
import edu.hm.hafner.analysis.parser.BiomeParser;

/**
 * A descriptor for Biome JSON reports.
 *
 * @author Mayank
 */
class BiomeDescriptor extends ParserDescriptor {
    private static final String ID = "biome";
    private static final String NAME = "Biome";

    BiomeDescriptor() {
        super(ID, NAME);
    }

    @Override
    protected IssueParser create(final Option... options) {
        return new BiomeParser();
    }

    @Override
    public String getHelp() {
        return "Use commandline <code>biome lint --reporter=json &gt; biome-report.json</code> "
                + "or <code>biome ci --reporter=json --colors=off &gt; biome-report.json</code> "
                + "to generate the JSON report.<br/>"
                + "Note that the JSON reporter of Biome is still experimental.<br/>"
                + "See <a href='https://biomejs.dev/reference/reporters/'>Biome reporters</a> for usage details.";
    }

    @Override
    public String getUrl() {
        return "https://biomejs.dev";
    }

    @Override
    public String getIconUrl() {
        return "https://biomejs.dev/img/favicon.svg";
    }
}
