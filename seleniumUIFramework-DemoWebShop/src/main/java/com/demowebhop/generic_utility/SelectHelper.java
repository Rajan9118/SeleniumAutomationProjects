package com.demowebhop.generic_utility;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SelectHelper {

    public Select sel;
    public SelectHelper(WebElement dropDownElement) {
    	this.sel=new Select(dropDownElement);
    }

    //Selection Methods
    public void selectOptionFromDropDown(int indexNo) {
    	sel.selectByIndex(indexNo);
    }
    public void selectOptionFromDropDown(String valueArtibute) {
    	sel.selectByValue(valueArtibute);
    }
    public void selectOptionFromDropDownByText(String visibleText) {
    	sel.selectByVisibleText(visibleText);
    }
    public void selectOptionFromDropDownByPartialText(String visibleText) {
    	sel.selectByContainsVisibleText(visibleText);
    }
    //De-Select methods
    public void deselectOptionFromDropDown(int indexNo) {
    	sel.deselectByIndex(indexNo);
    }
    public void deselectOptionFromDropDown(String valueArrtibute) {
    	sel.deselectByValue(valueArrtibute);
    }
    public void deslectOptionFromDropDownText(String visibleText) {
    	sel.deselectByVisibleText(visibleText);
    }
    public void deselctOptionFromDropDownPartialText(String visibleText) {
    	sel.selectByContainsVisibleText(visibleText);
    }
    public void deselectAllOptions() {
    	sel.deselectAll();
    }
    //All options
    public void fetchAllOptionInDropDown() {
    	List<WebElement> options = sel.getOptions();
    	for(WebElement webElement : options) {
    		System.out.println(webElement);
    	}
    }
    //All selected option
    public void fetchAllSelectedTheOptionDropDwon() {
    	List<WebElement> option = sel.getAllSelectedOptions();
        for (WebElement webElement : option) {
        	System.out.println(webElement.getText());
        }
    }
    //Multiple
    public boolean checkForMultipleSelectDropDown() {
    	return sel.isMultiple();
    }   
}
