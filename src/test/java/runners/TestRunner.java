package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/main/resources/features",
        glue = {"steps", "utils"},   // 👈 THIS IS CRITICAL
        plugin = {"pretty"}
)
public class TestRunner {
}
