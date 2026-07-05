package com.teamcenter.automation.TeamcenterAutomation.tests;


import org.testng.annotations.Test;

import com.teamcenter.automation.TeamcenterAutomation.utils.TestScriptParser;
import com.teamcenter.automation.TeamcenterAutomation.utils.WordReader;



public class TestParserTest {



//@Test

public void parseScript() throws Exception {



    WordReader reader =
    new WordReader();



    String content =
    reader.readWord();



    TestScriptParser parser =
    new TestScriptParser();



    for(String step :
        parser.extractSteps(content)){


        System.out.println(
        "STEP : " + step
        );


    }



}


}