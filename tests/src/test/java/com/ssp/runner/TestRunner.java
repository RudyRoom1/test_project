package com.ssp.runner;

import com.ssp.config.ContextConfiguration;
import com.ssp.config.CustomObjectFactory;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.spring.CucumberContextConfiguration;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
    features = "classpath:features",
    plugin = {
      "pretty",
      "summary",
      "html:target/site/cucumber-reports",
      "json:target/cucumber.json"
    },
    stepNotifications = true,
    tags = "not @ignore and @debug",
    glue = "com.ssp",
    objectFactory = CustomObjectFactory.class)
@CucumberContextConfiguration
@SpringBootTest(classes = ContextConfiguration.class)
public class TestRunner {}
