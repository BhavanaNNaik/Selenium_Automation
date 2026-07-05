package com.teamcenter.automation.TeamcenterAutomation.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class CreateItemPage {



WebDriver driver;



public CreateItemPage(WebDriver driver){

this.driver=driver;

}



By createItemButton =
By.xpath("CREATE_ITEM_BUTTON_XPATH");



By engineering =
By.xpath("//span[text()='Engineering']");



By name =
By.xpath("NAME_FIELD_XPATH");



By description =
By.xpath("DESCRIPTION_FIELD_XPATH");



By unit =
By.xpath("UNIT_MEASURE_XPATH");



By usage =
By.xpath("USAGE_TYPE_XPATH");



By create =
By.xpath("CREATE_BUTTON_XPATH");





public void clickCreateItem(){


driver.findElement(createItemButton)
      .click();


}




public void selectEngineering(){


driver.findElement(engineering)
      .click();


}




public void enterDetails(){



driver.findElement(name)
      .sendKeys("Automation Item");



driver.findElement(description)
      .sendKeys("Created using Selenium");



driver.findElement(unit)
      .sendKeys("EA");



driver.findElement(usage)
      .sendKeys("Production");


}




public void clickCreate(){


driver.findElement(create)
      .click();


}


}