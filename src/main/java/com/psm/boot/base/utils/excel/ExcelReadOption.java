package com.psm.boot.base.utils.excel;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.openxml4j.opc.OPCPackage;

public class ExcelReadOption {
	//	엑셀파일의 경로
    private String filePath;
    // 엑셀파일 스트림
    private OPCPackage opcPackage;
    //  추출할 컬럼 명  
    private List<String> outputColumns;
    //  추출을 시작할 행 번호
    private int startRow;

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public OPCPackage getFileStream() {
        return opcPackage;
    }

    public void setFileStream(OPCPackage opcPackage) {
        this.opcPackage = opcPackage;
    }

    public List<String> getOutputColumns() {

        List<String> temp = new ArrayList<String>();
        temp.addAll(outputColumns);

        return temp;
    }

    public void setOutputColumns(List<String> outputColumns) {

    	// 이걸 A,B,C,D 이런 식으로 추가하던데
        List<String> temp = new ArrayList<String>();
        temp.addAll(outputColumns);

        this.outputColumns = temp;
    }

    public void setOutputColumns(String ... outputColumns) {

        if(this.outputColumns == null) {
            this.outputColumns = new ArrayList<String>();
        }

        for(String ouputColumn : outputColumns) {
            this.outputColumns.add(ouputColumn);
        }
    }

    public int getStartRow() {
        return startRow;
    }
    public void setStartRow(int startRow) {
        this.startRow = startRow;
    }
}
