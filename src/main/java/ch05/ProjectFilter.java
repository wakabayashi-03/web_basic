package ch05;

import java.io.IOException;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;

@WebFilter("/*")
public class ProjectFilter implements Filter {
  	//プロジェクトに適用する文字コード
  	private String encodeCode = "UTF-8";    

  	@Override  	
	public void doFilter(ServletRequest arg0, ServletResponse arg1, FilterChain arg2)
  			throws IOException, ServletException {
  		//レスポンスで表示するデータのエンコード
  		arg1.setContentType("text/html; charset=" + encodeCode);
  		
  		//フィルターを適用して画面表示
  		arg2.doFilter(arg0, arg1);
 
  	} 
 }