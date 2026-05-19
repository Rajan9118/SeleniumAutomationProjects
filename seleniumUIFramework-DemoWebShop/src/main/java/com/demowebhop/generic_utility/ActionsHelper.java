package com.demowebhop.generic_utility;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsHelper {

	public Actions act;
	
	public  ActionsHelper(WebDriver driver) {
		this.act=new Actions(driver);
	}
	//leftClick
	public void leftMouseClick(WebElement element) {
		act.click(element).perform();
	}

	//double click
	public void doubleClick(WebElement element) {
		act.doubleClick(element).perform();
	}
	
	//rightMouseClick
	public void rightMouseClick(WebElement element) {
	act.contextClick(element).perform();
	}
	//Scrolling 
	public void scrollToCoordinate(int x, int y) {
		act.scrollByAmount(x, y).perform();
	}
	public void scrollToLocateElement(WebElement element) {
		act.scrollToElement(element).perform();
	}
	//MouseOver 
	public void mouseOverElement(WebElement element) {
		act.moveToElement(element).perform();
	}
	public void mouseOverOnCoordinate(int x, int y) {
		act.moveByOffset(x, y).perform();
	}
	public void mouseOverOnElementAndCoordinate(WebElement element, int x, int y) {
		act.moveToElement(element, x, y).perform();
	}
	public void pressNavigateArrowDown(int numOfTimeToPress) {
		for(int i=0; i <numOfTimeToPress ; i++) {
		act.keyDown(Keys.ARROW_DOWN).keyUp(Keys.ARROW_DOWN).perform();
		}
	}
	public void pressEnterKey() {
		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
	}
	//Drag and Drop
	public void dragElementAndDropOnElement(WebElement source,WebElement target) {
		act.dragAndDrop(source, target).perform();
	}
	public void dragElementAndDropOnCoordinate(WebElement source,int x,int y) {
		act.dragAndDropBy(source, x, y).perform();
	}
	}


