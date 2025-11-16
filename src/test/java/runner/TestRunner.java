package runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.*;


@Suite
@IncludeEngines("cucumber")
@ConfigurationParameter(
        key = FEATURES_PROPERTY_NAME,
        value = "classpath:features"
)
@ConfigurationParameter(
        key = GLUE_PROPERTY_NAME,
        value = "steps,hooks"
)
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber.html, json:target/cucumber.json")
@ConfigurationParameter(
        key = PARALLEL_EXECUTION_ENABLED_PROPERTY_NAME,
        value = "true"
)
@ConfigurationParameter(
        key = PARALLEL_CONFIG_STRATEGY_PROPERTY_NAME,
        value = "fixed"
)
@ConfigurationParameter(
        key = PARALLEL_CONFIG_FIXED_PARALLELISM_PROPERTY_NAME,
        value = "2"
)
public class TestRunner {
}
