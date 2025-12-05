package org.tsng;

import org.testng.annotations.Test;

public class A {
	
	@Test(priority =-95 )  //2
	private void tc11() {
		System.out.println("tesase11");

	}
	@Test(priority =5 ) //7
	private void tc12() {
		System.out.println("testcase12");
}                                                  //tc18,tc11,tc13,tc14,tc20,tc15,tc12,tc17,tc19,tc16
	@Test(priority =-65 ) //3
	private void tc13() {
		System.out.println("testcase13");
	}
	@Test(priority =-54 )  //4
	private void tc14() {
	System.out.println("testcase14");
	
	}
	@Test(priority = 0) //6
	private void tc15() {
    System.out.println("testcase15");
	}	
	
	@Test(priority =56 )  //10
	private void tc16() {
    System.out.println("testcase16");
	}
	@Test(priority =21 )   //8
	private void tc17() {
    System.out.println("testcase17");
	}
	@Test(priority =-99 )  //1
	private void tc18() {
    System.out.println("testcase18");
	}	
	@Test(priority =23 )  //9
	private void tc19() {
    System.out.println("testcase19");
	}
	@Test(priority =-33 ) //5
	private void tc20() {
    System.out.println("testcase20");
	}	
}