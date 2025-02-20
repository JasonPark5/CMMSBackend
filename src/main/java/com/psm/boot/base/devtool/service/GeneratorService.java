package com.psm.boot.base.devtool.service;

import com.psm.boot.base.config.JasperSettings;
import com.psm.boot.base.devtool.mapper.GeneratorMapper;
import com.psm.boot.base.devtool.model.GeneratorModel;
import com.psm.boot.base.devtool.model.GeneratorTableIndexModel;
import com.psm.boot.base.devtool.model.GeneratorTableInfoModel;
import com.psm.boot.base.devtool.model.GeneratorTableListModel;
import com.psm.boot.base.model.ParamModel;
import com.psm.boot.base.security.util.StringUtil;
import com.psm.boot.base.utils.Methods;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FilenameUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Pattern;

@Service
@Transactional
public class GeneratorService {
	@Autowired
	private GeneratorMapper generatorMapper;
	
    @Value("${spring.default.datasource.dbname}")  //데이터베이스명
    private String DATABASE_NAME;
	
	@Autowired
	private JasperSettings jasperSettings;

    public String outputFileName = "";

	public List<GeneratorTableListModel> selectDbTables() {
		return generatorMapper.selectDbTables(DATABASE_NAME);
	}

    public File getTableErdPrint(List<GeneratorTableListModel> data) throws Exception {
        List<JasperPrint> sheets = new ArrayList<JasperPrint>();
        String[] sheetNames = new String[data.size() + 1];
        if (CollectionUtils.isNotEmpty(data)) {
        	int sheetIdx = 0;
        	 
        	sheetNames[sheetIdx] = "테이블 목록";
        	sheets.add(this.erdTableIndex(data, sheetIdx));
        	sheetIdx++;
        	
        	for (GeneratorTableListModel item : data) {	    
	        	sheetNames[sheetIdx] = Pattern.compile(jasperSettings.getSheetNameExp()).matcher(item.getNum()).replaceAll(" ");
	        	sheets.add(this.erdTableInfo(item, sheetIdx));
	        	sheetIdx++;
        	}
        	sheetIdx++;

			JRXlsxExporter exporter = new JRXlsxExporter();
			exporter.setExporterInput(SimpleExporterInput.getInstance(sheets));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(new File(outputFileName)));
			SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
			configuration.setSheetNames(sheetNames); //sheets names is an array of the different names.
			configuration.setOnePagePerSheet(false); //remove that it break on new page
			configuration.setDetectCellType(true);
        	configuration.setAutoFitPageHeight(true);
        	configuration.setRemoveEmptySpaceBetweenRows(true);
			exporter.setConfiguration(configuration);
			exporter.exportReport();
			
        	return new File(outputFileName);
        } else {
        	return null;
        }
    }

    public File getTableErdPrintAll() throws Exception {
    	List<GeneratorTableListModel> data = generatorMapper.selectDbTables(DATABASE_NAME);
        List<JasperPrint> sheets = new ArrayList<JasperPrint>();
        String[] sheetNames = new String[data.size() + 1];
        if (CollectionUtils.isNotEmpty(data)) {
        	int sheetIdx = 0;
        	 
        	sheetNames[sheetIdx] = "테이블 목록";
        	sheets.add(this.erdTableIndex(data, sheetIdx));
        	sheetIdx++;
        	
        	for (GeneratorTableListModel item : data) {	    
	        	sheetNames[sheetIdx] = Pattern.compile(jasperSettings.getSheetNameExp()).matcher(item.getTableId()).replaceAll(" ");
	        	sheets.add(this.erdTableInfo(item, sheetIdx));
	        	sheetIdx++;
        	}
        	sheetIdx++;

			JRXlsxExporter exporter = new JRXlsxExporter();
			exporter.setExporterInput(SimpleExporterInput.getInstance(sheets));
			exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(new File(outputFileName)));
			SimpleXlsxReportConfiguration configuration = new SimpleXlsxReportConfiguration();
			configuration.setSheetNames(sheetNames); //sheets names is an array of the different names.
			configuration.setOnePagePerSheet(false); //remove that it break on new page
			configuration.setDetectCellType(true);
        	configuration.setAutoFitPageHeight(true);
        	configuration.setRemoveEmptySpaceBetweenRows(true);
			exporter.setConfiguration(configuration);
			exporter.exportReport();
			
        	return new File(outputFileName);
        } else {
        	return null;
        }
    }
    
    public JasperPrint erdTableIndex(List<GeneratorTableListModel> item, int idx) throws Exception {
    	JRDataSource listSource = new JRBeanCollectionDataSource(item);
    	
    	List<GeneratorTableListModel> datasourceKras = new ArrayList<GeneratorTableListModel>();
    	datasourceKras.add(item.get(0));
    	JRDataSource datasource = new JRBeanCollectionDataSource(datasourceKras);
    	
    	// 파일경로 setting
    	String reportPath = jasperSettings.getErdIndex();
    	String subReportDir = jasperSettings.getErdSub();

    	String fileName = FilenameUtils.getBaseName(reportPath);
    	String fileExt = "." + FilenameUtils.getExtension(reportPath);
    	
    	File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
    	String reportFileName = file.getAbsolutePath();
    	outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";
    	
    	JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);
    	
    	// 파라미터값
    	Map<String, Object> parameters = new HashMap<String, Object>();
    	parameters.put("subreport_dir", subReportDir);
    	parameters.put("tablelist", listSource);
    	
    	// Fill the report
    	return JasperFillManager.fillReport(jasperReport, parameters, datasource);
    }
    
    public JasperPrint erdTableInfo(GeneratorTableListModel item, int idx) throws Exception {
		List<GeneratorTableInfoModel> list = generatorMapper.selectDbTableInfo(DATABASE_NAME, item.getTableId());
    	JRDataSource listSource = new JRBeanCollectionDataSource(list);
    	
    	List<GeneratorTableListModel> datasourceKras = new ArrayList<GeneratorTableListModel>();
    	datasourceKras.add(item);
    	JRDataSource datasource = new JRBeanCollectionDataSource(datasourceKras);
    	
    	// 파일경로 setting
    	String reportPath = jasperSettings.getErd();
    	String subReportDir = jasperSettings.getErdSub();

    	String fileName = FilenameUtils.getBaseName(reportPath);
    	String fileExt = "." + FilenameUtils.getExtension(reportPath);
    	
    	File file = Methods.getFileFixedBase64(reportPath, fileName, fileExt);
    	String reportFileName = file.getAbsolutePath();
    	outputFileName = Methods.getStoreFilePath() + File.separator + fileName + "_" + new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()) + ".xlsx";
    	
    	JasperReport jasperReport = JasperCompileManager.compileReport(reportFileName);
    	
    	// 파라미터값
    	Map<String, Object> parameters = new HashMap<String, Object>();
    	parameters.put("subreport_dir", subReportDir);
    	parameters.put("sheetIndex", String.valueOf(idx + 1));
    	parameters.put("tableNameOri", item.getTableNameOri());
    	parameters.put("tableId", item.getTableId());
    	parameters.put("erdlist", listSource);
    	
    	// Fill the report
    	return JasperFillManager.fillReport(jasperReport, parameters, datasource);
    }

	/**
	 * 테이블 정보 Generator
	 * @param defaultParam
	 * @param tablename
	 * @param genType (class:Class모델생성, select: Select쿼리, insert: Insert쿼리, update: Update쿼리)
	 * @return
	 */
	public GeneratorModel selectDbTable(ParamModel defaultParam, String tablename, String genType) {
		List<GeneratorTableInfoModel> tableinfo = generatorMapper.selectDbTable(DATABASE_NAME, tablename);
		StringBuffer sb = new StringBuffer();
		if(tableinfo.size() > 0) {
			for(int i=0; i<tableinfo.size(); i++) {
				tableinfo.get(i).setOridatastr(tableinfo.get(i).getDatastr());
				tableinfo.get(i).setOricolname(tableinfo.get(i).getColname());
				tableinfo.get(i).setColname(setCamelCase(tableinfo.get(i).getColname()));
				tableinfo.get(i).setDatastr(setClassDataType(tableinfo.get(i).getDatastr().toLowerCase()));
				tableinfo.get(i).setDatastr2(setClassDataType2(tableinfo.get(i).getDatastr().toLowerCase()));
				tableinfo.get(i).setContactlinks("private");
			}
			switch(genType) {
				case "select":
					sb.append("select<br>");
					break;
				case "insert":
					sb.append("insert&nbsp;into&nbsp;" + tablename.toLowerCase() + "<br>");
					break;
				case "update":
					sb.append("update&nbsp;" + tablename.toLowerCase() + "<br>set&nbsp;");
					break;
				case "jsongridhead":
					sb.append("grid: {<br>&nbsp;&nbsp;columns: [<br>");
					break;
				case "jsondatacomment":
				case "jsondata":
					sb.append("data: {<br>");
					break;
				case "typescriptcomment":
					sb.append("");
					break;
			}
			String wherestr = "";
			StringBuffer sb2 = new StringBuffer();

			String columnField = "";
			String columnLabel = "";
			String columnAlign = "";
			int updatecnt = 0;
			for(int i=0; i<tableinfo.size(); i++) {
				switch(genType) {
					case "class":
						sb.append("//&nbsp;" + tableinfo.get(i).getComments() + "<br>");
						sb.append(tableinfo.get(i).getContactlinks() + "&nbsp;" + tableinfo.get(i).getDatastr() + "&nbsp;" + tableinfo.get(i).getColname() + ";<br><br>");
						break;
					case "select":
						sb.append("&nbsp;&nbsp;" + (i>0 ? ",&nbsp;" : "") + tableinfo.get(i).getOricolname() + "<br>");
						break;
					case "insert":
						sb.append((i>0 ? "&nbsp;&nbsp;,&nbsp;" : "(<br>&nbsp;&nbsp;") + tableinfo.get(i).getOricolname() + (i == (tableinfo.size()-1) ? "<br>)" : "") + "<br>");
						sb2.append((i>0 ? "&nbsp;&nbsp;,&nbsp;" : "values&nbsp;(<br>&nbsp;&nbsp;") + "#{" + tableinfo.get(i).getColname() +"}" + (i == (tableinfo.size()-1) ? "<br>)" : "<br>"));
						break;
					case "update":
						if (tableinfo.get(i).getPkey().equals("KEY")) {
							if (wherestr.equals("")) {
								wherestr = "where&nbsp;";
							} else {
								wherestr += "<br>&nbsp;&nbsp;and&nbsp;";
							}
							wherestr += tableinfo.get(i).getOricolname() + " = #{" + tableinfo.get(i).getColname() +"}" ;
						} else {
							sb.append((updatecnt>0 ? "&nbsp;&nbsp;,&nbsp;" : "") + tableinfo.get(i).getOricolname() + " = #{" + tableinfo.get(i).getColname() + "}<br>");
							updatecnt++;
						}
						break;
					case "jsongridhead":
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;{<br>");
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;name: '"+tableinfo.get(i).getColname()+"',<br>");
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;field: '"+tableinfo.get(i).getColname()+"',<br>");
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;label: '"+tableinfo.get(i).getComments()+"',<br>");
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;align: 'center',<br>");
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;sortable: true,<br>");
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;},<br>");
						break;
					case "jsondata":
						sb.append("&nbsp;&nbsp;"+tableinfo.get(i).getColname()+": '',<br>");
						break;
					case "jsondatacomment":
						sb.append("&nbsp;&nbsp;"+tableinfo.get(i).getColname()+": '',&nbsp;&nbsp;// "+tableinfo.get(i).getComments()+"<br>");
						break;
					case "vueThreeGridHeader":
						columnField += "'" + tableinfo.get(i).getColname() + "', ";
						columnLabel += "'" + tableinfo.get(i).getComments() + "', ";
						columnAlign += "'center', ";
						break;
					case "typescriptcomment":
						sb.append(tableinfo.get(i).getColname()+": " + tableinfo.get(i).getDatastr2() + "&nbsp;// "+tableinfo.get(i).getComments()+"<br>");
						break;
				}
			}
			switch(genType) {
				case "select":
					sb.append("from&nbsp;" + tablename.toLowerCase());
					break;
				case "insert":
					sb.append(sb2);
					break;
				case "update":
					sb.append(wherestr);
					break;
				case "jsongridhead":
					sb.append("&nbsp;&nbsp;],<br>&nbsp;&nbsp;data: [],<br>},");
					break;
				case "jsondatacomment":
				case "jsondata":
					sb.append("},");
					break;
				case "vueThreeGridHeader":
					sb.append("&nbsp;&nbsp;&nbsp;&nbsp;[<br>");
					sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["+columnField+"],<br>");
					sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["+columnLabel+"],<br>");
					sb.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;["+columnAlign+"],<br>");
					sb.append("&nbsp;&nbsp;&nbsp;&nbsp;]");
					break;
				case "typescriptcomment":
					sb.append("");
					break;
			}
		}
		return new GeneratorModel(sb.toString());
	}
	
	private String setClassDataType2(String datatype) {
		String returnType = "";
		
		switch(datatype.toLowerCase()) {
			case "varchar":
			case "varchar2":
			case "nvarchar":
			case "nvarchar2":
			case "char":
			case "nchar":
			case "text":
			case "lob":
			case "clob":
				returnType = "stringNull";
				break;
			case "smallint":
			case "int":
			case "integer":
				returnType = "numberNull";
				break;
			case "number":
			case "decimal":
			case "money":
			case "float":
			case "long":
			case "numeric":
			case "bigint":
				returnType = "numberNull";
				break;
			case "datetime":
			case "timestamp":
			case "date":
			case "smalldatetime":
				returnType = "stringNull";
				break;
			default:
				returnType = "stringNull";
				break;
		}
		return returnType;
	}
	
	private String setClassDataType(String datatype) {
		String returnType = "";
		
		switch(datatype.toLowerCase()) {
			case "varchar":
			case "varchar2":
			case "nvarchar":
			case "nvarchar2":
			case "char":
			case "nchar":
			case "text":
			case "lob":
			case "clob":
				returnType = "String";
				break;
			case "smallint":
			case "int":
			case "integer":
				returnType = "int";
				break;
			case "number":
			case "decimal":
			case "money":
			case "float":
			case "long":
			case "numeric":
			case "bigint":
				returnType = "Long";
				break;
			case "datetime":
			case "timestamp":
			case "date":
			case "smalldatetime":
				returnType = "Date";
				break;
			default:
				returnType = datatype;
				break;
		}
		return returnType;
	}
	
	private String setCamelCase(String target) {
		StringBuffer buffer = new StringBuffer();
		for (String token : target.toLowerCase().split("_")){
			buffer.append(StringUtils.capitalize(token));
		}
		return StringUtils.uncapitalize(buffer.toString());
	}

	/**
	 * MSSQL DDL 변환
	 * @return
	 */
	public GeneratorModel convertDbMssql() {
		StringBuffer sb = new StringBuffer();
		List<GeneratorTableListModel> _tables = generatorMapper.selectDbTables(DATABASE_NAME);
		
		for(GeneratorTableListModel table : _tables) {
			List<GeneratorTableInfoModel> tableinfo = generatorMapper.selectDbTable(DATABASE_NAME, table.getTableId());
			if(tableinfo.size() > 0) {
				sb.append("CREATE TABLE dbo." + table.getTableId() + "(\r\n");

				StringBuffer sbcol = new StringBuffer();
				ArrayList<String> pkstr = new ArrayList<>();
				for(int i=0; i<tableinfo.size(); i++) {
					if (StringUtil.isNotEmpty(sbcol.toString())) {
						sbcol.append("\r\n    , ");
					} else {
						sbcol.append("    ");
					}
					if (tableinfo.get(i).getPkey().equals("KEY")) {
						pkstr.add(tableinfo.get(i).getColname());
					}
					sbcol.append("" + tableinfo.get(i).getColname() + " " + tableinfo.get(i).getColumnType() + " " + (tableinfo.get(i).getIsNullable().equals("NO") ? "NOT NULL" : (tableinfo.get(i).getColumnDefault().equals("NULL") ? "DEFAULT NULL" : "")));
				}
				if (pkstr.size() > 0) {
					sbcol.append("\r\n    , PRIMARY KEY ("+ String.join(",", pkstr) +")\r\n");
				}
				sb.append(sbcol.toString());
				sb.append(")\r\n");
				for(int i=0; i<tableinfo.size(); i++) {
					if (!tableinfo.get(i).getComments().equals("")) {
						sb.append("EXEC SP_ADDEXTENDEDPROPERTY 'MS_DESCRIPTION', ");
						sb.append("'"+ tableinfo.get(i).getComments() +"', 'USER', dbo, 'TABLE', " + table.getTableId() + ", 'COLUMN', " + tableinfo.get(i).getColname() + "\r\n");
					}
				}
				if (!table.getTableNameOri().equals("")) {
					sb.append("EXEC SP_ADDEXTENDEDPROPERTY 'MS_DESCRIPTION', '"+ table.getTableNameOri() +"', 'USER', DBO, 'TABLE', " + table.getTableId() + "\r\n\r\n");
				}
			}
		}

		List<GeneratorTableIndexModel> _indexs = generatorMapper.selectDbTableIndex(DATABASE_NAME);
		for(GeneratorTableIndexModel _index : _indexs) {
			sb.append("CREATE NONCLUSTERED INDEX "+_index.getIndexName()+" ON dbo." + _index.getTableName());
			sb.append("("+_index.getColumnName()+") WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, DROP_EXISTING = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]\r\n");
		}
		
		return new GeneratorModel(sb.toString());
	}
}