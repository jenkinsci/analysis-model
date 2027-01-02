<!--- DO NOT EDIT -- Generated at 2027-01-02T13:00:09.048027814 - Run the `main` method of `ParserRegistry` to regenerate after changing parsers -- DO NOT EDIT --->

# Supported Report Formats

The static analysis model supports the following report formats.

If your tool is not yet supported, you can
1. export the issues of your tool to the native XML or JSON format (or any other format).
2. provide a [pull request](https://github.com/jenkinsci/analysis-model/pulls) with a new parser.

If your tool is supported, but some properties are missing (icon, URL, etc.), please file a [pull request](https://github.com/jenkinsci/analysis-model/pulls).

<table>
    <thead>
        <tr>
            <th>
                ID
            </th>
            <th>
                Icons
            </th>
            <th>
                Name
            </th>
            <th>
                Default Pattern
            </th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td>
                codeguru-security
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://docs.aws.amazon.com/cli/latest/reference/codeguru-security/get-findings.html">
                    AWS CodeGuru Security
                </a>
            </td>
            <td>
                **/codeguru-security-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>aws codeguru-security get-findings --scan-name &lt;scan-name&gt; --output json > codeguru-security-report.json</code> to generate JSON output.<br/>See <a href='https://docs.aws.amazon.com/cli/latest/reference/codeguru-security/get-findings.html'>AWS CodeGuru Security get-findings</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                acu-cobol
            </td>
            <td>
                -
            </td>
            <td>
                AcuCobol
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                gnat
            </td>
            <td>
                -
            </td>
            <td>
                Ada Compiler (gnat)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                anchore-ctl
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://docs.anchore.com/current/docs/using/cli_usage/images/">
                    AnchoreCTL
                </a>
            </td>
            <td>
                **/*vulnerabilities*.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>anchorectl image one-time-scan -o json IMAGE &gt; anchorectl-scan.json</code>, see <a href="https://docs.anchore.com/current/docs/using/cli_usage/images/">anchorectl documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                android-lint
            </td>
            <td>
                -
            </td>
            <td>
                Android Lint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use the flag -p.
            </td>
        </tr>
        <tr>
            <td>
                ansible-later
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/benc-uk/icon-collection/master/logos/ansible.svg" alt="Ansible Later" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/thegeeklab/ansible-later">
                    Ansible Later
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use -p flag.
            </td>
        </tr>
        <tr>
            <td>
                ansiblelint
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/benc-uk/icon-collection/master/logos/ansible.svg" alt="Ansible Lint" height="64" width="64">
            </td>
            <td>
                <a href="https://ansible.readthedocs.io/projects/lint/">
                    Ansible Lint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use the flag -p.
            </td>
        </tr>
        <tr>
            <td>
                scannercli
            </td>
            <td>
                <img src="https://github.com/aquasecurity/aqua-operator/raw/master/images/logo.svg" alt="Aqua Scanner" height="64" width="64">
            </td>
            <td>
                <a href="https://support.aquasec.com/support/solutions/articles/16000120206">
                    Aqua Scanner
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>scannercli scan &#x27;image&#x27; --jsonfile results.json</code>, see <a href="https://support.aquasec.com/support/solutions/articles/16000120206">Aqua Scanner CLI</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                trivy
            </td>
            <td>
                <img src="https://github.com/aquasecurity/trivy/blob/main/docs/imgs/logo.png?raw=true" alt="Aquasec Trivy" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/aquasecurity/trivy">
                    Aquasec Trivy
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>trivy image -f json -o results.json &#x27;image&#x27;</code>, see <a href="https://github.com/aquasecurity/trivy">tivy on Github</a> for usage details. <p>Supported scanners:</p> <ul><li><a href="https://trivy.dev/latest/docs/scanner/vulnerability/">Vulnerability Scanner</a></li><li><a href="https://trivy.dev/latest/docs/scanner/misconfiguration/">Misconfiguration Scanner</a></li></ul>
            </td>
        </tr>
        <tr>
            <td>
                armcc
            </td>
            <td>
                -
            </td>
            <td>
                Armcc Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                aspectj
            </td>
            <td>
                -
            </td>
            <td>
                AspectJ
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                bandit
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/PyCQA/bandit/main/logo/logo.svg" alt="Bandit" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/PyCQA/bandit">
                    Bandit
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                biome
            </td>
            <td>
                <img src="https://biomejs.dev/img/favicon.svg" alt="Biome" height="64" width="64">
            </td>
            <td>
                <a href="https://biomejs.dev">
                    Biome
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>biome lint --reporter=json &gt; biome-report.json</code> or <code>biome ci --reporter=json --colors=off &gt; biome-report.json</code> to generate the JSON report.<br/>Note that the JSON reporter of Biome is still experimental.<br/>See <a href='https://biomejs.dev/reference/reporters/'>Biome reporters</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                black
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/psf/black/main/docs/_static/logo2-readme.png" alt="Black" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/psf/black">
                    Black
                </a>
            </td>
            <td>
                **/black-report.txt
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>black --check. 2&gt;&amp;1 | tee black-report.txt</code> to capture output.<br/>See <a href='https://black.readthedocs.io/'>Black documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                bluepearl
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://bluepearlsoftware.com/visual-verification-suite/">
                    Blue Pearl Visual Verification Suite
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                brakeman
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://brakemanscanner.org">
                    Brakeman
                </a>
            </td>
            <td>
                **/brakeman-output.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Reads Brakeman JSON reports. Use commandline <code>brakeman -o brakeman-output.json</code> output.<br/>See <a href='https://brakemanscanner.org/docs/jenkins/'>Brakeman documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                buckminster
            </td>
            <td>
                -
            </td>
            <td>
                Buckminster
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                ccm
            </td>
            <td>
                -
            </td>
            <td>
                CCM
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                cfn-lint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/aws-cloudformation/cfn-lint">
                    CFN-Lint
                </a>
            </td>
            <td>
                **/cfn-lint-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>cfn-lint --format json</code> to generate JSON output.<br/>See <a href='https://github.com/aws-cloudformation/cfn-lint'>cfn-lint on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                cfn-nag
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/stelligent/cfn_nag">
                    CFN-Nag
                </a>
            </td>
            <td>
                **/cfn-nag-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>cfn_nag_scan --input-path. --output-format json</code> to generate JSON output.<br/>See <a href='https://github.com/stelligent/cfn_nag'>cfn_nag on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                cmake
            </td>
            <td>
                <img src="https://cmake.org/wp-content/uploads/2023/08/CMake-Mark-1.svg" alt="CMake" height="64" width="64">
            </td>
            <td>
                <a href="https://cmake.org/">
                    CMake
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                cpd
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://pmd.github.io/latest/pmd_userdocs_cpd.html">
                    CPD
                </a>
            </td>
            <td>
                **/cpd.xml
            </td>
        </tr>
        <tr>
            <td>
                cppcheck
            </td>
            <td>
                -
            </td>
            <td>
                CPPCheck
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use options --xml --xml-version=2
            </td>
        </tr>
        <tr>
            <td>
                csslint
            </td>
            <td>
                -
            </td>
            <td>
                CSS-Lint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                cadence
            </td>
            <td>
                -
            </td>
            <td>
                Cadence Incisive
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                cargo-audit
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/rustsec/cargo-audit">
                    Cargo Audit
                </a>
            </td>
            <td>
                **/cargo-audit.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>cargo audit --json &gt; cargo-audit.json</code> to generate JSON output.<br/>See <a href='https://github.com/rustsec/cargo-audit'>cargo-audit on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                cargo
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://doc.rust-lang.org/cargo/commands/cargo-check.html">
                    Cargo Check
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>cargo check --message-format json</code>
            </td>
        </tr>
        <tr>
            <td>
                clippy
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/rust-lang/rust-clippy">
                    Cargo Clippy
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                checkstyle
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/checkstyle/checkstyle/master/src/site/resources/images/checkstyle_logo_small_64.png" alt="CheckStyle" height="64" width="64">
            </td>
            <td>
                <a href="https://checkstyle.org">
                    CheckStyle
                </a>
            </td>
            <td>
                **/checkstyle-result.xml
            </td>
        </tr>
        <tr>
            <td>
                checkov
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.checkov.io/">
                    Checkov
                </a>
            </td>
            <td>
                **/checkov-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>checkov --directory . --output json &gt; checkov-report.json</code> to generate JSON output.<br/>See <a href='https://www.checkov.io/'>Checkov documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                clair
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/arminc/clair-scanner">
                    Clair Scanner
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Reads Clair json data. Use commandline <code>clair-scanner --report="/target/clair.json"</code> output.<br/>See <a href='https://github.com/arminc/clair-scanner'>clair-scanner on Github</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                clang
            </td>
            <td>
                -
            </td>
            <td>
                Clang (LLVM based)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                clang-analyzer
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://clang-analyzer.llvm.org">
                    Clang Analyzer
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use options --analyze --analyzer-output plist-multi-file
            </td>
        </tr>
        <tr>
            <td>
                clang-tidy
            </td>
            <td>
                -
            </td>
            <td>
                Clang-Tidy
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                code-analysis
            </td>
            <td>
                -
            </td>
            <td>
                Code Analysis
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                code-climate
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://codeclimate.com/">
                    Code Climate
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                code-generator
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.mathworks.com/help/stats/code-generation.html">
                    Code Generator Tool
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                code-checker
            </td>
            <td>
                -
            </td>
            <td>
                CodeChecker
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                codenarc
            </td>
            <td>
                -
            </td>
            <td>
                CodeNarc
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                cookstyle
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/chef/cookstyle">
                    Cookstyle
                </a>
            </td>
            <td>
                **/cookstyle-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>cookstyle --format json</code> to generate JSON output.<br/>See <a href='https://github.com/chef/cookstyle'>Cookstyle on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                coolflux
            </td>
            <td>
                -
            </td>
            <td>
                Coolflux DSP Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                coverity
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://scan.coverity.com/">
                    Coverity Scan
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                cpplint
            </td>
            <td>
                -
            </td>
            <td>
                Cpplint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: You need to use the Eclipse format with the option <code>--output=eclipse</code>
            </td>
        </tr>
        <tr>
            <td>
                crosscore-embedded-studio
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.analog.com/en/design-center/evaluation-hardware-and-software/software/adswt-cces.html">
                    CrossCore Embedded Studio (CCES)
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                dscanner
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/dlang-community/D-Scanner">
                    DScanner
                </a>
            </td>
            <td>
                **/dscanner-report.json
            </td>
        </tr>
        <tr>
            <td>
                darkmoon
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/ASCIT31/Dark-Moon/master/docs/pics/logo_blue.png" alt="Darkmoon" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/ASCIT31/Dark-Moon">
                    Darkmoon
                </a>
            </td>
            <td>
                **/darkmoon-*.json
            </td>
        </tr>
        <tr>
            <td colspan="4">
                :bulb: Run the <a href="https://github.com/ASCIT31/darkmoon-action">Darkmoon GitHub Action</a> with <code>report-format: json</code> to write the findings of an assessment to <code>darkmoon-&amp;lt;campaign&amp;gt;.json</code>. <br> Findings carry the exploitation status, CVSS, CVE and MITRE ATT&amp;amp;CK data.
            </td>
        </tr>
        <tr>
            <td>
                dart
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://dart.dev/">
                    Dart Analyze
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                dependency-track
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/DependencyTrack/branding/main/dt-icon.svg" alt="Dependency-Track" height="64" width="64">
            </td>
            <td>
                <a href="https://dependencytrack.org/">
                    Dependency-Track
                </a>
            </td>
            <td>
                **/dependency-track-findings.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Export findings from the Dependency-Track REST API using: <br> <code>GET /api/v1/finding/project/{uuid}/export</code>, then save the response to a file. See <a href="https://docs.dependencytrack.org/integrations/file-formats/">Dependency-Track File Formats</a> for details.
            </td>
        </tr>
        <tr>
            <td>
                detectify
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://developer.detectify.com/v2">
                    Detectify
                </a>
            </td>
            <td>
                **/detectify-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use the Detectify API to export vulnerabilities in JSON format from <code>GET /vulnerabilities/</code>. See the Detectify API documentation for details. <ul><li><a href="https://developer.detectify.com/v2">Detectify API</a></li><li><a href="https://docs.detectify.com/web-application-security-testing/results">Results</a></li></ul>
            </td>
        </tr>
        <tr>
            <td>
                detekt
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://detekt.github.io/detekt">
                    Detekt
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use option --output-format xml.
            </td>
        </tr>
        <tr>
            <td>
                docfx
            </td>
            <td>
                -
            </td>
            <td>
                DocFX
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                dockerlint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/projectatomic/dockerfile_lint">
                    Dockerfile Lint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>dockerfile_lint -j</code> output.<br/>See <a href='https://github.com/projectatomic/dockerfile_lint'>dockerfile_lint on Github</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                doxygen
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/doxygen/doxygen/master/doc/doxygen_logo.svg" alt="Doxygen" height="64" width="64">
            </td>
            <td>
                <a href="https://www.doxygen.nl/">
                    Doxygen
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Execute doxygen:As <b>shell</b> command <code>( cat Doxyfile; echo WARN_FORMAT='$file:$line: $text' ) | doxygen -</code>As <b>batch</b> command <code>( type Doxyfile & echo WARN_FORMAT='$file:$line: $text' ) | doxygen -</code>
            </td>
        </tr>
        <tr>
            <td>
                dr-memory
            </td>
            <td>
                -
            </td>
            <td>
                Dr. Memory
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                eslint
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/eslint/eslint/main/docs/src/static/icon.svg" alt="ESLint" height="64" width="64">
            </td>
            <td>
                <a href="https://eslint.org">
                    ESLint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use option <code>--format json</code> (recommend), <code>--format json-with-metadata</code> or <code>--format checkstyle</code> (deprecated).
            </td>
        </tr>
        <tr>
            <td>
                eclipse
            </td>
            <td>
                -
            </td>
            <td>
                Eclipse ECJ
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p><p>Create an output file that contains Eclipse ECJ output, in either XML or text format.</p><p>To log in XML format, specify &quot;.xml&quot; as the file extension to the -log argument:</p><p><code>java -jar ecj.jar -log &lt;logfile&gt;.xml &lt;other arguments&gt;</code></p><p>To log in text format, specify any file extension except &quot;.xml&quot; to the -log argument:</p><p><code>java -jar ecj.jar -log &lt;logfile&gt;.log &lt;other arguments&gt;</code></p></p>
            </td>
        </tr>
        <tr>
            <td>
                embedded-engineer
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.lieberlieber.com/embedded-engineer/">
                    Embedded Engineer Tool
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                erlc
            </td>
            <td>
                -
            </td>
            <td>
                Erlang Compiler (erlc)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                error-prone
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://errorprone.info">
                    Error Prone
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                fossa
            </td>
            <td>
                <img src="https://github.com/fossas/fossa-cli/blob/master/docs/assets/header.png?raw=true" alt="FOSSA" height="64" width="64">
            </td>
            <td>
                <a href="https://docs.fossa.com/">
                    FOSSA
                </a>
            </td>
            <td>
                **/fossa-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>fossa test --format json &gt; fossa-report.json</code> to generate JSON output.<br/>See <a href='https://docs.fossa.com/'>FOSSA documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                findbugs
            </td>
            <td>
                -
            </td>
            <td>
                FindBugs
            </td>
            <td>
                **/findbugsXml.xml
            </td>
        </tr>
        <tr>
            <td>
                flake8
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://flake8.pycqa.org/">
                    Flake8
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>Run flake8 as <code>flake8 --format=pylint</code></p>
            </td>
        </tr>
        <tr>
            <td>
                flawfinder
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://dwheeler.com/flawfinder/">
                    FlawFinder
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>flawfinder -S</code>.
            </td>
        </tr>
        <tr>
            <td>
                flex
            </td>
            <td>
                -
            </td>
            <td>
                Flex SDK Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                flow
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/facebook/flow/main/website/static/img/logo.svg" alt="Flow" height="64" width="64">
            </td>
            <td>
                <a href="https://flow.org/">
                    Flow
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                foodcritic
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/Foodcritic/foodcritic-site/master/source/images/foodcritic.png" alt="Foodcritic" height="64" width="64">
            </td>
            <td>
                <a href="http://www.foodcritic.io/">
                    Foodcritic
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                fortifyssc
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.microfocus.com/en-us/cyberres/application-security/software-security-center">
                    Fortify SSC
                </a>
            </td>
            <td>
                **/fortifyssc.json
            </td>
        </tr>
        <tr>
            <td>
                fxcop
            </td>
            <td>
                -
            </td>
            <td>
                FxCop
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                ghs-multi
            </td>
            <td>
                -
            </td>
            <td>
                GHS Multi Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                gcc
            </td>
            <td>
                -
            </td>
            <td>
                GNU C Compiler (GCC)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>Parses warnings and errors generated by GCC version 4 and newer (including GCC 5–15+). Use this parser for modern GCC compilers that output messages in the standard format like:</p><p><code>file.c:10:5: warning: unused variable 'x' [-Wunused-variable]</code></p><p>For very old GCC versions (pre-GCC 4), use the 'gcc3' parser instead.</p>
            </td>
        </tr>
        <tr>
            <td>
                gcc3
            </td>
            <td>
                -
            </td>
            <td>
                GNU C Compiler (Legacy, pre-GCC 4)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>Parses warnings and errors from legacy GCC compilers (versions older than GCC 4). This parser uses an older, simpler warning format.</p><p>For modern GCC versions (GCC 4 and newer, including GCC 5–15), use the 'gcc' parser instead, which supports the newer format with additional context like:</p><p><code>file.c:10:5: warning: unused variable 'x' [-Wunused-variable]</code></p>
            </td>
        </tr>
        <tr>
            <td>
                fortran
            </td>
            <td>
                -
            </td>
            <td>
                GNU Fortran Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                gendarme
            </td>
            <td>
                -
            </td>
            <td>
                Gendarme
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                gitguardian
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.gitguardian.com/">
                    GitGuardian
                </a>
            </td>
            <td>
                **/gitguardian-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>ggshield secret scan path --recursive --json > gitguardian-report.json</code> to generate JSON output.<br/>See <a href='https://docs.gitguardian.com/ggshield-docs/reference/secret/scan/path'>GitGuardian ggshield documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                gitleaks
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/zricethezav/gitleaks">
                    Gitleaks
                </a>
            </td>
            <td>
                **/gitleaks.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>gitleaks git --report-format json --report-path gitleaks.json</code> to generate JSON output.<br/>See <a href='https://github.com/zricethezav/gitleaks'>gitleaks on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                golint
            </td>
            <td>
                -
            </td>
            <td>
                Go Lint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                go-vet
            </td>
            <td>
                -
            </td>
            <td>
                Go Vet
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                gradle-lint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/nebula-plugins/gradle-lint-plugin">
                    Gradle Lint
                </a>
            </td>
            <td>
                **/gradle-lint-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Configure <code>gradleLint { reportFormat = 'json' }</code> in your <code>build.gradle</code> and run <code>./gradlew generateGradleLintReport</code> to generate a JSON report.<br/>See <a href='https://github.com/nebula-plugins/gradle-lint-plugin'>Gradle Lint Plugin</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                grype
            </td>
            <td>
                <img src="https://user-images.githubusercontent.com/5199289/136855393-d0a9eef9-ccf1-4e2b-9d7c-7aad16a567e5.png" alt="Grype" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/anchore/grype">
                    Grype
                </a>
            </td>
            <td>
                **/grype-report.json
            </td>
        </tr>
        <tr>
            <td>
                hadolint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/hadolint/hadolint">
                    HadoLint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>hadolint --format json Dockerfile</code> output.<br/>See <a href='https://github.com/hadolint/hadolint'>hadolint on Github</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                iar-cstat
            </td>
            <td>
                -
            </td>
            <td>
                IAR C-STAT
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>The IAR C-STAT static analysis tool finds potential issues in code by doing an analysis on the source code level. Use the following icstat command to generate the output on stdout in the correct format: <pre><code>icstat --db a.db --checks checks.ch commands commands.txt</code></pre> where the commands.txt contains: <pre><code>analyze - iccxxxxcompiler_opts cstat1.c
analyze - iccxxxxcompiler_opts cstat2.c</pre></code>For details check the IAR C-STAT guide.</p>
            </td>
        </tr>
        <tr>
            <td>
                iar
            </td>
            <td>
                -
            </td>
            <td>
                IAR Compiler (C/C++)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: The IAR compilers need to be started with option <strong>--no_wrap_diagnostics</strong>. Then the IAR compilers will create single-line warnings.
            </td>
        </tr>
        <tr>
            <td>
                xlc
            </td>
            <td>
                -
            </td>
            <td>
                IBM XLC Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                iblinter
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/IBDecodable/IBLinter">
                    IbLinter
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use configuration reporter: \”checkstyle\”.
            </td>
        </tr>
        <tr>
            <td>
                infer
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/facebook/infer/main/website/static/img/logo.png" alt="Infer" height="64" width="64">
            </td>
            <td>
                <a href="https://fbinfer.com">
                    Infer
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use option --pmd-xml.
            </td>
        </tr>
        <tr>
            <td>
                intel
            </td>
            <td>
                -
            </td>
            <td>
                Intel Compiler (C, Fortran)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                intelephense
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://intelephense.com/">
                    Intelephense
                </a>
            </td>
            <td>
                **/intelephense-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Export Intelephense diagnostics as JSON with the publishDiagnostics payload.
            </td>
        </tr>
        <tr>
            <td>
                idea
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.jetbrains.com/help/idea/code-inspection.html">
                    IntelliJ IDEA Inspections
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                jc-report
            </td>
            <td>
                -
            </td>
            <td>
                JCReport
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                jslint
            </td>
            <td>
                -
            </td>
            <td>
                JSLint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                junit
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://junit.org">
                    JUnit
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                java
            </td>
            <td>
                -
            </td>
            <td>
                Java Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                javadoc-warnings
            </td>
            <td>
                -
            </td>
            <td>
                JavaDoc
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                js-hint
            </td>
            <td>
                -
            </td>
            <td>
                JsHint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                kics
            </td>
            <td>
                <img src="https://github.com/Checkmarx/kics/blob/master/docs/img/icon.svg?raw=true" alt="KICS" height="64" width="64">
            </td>
            <td>
                <a href="https://docs.kics.io/latest/">
                    KICS
                </a>
            </td>
            <td>
                **/results.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>kics scan -p &lt;path&gt; -o./ --report-formats json</code> to generate results.json, see <a href="https://docs.kics.io/latest/">KICS</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                klocwork
            </td>
            <td>
                -
            </td>
            <td>
                Klocwork
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                kotlin
            </td>
            <td>
                -
            </td>
            <td>
                Kotlin
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                ktlint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://ktlint.github.io">
                    KtLint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use option --reporter=checkstyle.
            </td>
        </tr>
        <tr>
            <td>
                kube-hunter
            </td>
            <td>
                <img src="https://github.com/aquasecurity/kube-hunter/blob/main/kube-hunter.png?raw=true" alt="Kube Hunter" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/aquasecurity/kube-hunter">
                    Kube Hunter
                </a>
            </td>
            <td>
                **/kube-hunter.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>kube-hunter --report json --dispatch stdout &gt; kube-hunter.json</code> output.<br/>See <a href='https://github.com/aquasecurity/kube-hunter'>Kube Hunter on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                kube-linter
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/stackrox/kube-linter">
                    KubeLinter
                </a>
            </td>
            <td>
                **/kube-linter.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>kube-linter lint --format json --output kube-linter.json</code> output.<br/>See <a href='https://github.com/stackrox/kube-linter'>KubeLinter on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                kube-score
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/zegl/kube-score">
                    KubeScore
                </a>
            </td>
            <td>
                **/kube-score.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>kube-score score -o json &gt; kube-score.json</code> output.<br/>See <a href='https://github.com/zegl/kube-score'>kube-score on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                kubesec
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://kubesec.io/">
                    Kubesec
                </a>
            </td>
            <td>
                **/kubesec.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>kubesec scan deployment.yaml --format json --output kubesec.json</code> to generate JSON output.<br/>See <a href='https://kubesec.io/'>Kubesec</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                kyverno
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://kyverno.io/">
                    Kyverno
                </a>
            </td>
            <td>
                **/kyverno-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>kyverno apply policy.yaml resource.yaml --output json</code> to generate JSON output.<br/>See <a href='https://kyverno.io/docs/kyverno-cli/commands/apply/'>Kyverno CLI documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                msbuild
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/dotnet/msbuild">
                    MSBuild
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                markdownlint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/DavidAnson/markdownlint">
                    MarkdownLint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>markdownlint --json --output markdownlint.json "**/*.md"</code> from markdownlint-cli to generate JSON output.<br/>See <a href='https://github.com/igorshubovych/markdownlint-cli'>markdownlint-cli on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                maven-warnings
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://maven.apache.org/">
                    Maven
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                taglist
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.mojohaus.org/taglist-maven-plugin">
                    Maven Taglist Plugin
                </a>
            </td>
            <td>
                **/taglist.xml
            </td>
        </tr>
        <tr>
            <td>
                modelsim
            </td>
            <td>
                -
            </td>
            <td>
                Mentor Graphics Modelsim/Questa Simulators
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                metrowerks
            </td>
            <td>
                -
            </td>
            <td>
                Metrowerks CodeWarrior Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p><p>Ensure that the output from the CodeWarrior build tools is in the expected format. If there are warnings present, but they are not found, then it is likely that the format is incorrect. The mwccarm compiler and mwldarm linker tools may support a configurable message style. This can be used to enforce the expected output format, which may be different from Metrowerks CodeWarrior (and thus require a different tool). For example the following could be appended to the build flags:</p><p><code>-msgstyle gcc -nowraplines</code></p></p>
            </td>
        </tr>
        <tr>
            <td>
                mypy
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://mypy-lang.org/">
                    MyPy
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                nag-fortran
            </td>
            <td>
                -
            </td>
            <td>
                NAG Fortran Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                native
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/jenkinsci/warnings-ng-plugin/blob/master/doc/Documentation.md#export-your-issues-into-a-supported-format">
                    Native Analysis Model Format
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>Create an output file that contains issues in the native analysis-model format, in either XML or JSON. The parser is even capable of reading individual lines of a log file that contains issues in JSON format.</p>
            </td>
        </tr>
        <tr>
            <td>
                nix
            </td>
            <td>
                <img src="https://brand.nixos.org/logos/nixos-logo-default-gradient-black-regular-horizontal-recommended.svg" alt="Nix" height="64" width="64">
            </td>
            <td>
                <a href="https://nixos.org/">
                    Nix
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                osv-scanner
            </td>
            <td>
                <img src="https://github.com/google/osv-scanner/blob/main/docs/images/osv-scanner-full-logo-darkmode.png" alt="OSV-Scanner" height="64" width="64">
            </td>
            <td>
                <a href="https://google.github.io/osv-scanner/">
                    OSV-Scanner
                </a>
            </td>
            <td>
                **/osv-scanner-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>osv-scanner scan --format json /path/to/project &gt; osv-scanner-report.json</code> to generate a JSON report.<br/>See <a href='https://google.github.io/osv-scanner/'>OSV-Scanner documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                ot-docker-linter
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/opstree/OT-Dockerlinter">
                    OT Docker Linter
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>ot-docker-linter audit --docker.file Dockerfile -o json</code> output.<br/>See <a href='https://github.com/opstree/OT-Dockerlinter'>ot-docker-linter on Github</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                owasp-dependency-check
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/jeremylong/DependencyCheck/main/src/site/resources/images/logo.svg" alt="OWASP Dependency Check" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/jeremylong/DependencyCheck">
                    OWASP Dependency Check
                </a>
            </td>
            <td>
                **/dependency-check-report.json
            </td>
        </tr>
        <tr>
            <td>
                openapi-validator
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/IBM/openapi-validator">
                    OpenAPI Validator
                </a>
            </td>
            <td>
                **/openapi-validator-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>lint-openapi --json your-api.yaml &gt; openapi-validator-report.json</code> to generate JSON output.<br/>See <a href='https://github.com/IBM/openapi-validator'>IBM OpenAPI Validator on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                openscap
            </td>
            <td>
                <img src="https://github.com/OpenSCAP/openscap/blob/main/docs/manual/images/vertical-logo.png" alt="OpenSCAP" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/OpenSCAP/openscap">
                    OpenSCAP
                </a>
            </td>
            <td>
                **/openscap-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>oscap scan --results-arf results.xml --report report.html</code> to generate reports. Convert ARF to JSON for automated parsing.<br/>See <a href='https://github.com/OpenSCAP/openscap'>OpenSCAP on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                invalids
            </td>
            <td>
                -
            </td>
            <td>
                Oracle Invalids
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                pclint
            </td>
            <td>
                -
            </td>
            <td>
                PC-Lint Tool
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>Use the following PC-Lint properties to create an output file in the correct format: <pre><code>-v // turn off verbosity
-width(0) // don't insert line breaks (unlimited output width)
-"format=%f(%l): %t %n: %m"
-hs1 // The height of a message should be 1
</code></pre></p>
            </td>
        </tr>
        <tr>
            <td>
                pep8
            </td>
            <td>
                -
            </td>
            <td>
                PEP8
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                php-md
            </td>
            <td>
                <img src="https://phpmd.org/images/logo.png" alt="PHP Mess Detector" height="64" width="64">
            </td>
            <td>
                <a href="https://phpmd.org/">
                    PHP Mess Detector
                </a>
            </td>
            <td>
                **/phpmd-report.json
            </td>
        </tr>
        <tr>
            <td>
                php
            </td>
            <td>
                -
            </td>
            <td>
                PHP Runtime
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                phpstan
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/phpstan/phpstan">
                    PHPStan
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use the options: --no-progress --error-format checkstyle
            </td>
        </tr>
        <tr>
            <td>
                php-code-sniffer
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/squizlabs/PHP_CodeSniffer">
                    PHP_CodeSniffer
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use option --report=checkstyle.
            </td>
        </tr>
        <tr>
            <td>
                pit
            </td>
            <td>
                <img src="https://pitest.org/images/pit-black-150x152.png" alt="PIT" height="64" width="64">
            </td>
            <td>
                <a href="https://pitest.org">
                    PIT
                </a>
            </td>
            <td>
                **/mutations.xml
            </td>
        </tr>
        <tr>
            <td>
                pmd
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/pmd/pmd/master/docs/images/logo/PMD_small.svg" alt="PMD" height="64" width="64">
            </td>
            <td>
                <a href="https://pmd.github.io">
                    PMD
                </a>
            </td>
            <td>
                **/pmd.xml
            </td>
        </tr>
        <tr>
            <td>
                prefast
            </td>
            <td>
                -
            </td>
            <td>
                PREfast
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                pvs-studio
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://pvs-studio.com/en/pvs-studio/">
                    PVS-Studio
                </a>
            </td>
            <td>
                **/*.plog
            </td>
        </tr>
        <tr>
            <td>
                perforce
            </td>
            <td>
                -
            </td>
            <td>
                Perforce Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                perl-critic
            </td>
            <td>
                -
            </td>
            <td>
                Perl::Critic
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                phan
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/phan/phan">
                    Phan
                </a>
            </td>
            <td>
                **/phan-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use <code>phan --output-mode json &gt; phan-report.json</code> to generate JSON output.<br/>See <a href='https://github.com/phan/phan'>Phan on GitHub</a> for usage details. See <a href='https://phpqa.io/projects/phan.html'>Phan documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                polyspace-parser
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.mathworks.com/products/polyspace.html">
                    Polyspace Tool
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Reads reports of Polyspace Static Analysis Tool by MathWorks. Used for <a href='https://www.mathworks.com/help/bugfinder/ref/polyspaceresultsexport.html?s_tid=srchtitle_polyspace-results-export_1'>BugFinder</a> and  <a href='https://www.mathworks.com/help/codeprover/ref/polyspaceresultsexport.html?s_tid=srchtitle_polyspace-results-export_2'>CodeProver</a> result files.<br/>Report can be generated with command: polyspace-results-export -format csv -results-dir <RESULTS> -output-name <CSVFILE> -key <KEY>
            </td>
        </tr>
        <tr>
            <td>
                prisma-cloud
            </td>
            <td>
                <img src="https://github.com/PaloAltoNetworks/prisma-cloud-docs/blob/master/docs/api/cdn/prisma-cloud-logo.png?raw=true" alt="Prisma Cloud" height="64" width="64">
            </td>
            <td>
                <a href="https://www.paloaltonetworks.com/prisma/cloud">
                    Prisma Cloud
                </a>
            </td>
            <td>
                **/prisma-cloud-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>twistcli images scan --output-file prisma-cloud-report.json &lt;IMAGE&gt;</code> to generate JSON output.<br/>See <a href='https://docs.prismacloud.io/en/enterprise-edition/content-collections/runtime-security/tools/twistcli-scan-images'>twistcli documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                protolint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/yoheimuta/protolint">
                    ProtoLint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use protolint with options <code>-reporter=json -output_file=protolint-report.json</code>, see <a href="https://github.com/yoheimuta/protolint?tab=readme-ov-file#usage">protoLint CLI options</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                psalm
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://psalm.dev/">
                    Psalm
                </a>
            </td>
            <td>
                **/psalm-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>psalm --output-format=json > psalm-report.json</code> to generate JSON output. See <a href='https://github.com/vimeo/psalm'>Psalm on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                puppetlint
            </td>
            <td>
                -
            </td>
            <td>
                Puppet Lint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: You will need a recent enough version that supports <code>--log-format flag</code>. When running puppet-lint, make sure you use the log format <code>%{path}:%{line}:%{check}:%{KIND}:%{message}</code>. <br> Complete example: <br> <code>find. -iname *.pp -exec puppet-lint --log-format &quot;%{path}:%{line}:%{check}:%{KIND}:%{message}&quot; {} \;</code>
            </td>
        </tr>
        <tr>
            <td>
                pydocstyle
            </td>
            <td>
                -
            </td>
            <td>
                PyDocStyle
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                pylint
            </td>
            <td>
                -
            </td>
            <td>
                Pylint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>Start Pylint using this custom message template (can also be configured via a pylintrc configuration file):<p><code>pylint --msg-template='{path}:{line}: [{msg_id}, {obj}] {msg} ({symbol})' modules_or_packages > pylint.log</code></p></p>
            </td>
        </tr>
        <tr>
            <td>
                pyright
            </td>
            <td>
                <img src="https://github.com/microsoft/pyright/blob/main/docs/img/PyrightLarge.png" alt="Pyright" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/microsoft/pyright">
                    Pyright
                </a>
            </td>
            <td>
                **/pyright-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>pyright --outputjson &gt; pyright-report.json</code> to generate JSON output.<br/>See <a href='https://github.com/microsoft/pyright'>Pyright on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                qac
            </td>
            <td>
                -
            </td>
            <td>
                QA-C Sourcecode Analyser
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                qt-translation
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.qt.io">
                    Qt translations
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Reads translation files of Qt, which are created by "lupdate" or "Linguist".
            </td>
        </tr>
        <tr>
            <td>
                dupfinder
            </td>
            <td>
                -
            </td>
            <td>
                Resharper DupFinder
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                resharper
            </td>
            <td>
                -
            </td>
            <td>
                Resharper Inspections
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                revapi
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://revapi.org/revapi-site/main/index.html">
                    Revapi
                </a>
            </td>
            <td>
                **/target/revapi-result.json
            </td>
        </tr>
        <tr>
            <td>
                revive
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/mgechev/revive">
                    Revive
                </a>
            </td>
            <td>
                **/revive-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>revive -formatter json./...</code> to generate JSON output.<br/>See <a href='https://github.com/mgechev/revive'>Revive on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                robocopy
            </td>
            <td>
                -
            </td>
            <td>
                Robocopy
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                rflint
            </td>
            <td>
                -
            </td>
            <td>
                Robot Framework Lint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                rubocop
            </td>
            <td>
                -
            </td>
            <td>
                Rubocop
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>rubocop --format progress</code>.
            </td>
        </tr>
        <tr>
            <td>
                ruff
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/astral-sh/ruff/main/docs/assets/bolt.svg" alt="Ruff" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/astral-sh/ruff">
                    Ruff
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>ruff check --output-format=json</code> to generate the JSON report.<br/>See <a href='https://docs.astral.sh/ruff/'>Ruff Documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                sarif
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/oasis-tcs/sarif-spec">
                    SARIF
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                sqlfluff
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.sqlfluff.com/">
                    SQLFluff
                </a>
            </td>
            <td>
                **/sqlfluff.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>sqlfluff lint --format json &gt; sqlfluff.json</code> to generate JSON output.<br/>See <a href='https://www.sqlfluff.com/'>SQLFluff documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                sunc
            </td>
            <td>
                -
            </td>
            <td>
                SUN C++ Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                salt-lint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/warpnet/salt-lint">
                    Salt Lint
                </a>
            </td>
            <td>
                **/salt-lint-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>salt-lint --json</code> to generate JSON output.<br/>Add <code>--severity</code> to include severity levels in the report.<br/>See <a href='https://github.com/warpnet/salt-lint'>salt-lint on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                scala
            </td>
            <td>
                -
            </td>
            <td>
                Scala Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                semgrep
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/returntocorp/semgrep/develop/semgrep.svg" alt="Semgrep" height="64" width="64">
            </td>
            <td>
                <a href="https://semgrep.dev/">
                    Semgrep
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use <code>--json</code>
            </td>
        </tr>
        <tr>
            <td>
                shellcheck
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/koalaman/shellcheck">
                    ShellCheck
                </a>
            </td>
            <td>
                **/shellcheck.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>shellcheck -f json script.sh</code> to generate the JSON report.<br/>See <a href='https://github.com/koalaman/shellcheck'>ShellCheck Documentation</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                simian
            </td>
            <td>
                -
            </td>
            <td>
                Simian
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                simulink-check-parser
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://www.mathworks.com/products/simulink-check.html">
                    Simulink Check Tool
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Reads and Parses HTML reports of Simulink Check Tool by MathWorks. Report can be generated with command: <code>ModelAdvisor.summaryReport(ModelAdvisor.run(<SYSTEMS>, <CONFIG>, <FILENAME>, <ARGS>))</code>
            </td>
        </tr>
        <tr>
            <td>
                snyk
            </td>
            <td>
                <img src="https://logo.svgcdn.com/logos/snyk.png" alt="Snyk" height="64" width="64">
            </td>
            <td>
                <a href="https://snyk.io/">
                    Snyk
                </a>
            </td>
            <td>
                **/snyk-report.json
            </td>
        </tr>
        <tr>
            <td>
                sonar
            </td>
            <td>
                -
            </td>
            <td>
                SonarQube Issues
            </td>
            <td>
                **/sonar-report.json
            </td>
        </tr>
        <tr>
            <td>
                spectral
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/stoplightio/spectral">
                    Spectral
                </a>
            </td>
            <td>
                **/spectral-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>spectral lint api.yaml --format json</code> to generate JSON output.<br/>See <a href='https://github.com/stoplightio/spectral'>Spectral on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                sphinx
            </td>
            <td>
                -
            </td>
            <td>
                Sphinx Build
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                spotbugs
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/spotbugs/spotbugs.github.io/master/images/logos/spotbugs_icon_only_zoom_256px.png" alt="SpotBugs" height="64" width="64">
            </td>
            <td>
                <a href="https://spotbugs.github.io">
                    SpotBugs
                </a>
            </td>
            <td>
                **/spotbugsXml.xml
            </td>
        </tr>
        <tr>
            <td>
                staticcheck
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/dominikh/go-tools">
                    Staticcheck
                </a>
            </td>
            <td>
                **/staticcheck-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>staticcheck -f json./... > staticcheck-report.json</code> to generate JSON output.<br/>See <a href='https://github.com/dominikh/go-tools'>Staticcheck on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                stylecop
            </td>
            <td>
                -
            </td>
            <td>
                StyleCop
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                stylelint
            </td>
            <td>
                <img src="https://cdn.worldvectorlogo.com/logos/stylelint.svg" alt="Stylelint" height="64" width="64">
            </td>
            <td>
                <a href="https://stylelint.io/">
                    Stylelint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: <p>Use <code>--formatter json</code></p><p>For checkstyle format install <a href='https://www.npmjs.com/package/stylelint-checkstyle-reporter'>stylelint-checkstyle-reporter</a>.<br/>Use <code>--custom-formatter node_modules/stylelint-checkstyle-reporter/index.js -o stylelint-warnings.xml</code><br/>The checkstyle formatter is deprecated. Use the json formatter instead.</p>
            </td>
        </tr>
        <tr>
            <td>
                swagger-lint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/antonk52/swaggerlint">
                    Swagger Lint
                </a>
            </td>
            <td>
                **/swagger-lint-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>swaggerlint /path/to/swagger.json 2>&amp;1 | tee swagger-lint-report.json</code> or programmatically via Node.js and <code>JSON.stringify</code> to generate JSON output.<br/>See <a href='https://github.com/antonk52/swaggerlint'>swaggerlint on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                swiftlint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/realm/SwiftLint">
                    SwiftLint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use configuration reporter: \”checkstyle\”.
            </td>
        </tr>
        <tr>
            <td>
                tasking-vx
            </td>
            <td>
                -
            </td>
            <td>
                TASKING VX Compiler
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                tnsdl
            </td>
            <td>
                -
            </td>
            <td>
                TNSDL Translator
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                tslint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://palantir.github.io/tslint/">
                    TSLint  
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use option --format checkstyle.
            </td>
        </tr>
        <tr>
            <td>
                talisman
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/jaydeepc/talisman-html-report/master/img/talisman.png" alt="Talisman" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/thoughtworks/talisman">
                    Talisman
                </a>
            </td>
            <td>
                **/talisman-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>talisman --scanWithHtml</code> to generate a report that includes a JSON file.<br/>See <a href='https://github.com/thoughtworks/talisman'>Talisman on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                tflint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/terraform-linters/tflint">
                    Terraform Lint
                </a>
            </td>
            <td>
                **/tflint-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>tflint --format json</code> to generate JSON output.<br/>See <a href='https://github.com/terraform-linters/tflint'>tflint on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                code-composer
            </td>
            <td>
                -
            </td>
            <td>
                Texas Instruments Code Composer Studio
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                truffleHog
            </td>
            <td>
                <img src="https://storage.googleapis.com/trufflehog-static-sources/pixel_pig.png" alt="TruffleHog" height="64" width="64">
            </td>
            <td>
                <a href="https://github.com/trufflesecurity/trufflehog">
                    TruffleHog
                </a>
            </td>
            <td>
                **/truffleHog.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>truffleHog filesystem /path --json --only-verified</code> to generate JSON output.<br/>See <a href='https://github.com/trufflesecurity/trufflehog'>TruffleHog on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                vale
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://vale.sh/">
                    Vale
                </a>
            </td>
            <td>
                **/vale-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Reads vale report files. Use the flag --output=JSON
            </td>
        </tr>
        <tr>
            <td>
                valgrind
            </td>
            <td>
                <img src="https://valgrind.org/images/valgrind-link3.png" alt="Valgrind" height="64" width="64">
            </td>
            <td>
                <a href="https://valgrind.org">
                    Valgrind
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use options <code>--xml=yes --xml-file=valgrind_report.xml --child-silent-after-fork=yes</code>, see the <a href="https://valgrind.org/docs/manual/manual-core.html">Valgrind User Manual</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                veracode-pipeline-scanner
            </td>
            <td>
                <img src="https://raw.githubusercontent.com/jenkinsci/veracode-scan-plugin/master/src/main/webapp/icons/veracode-48x48.png" alt="Veracode Pipeline Scanner" height="64" width="64">
            </td>
            <td>
                <a href="https://docs.veracode.com/r/c_about_pipeline_scan">
                    Veracode Pipeline Scanner
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>java -jar pipeline-scan.jar --json_output=true --json_output_file=results.json</code>, see <a href="https://docs.veracode.com/r/c_about_pipeline_scan">Veracode Pipeline Scanner</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                diabc
            </td>
            <td>
                -
            </td>
            <td>
                Wind River Diab Compiler (C/C++)
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                xmllint
            </td>
            <td>
                -
            </td>
            <td>
                XML-Lint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                yui
            </td>
            <td>
                -
            </td>
            <td>
                YUI Compressor
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                yamllint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://yamllint.readthedocs.io/">
                    YamlLint
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use option -f parsable.
            </td>
        </tr>
        <tr>
            <td>
                yoctocli
            </td>
            <td>
                <img src="https://upload.wikimedia.org/wikipedia/commons/0/00/Yocto_Project_logo.svg" alt="Yocto Scanner" height="64" width="64">
            </td>
            <td>
                <a href="https://docs.yoctoproject.org/dev/dev-manual/vulnerabilities.html">
                    Yocto Scanner
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>bitbake &lt;your product image&gt;</code>, add INHERIT += &quot;cve-check&quot; in your local.conf <a href="https://docs.yoctoproject.org/dev/dev-manual/vulnerabilities.html">Yocto Scanner</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                zptlint
            </td>
            <td>
                -
            </td>
            <td>
                ZPT-Lint
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                detect-secrets
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/Yelp/detect-secrets">
                    detect-secrets
                </a>
            </td>
            <td>
                **/.secrets.baseline
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>detect-secrets scan &gt;.secrets.baseline</code> to generate the baseline JSON report.<br/>See <a href='https://github.com/Yelp/detect-secrets'>detect-secrets on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                golangci-lint
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/golangci/golangci-lint">
                    golangci-lint
                </a>
            </td>
            <td>
                **/golangci-lint-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>golangci-lint run --output.json.path=golangci-lint-report.json</code> to generate JSON output.<br/>See <a href='https://github.com/golangci/golangci-lint'>golangci-lint on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                gosec
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/securego/gosec">
                    gosec
                </a>
            </td>
            <td>
                **/gosec-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>gosec -fmt=json -out=gosec-report.json./...</code> to generate JSON output.<br/>See <a href='https://github.com/securego/gosec'>gosec on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                npm-audit
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://docs.npmjs.com/cli/commands/npm-audit">
                    npm Audit
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>npm audit --json &gt; npm-audit.json</code>, see <a href="https://docs.npmjs.com/cli/commands/npm-audit">npm audit</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                oelint-adv
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/priv-kweihmann/oelint-adv">
                    oelint-adv
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr>
            <td>
                pnpm-audit
            </td>
            <td>
                <img src="https://pnpm.io/img/pnpm-no-name-with-frame.svg" alt="pnpm Audit" height="64" width="64">
            </td>
            <td>
                <a href="https://pnpm.io/cli/audit">
                    pnpm Audit
                </a>
            </td>
            <td>
                -
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>pnpm audit --json &gt; pnpm-audit.json</code>, see <a href="https://pnpm.io/cli/audit">pnpm audit</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                rust-analyzer
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://github.com/rust-lang/rust-analyzer">
                    rust-analyzer
                </a>
            </td>
            <td>
                **/rust-analyzer.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>rust-analyzer diagnostics &lt;path&gt;</code> to generate JSON output.<br/>See <a href='https://github.com/rust-lang/rust-analyzer'>rust-analyzer on GitHub</a> for usage details.
            </td>
        </tr>
        <tr>
            <td>
                tfsec
            </td>
            <td>
                -
            </td>
            <td>
                <a href="https://aquasecurity.github.io/tfsec/">
                    tfsec
                </a>
            </td>
            <td>
                **/tfsec-report.json
            </td>
        </tr>
        <tr alt="help">
            <td colspan="4">
                :bulb: Use commandline <code>tfsec. -f json -o tfsec-report.json</code> to generate JSON output.<br/>See <a href='https://aquasecurity.github.io/tfsec/latest/'>tfsec documentation</a> for usage details.
            </td>
        </tr>
    </tbody>
</table>

