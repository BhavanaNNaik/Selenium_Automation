package com.teamcenter.automation.TeamcenterAutomation.tests;



import org.testng.annotations.Test;


import com.teamcenter.automation.TeamcenterAutomation.AppTest;
import com.teamcenter.automation.TeamcenterAutomation.pages.CreateItemPage;



public class CreateItemTest extends AppTest {



//@Test(dependsOnMethods ="loginTeamcenter")
public void createItem() throws InterruptedException {



CreateItemPage item =
new CreateItemPage(driver);



Thread.sleep(5000);



item.clickCreateItem();



Thread.sleep(3000);



item.selectEngineering();



Thread.sleep(5000);



item.enterDetails();



item.clickCreate();



System.out.println(
"Item created successfully"
);



}



}