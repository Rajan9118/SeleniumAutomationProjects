package com.practice;

import org.testng.annotations.Test;

public class LearningDependsOn {

	@Test
	public void parents () {
		System.out.println("--Parents are Perenting");
	}
	
	@Test(dependsOnMethods = "parents")
	public void children() {
		System.out.println("--Children are annoying");
	}
	@Test(dependsOnMethods = {"parents","children"})
	public void GrandParents() {
		System.out.println("--Granparents are playing with children--");
	}
	
}
