package ch13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;


public class AccountDao1 {

	//接続用の情報をフィールドに定数として定義
	private static String RDB_DRIVE = "com.mysql.cj.jdbc.Driver";
	private static String URL = "jdbc:mysql://localhost/accountdb";
 	private static String USER = "root";
 	private static String PASS = "root123";
 
 	//データベース接続を行うメソッド
 	public static Connection getConnection(){
 		try{
 			Class.forName(RDB_DRIVE);
 			Connection con = DriverManager.getConnection(URL, USER, PASS);
 			return con;
 		}catch(Exception e){
 			throw new IllegalStateException(e);
 		}
 	}
 
 	//データベースから全てのアカウント情報の検索を行うメソッド
 	//戻り値としてArrayList<AccountInfo>型の変数を利用
 	public ArrayList<AccountInfo> selectAll(){
 		//変数宣言
 		Connection con = null;
 		Statement  smt = null;
 
 		//return用オブジェクトの生成
 		ArrayList<AccountInfo> list = new ArrayList<AccountInfo>();
 
 		//SQL文
 		String sql = "SELECT * FROM account";
 
 		try{
 			con = getConnection();
 			smt = con.createStatement();
 
 			//SQLをDBへ発行
 			ResultSet rs = smt.executeQuery(sql);
 
 			//検索結果を配列に格納
 			while(rs.next()){
 				AccountInfo accountinfo =new AccountInfo();
 				accountinfo.setId(rs.getString("id"));
 				accountinfo.setName(rs.getString("name"));
 				accountinfo.setEmail(rs.getString("email"));
 				accountinfo.setAuthority(rs.getString("authority"));
 				list.add(accountinfo);
 			}
 
 		}catch(Exception e){
 			throw new IllegalStateException(e);
 		}finally{
 			//リソースの開放
 			if(smt != null){
 				try{smt.close();}catch(SQLException ignore){}
 			}
 			if(con != null){
 				try{con.close();}catch(SQLException ignore){}
 			}
 		}
 		return list;
 	}
 }