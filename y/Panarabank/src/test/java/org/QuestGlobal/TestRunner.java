package org.QuestGlobal;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\vinit\\eclipse-workspace\\y\\Panarabank\\src\\test\\resources\\login.feature"
,glue="org.QuestGlobal")
public class TestRunner {
	
	//In this class we need to use @RunWith(Cucumber.class) -Hybrid framework
	//@CucumberOptions(features = "location of the feature file"
	//snippets are noting but feature file and its relevant message
	// /@CucumberOptions(glue="packagename of the step definition class"
	// steps in the feature file = methods in the step def class
}
