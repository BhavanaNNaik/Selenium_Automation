package com.teamcenter.automation.TeamcenterAutomation.pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class ItemEditPage {


    WebDriver driver;


    public ItemEditPage(WebDriver driver){

        this.driver = driver;

    }



    By startEditButton =
    By.xpath("START_EDIT_BUTTON_XPATH");



    // Lifecycle Phase dropdown box
    By lifecyclePhaseDropdown =
    By.xpath("LIFECYCLE_PHASE_DROPDOWN_XPATH");



    // Lifecycle Phase value
    By developmentValue =
    By.xpath("//span[text()='Development']");



    // ERP dropdown box
    By erpSystemDropdown =
    By.xpath("ERP_SYSTEM_DROPDOWN_XPATH");



    // ERP value
    By z2s2Value =
    By.xpath("//span[text()='Z2/S2']");



    By saveButton =
    By.xpath("SAVE_BUTTON_XPATH");





    public void clickStartEdit(){

        driver.findElement(startEditButton)
              .click();

    }




    public void selectLifecyclePhase(){


        // open lifecycle dropdown

        driver.findElement(lifecyclePhaseDropdown)
              .click();



        // select Development

        driver.findElement(developmentValue)
              .click();


    }




    public void selectERPSystem(){


        // open ERP dropdown

        driver.findElement(erpSystemDropdown)
              .click();



        // select Z2/S2

        driver.findElement(z2s2Value)
              .click();


    }





    public void save(){

        driver.findElement(saveButton)
              .click();

    }



}