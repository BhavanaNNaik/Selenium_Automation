package com.teamcenter.automation.TeamcenterAutomation.utils;


import java.io.FileInputStream;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;



public class WordReader {



public String readWord() throws Exception {



    FileInputStream file =
    new FileInputStream(
    "src/test/resources/Scenario.docx"
    );



    XWPFDocument document =
    new XWPFDocument(file);



    StringBuilder text =
    new StringBuilder();



    for(XWPFTable table : document.getTables()) {



        for(XWPFTableRow row : table.getRows()) {



            row.getTableCells()
               .forEach(cell -> {


                   text.append(
                   cell.getText()
                   );


                   text.append(" | ");


               });


            text.append("\n");


        }

    }



    document.close();



    return text.toString();



}


}