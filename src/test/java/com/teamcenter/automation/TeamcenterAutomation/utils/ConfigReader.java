package com.teamcenter.automation.TeamcenterAutomation.utils;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;



public class ConfigReader {


static Properties prop;



public static void loadProperties() throws IOException {


    FileInputStream fis =
    new FileInputStream(
    "src/main/resources/config.properties"
    );


    prop = new Properties();


    prop.load(fis);


}



public static String getProperty(String key){


    return prop.getProperty(key);


}


}