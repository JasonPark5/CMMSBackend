package com.psm.boot.base.utils.excel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFileType {
	public static Workbook getWorkbook(String filePath) {

        FileInputStream fis = null;
        Workbook wb = null;
        try {
            fis = new FileInputStream(filePath);
            if(filePath.toUpperCase().endsWith(".XLS")) {
                try {
                    wb = new HSSFWorkbook(fis);
                } catch (IOException e) {
    	        	System.out.println("error");
                }
            }
            else if(filePath.toUpperCase().endsWith(".XLSX")) {
                try {
                    wb = new XSSFWorkbook(fis);
                } catch (IOException e) {
    	        	System.out.println("error");
                }
            }
        } catch (FileNotFoundException e) {
        	System.out.println("error");
        } finally {
        	try {
				fis.close();
			} catch (IOException e) {
	        	System.out.println("error");
			}
		}

        return wb;
    }
}
