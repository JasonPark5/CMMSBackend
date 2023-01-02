package com.psm.boot.base.devtool.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import com.psm.boot.base.devtool.mapper.GeneratorMapper;
import com.psm.boot.base.devtool.model.GeneratorModel;
import com.psm.boot.base.devtool.model.GeneratorTableInfoModel;
import com.psm.boot.base.devtool.model.GeneratorTableListModel;
import com.psm.boot.base.model.ParamModel;

@Service
@Transactional
public class GeneratorService {
	@Autowired
	private GeneratorMapper generatorMapper;
	
    @Value("${spring.default.datasource.dbname}")  //데이터베이스명
    private String DATABASE_NAME;

	public List<GeneratorTableListModel> selectDbTables() {
		return generatorMapper.selectDbTables(DATABASE_NAME);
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
					sb.append("update&nbsp;" + tablename.toLowerCase() + "<br>&nbsp;&nbsp;&nbsp;set&nbsp;");
					break;
				case "jsongridhead":
					sb.append("grid: {<br>&nbsp;&nbsp;columns: [<br>");
					break;
				case "jsondatacomment":
				case "jsondata":
					sb.append("data: {<br>");
					break;
			}
			String wherestr = "";
			StringBuffer sb2 = new StringBuffer();
			int updatecnt = 0;
			for(int i=0; i<tableinfo.size(); i++) {
				switch(genType) {
					case "class":
						sb.append("//&nbsp;" + tableinfo.get(i).getComments() + "<br>");
						sb.append(tableinfo.get(i).getContactlinks() + "&nbsp;" + tableinfo.get(i).getDatastr() + "&nbsp;" + tableinfo.get(i).getColname() + ";<br><br>");
						break;
					case "select":
						sb.append("&nbsp;&nbsp;&nbsp;&nbsp;" + (i>0 ? ",&nbsp;" : "") + tableinfo.get(i).getOricolname() + "<br>");
						break;
					case "insert":
						sb.append((i>0 ? "&nbsp;&nbsp;&nbsp;&nbsp;,&nbsp;" : "(<br>&nbsp;&nbsp;&nbsp;&nbsp;") + tableinfo.get(i).getOricolname() + (i == (tableinfo.size()-1) ? "<br>)" : "") + "<br>");
						sb2.append((i>0 ? "&nbsp;&nbsp;&nbsp;&nbsp;,&nbsp;" : "&nbsp;values&nbsp;(<br>&nbsp;&nbsp;&nbsp;&nbsp;") + "#{" + tableinfo.get(i).getColname() +"}" + (i == (tableinfo.size()-1) ? "<br>)" : "<br>"));
						break;
					case "update":
						if (tableinfo.get(i).getPkey().equals("KEY")) {
							if (wherestr.equals("")) {
								wherestr = "&nbsp;where&nbsp;";
							} else {
								wherestr += "<br>&nbsp;&nbsp;&nbsp;and&nbsp;";
							}
							wherestr += tableinfo.get(i).getOricolname() + " = #{" + tableinfo.get(i).getColname() +"}" ;
						} else {
							sb.append((updatecnt>0 ? "&nbsp;&nbsp;&nbsp;&nbsp;,&nbsp;" : "") + tableinfo.get(i).getOricolname() + " = #{" + tableinfo.get(i).getColname() + "}<br>");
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
				}
			}
			switch(genType) {
				case "select":
					sb.append("&nbsp;&nbsp;from&nbsp;" + tablename.toLowerCase());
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
			}
		}
		return new GeneratorModel(sb.toString());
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
}