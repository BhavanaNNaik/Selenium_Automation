package com.teamcenter.automation.TeamcenterAutomation.tests;



import org.testng.annotations.Test;


import com.teamcenter.automation.TeamcenterAutomation.AppTest;
import com.teamcenter.automation.TeamcenterAutomation.pages.LoginPage;
import com.teamcenter.automation.TeamcenterAutomation.utils.ConfigReader;



public class LoginTest extends AppTest {



@Test

public void loginTeamcenter() throws Exception {



setup();



ConfigReader.loadProperties();



driver.get(
ConfigReader.getProperty("teamcenter.url")
);



Thread.sleep(5000);



LoginPage login =
new LoginPage(driver);



login.enterUsername(
ConfigReader.getProperty("username")
);



login.enterPassword(
ConfigReader.getProperty("password")
);



login.clickLogin();



Thread.sleep(8000);



System.out.println(
"Login successful"
);



}


}