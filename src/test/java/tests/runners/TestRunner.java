package tests.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

  @CucumberOptions(
          features = "src/test/resources/features",
          glue = {"tests.stepdefinitions", "tests.hooks"},
          plugin = {
                  "pretty",
                  "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
          },
          monochrome = true

    )

  public class TestRunner extends AbstractTestNGCucumberTests {

}
