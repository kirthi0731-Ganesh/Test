package org.demo;

import java.util.Iterator;
import java.util.List;

import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.RunWith;
import org.junit.runner.notification.Failure;
import org.junit.runners.Suite;
import org.junit.runners.Suite.SuiteClasses;

//@RunWith(Suite.class)
//@SuiteClasses({A.class,B.class,JunitTask.class})
public class RunnerClass {

	@Test
	public void tc2() {
		Result r = JUnitCore.runClasses(A.class,B.class,JunitTask.class);
		System.out.println("Run count:"+r.getRunCount());
        System.out.println("Ignore count:"+r.getIgnoreCount());
	    System.out.println("Failure count:"+r.getFailureCount());
	    System.out.println("Run time:"+r.getRunTime()); 
	    List<Failure> t = r.getFailures();
	    for (Failure failure : t) {
		System.out.println("fail");	
		}
	     
	    
	    
	    
	}	    
}
