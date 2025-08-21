package com.ssp.steps;

import io.cucumber.java.en.When;

public class WikiStep {

    @When("something is executed")
    public void somethingIsExecuted() {
        System.out.println("test");
    }
}
