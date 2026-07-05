package com.teamcenter.automation.TeamcenterAutomation;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;



public class AppTest {


    public static WebDriver driver;



    public void setup(){


        if(driver == null){


            WebDriverManager.chromedriver().setup();


            driver = new ChromeDriver();


            driver.manage()
                  .window()
                  .maximize();

        }

    }



    public void closeBrowser(){


        if(driver != null){

            driver.quit();

            driver=null;

        }

    }


}