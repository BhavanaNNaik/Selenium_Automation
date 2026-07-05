package com.teamcenter.automation.TeamcenterAutomation.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;



public class LoginPage {



WebDriver driver;



public LoginPage(WebDriver driver){

this.driver=driver;

}



By username =
By.xpath("//*[@id=\"main-view\"]/div/div/div/div[2]/div[1]/div[2]/div[1]/label/input");



By password =
By.xpath("//*[@id=\"main-view\"]/div/div/div/div[2]/div[1]/div[2]/div[2]/label/input");



By loginButton =
By.xpath("//*[@id=\"main-view\"]/div/div/div/div[2]/div[1]/div[2]/div[3]/div/div[2]/button");





public void enterUsername(String value){


driver.findElement(username)
      .sendKeys(value);


}




public void enterPassword(String value){


driver.findElement(password)
      .sendKeys(value);


}




public void clickLogin(){


driver.findElement(loginButton)
      .click();


}



}