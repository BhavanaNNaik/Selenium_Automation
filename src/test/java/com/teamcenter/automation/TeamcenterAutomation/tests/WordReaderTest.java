package com.teamcenter.automation.TeamcenterAutomation.tests;



import org.testng.annotations.Test;


import com.teamcenter.automation.TeamcenterAutomation.utils.WordReader;



public class WordReaderTest {



//@Test

public void readScenario() throws Exception {



    WordReader reader =
    new WordReader();



    String content =
    reader.readWord();



    System.out.println("========== WORD CONTENT ==========");

    System.out.println(content);

    System.out.println("========== END ==========");



}


}