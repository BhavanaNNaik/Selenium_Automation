package com.teamcenter.automation.TeamcenterAutomation.tests;



import org.testng.annotations.Test;


import com.teamcenter.automation.TeamcenterAutomation.AppTest;
import com.teamcenter.automation.TeamcenterAutomation.pages.ItemEditPage;



public class ItemEditTest extends AppTest {



//@Test(
//dependsOnMethods =
//"createItem"
//)


public void editItem() throws InterruptedException {



ItemEditPage edit =
new ItemEditPage(driver);



Thread.sleep(5000);



edit.clickStartEdit();



Thread.sleep(3000);



edit.selectLifecyclePhase();

edit.selectERPSystem();



edit.save();



System.out.println(
"Item properties updated"
);



}



}