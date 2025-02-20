package com.psm.boot.base.utils;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.*;
import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;

public class MakeExcel {
    static final String SPRING_PROFILE_PRD = "prod";
    static final String SPRING_PROFILE_DEV = "dev";
    static final String SPRING_PROFILE_TEST = "local";
	
    public File getExcelFile(String excelFileName, List<LinkedHashMap<String, Object>> excelData, String[] cols, String _excelTempPath, String springProfiles, String orifilepath) throws Exception {
        File resultFile = null;
        FileInputStream file = null;
        XSSFWorkbook workbook = null;
        FileOutputStream output = null;
        try {
            File filePath = null;
            if (SPRING_PROFILE_DEV.equalsIgnoreCase(springProfiles)) {
                filePath = new File(orifilepath + "/" + excelFileName);
            } else if (SPRING_PROFILE_PRD.equalsIgnoreCase(springProfiles)) {
                filePath = new File(orifilepath + "/" + excelFileName);
            } else {
                filePath = new ClassPathResource("excel/" + excelFileName).getFile();
            }
            
            file = new FileInputStream(filePath);

            workbook = new XSSFWorkbook(file);
            // 탐색에 사용할 Sheet, Row, Cell 객체
            XSSFSheet curSheet;
            XSSFRow curRow;

            // 현재 Sheet 반환
            curSheet = workbook.getSheetAt(0);
            int rowIndex = 0;
            CellStyle style = workbook.createCellStyle();
            // 폰트 설정
            XSSFFont font = workbook.createFont();
            font.setFontName("굴림체");
            font.setFontHeight((short) (9 * 20)); // 사이즈
            style.setFont(font);
            style.setBorderRight(BorderStyle.THIN);
            style.setBorderLeft(BorderStyle.THIN);
            style.setBorderTop(BorderStyle.THIN);
            style.setBorderBottom(BorderStyle.THIN);
            style.setVerticalAlignment(VerticalAlignment.CENTER);
            for (LinkedHashMap<String, Object> data : excelData) {
                curRow = curSheet.createRow(++rowIndex);// 행 생성
                int colIndex = 0;
                for (String col : cols) {
                    XSSFCell cell = curRow.createCell(colIndex);// 해당 행의 1열
                    if (String.valueOf(data.get(col)) != "null") {
                        cell.setCellValue(String.valueOf(data.get(col)));// 값넣기
                    } else {
                        cell.setCellValue("");// 값넣기
                    }
                    cell.setCellStyle(style);
                    colIndex++;
                }

            }
            File folder = new File(_excelTempPath);
            folder.setExecutable(false, true);
            folder.setReadable(true);
            folder.setWritable(false, true);
            if (!folder.exists()) {
                try {
                    folder.mkdir(); // 폴더 생성합니다.
                } catch (Exception e) {
                    e.getStackTrace();
                }
            }
            String uuid = UUID.randomUUID().toString();
            output = new FileOutputStream(_excelTempPath + File.separator + uuid + ".xlsx");
            workbook.write(output);// 파일 생성

            resultFile = new File(_excelTempPath + File.separator + uuid + ".xlsx");
        } catch (Exception e) {
            throw e;
        } finally {
            try {
                // 사용한 자원은 finally에서 해제
                if (output != null) {
                    output.close();
                }
                if (workbook != null) {
                    workbook.close();
                }
                if (file != null) {
                    file.close();
                }
            } catch (IOException e) {
                throw e;
            }
        }
        return resultFile;
    }
}
