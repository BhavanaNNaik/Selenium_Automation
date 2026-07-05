package com.teamcenter.automation.TeamcenterAutomation.utils;


import java.util.ArrayList;
import java.util.List;


public class TestScriptParser {



public List<String> extractSteps(String wordContent){


    List<String> steps =
    new ArrayList<>();



    String[] lines =
    wordContent.split("\n");



    for(String line : lines){


        if(line.contains("Click")
        || line.contains("Fill")
        || line.contains("Log")
        || line.contains("create")){


            steps.add(line);


        }


    }


    return steps;


}


}