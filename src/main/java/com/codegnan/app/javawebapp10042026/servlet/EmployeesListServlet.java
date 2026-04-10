package com.codegnan.app.javawebapp10042026.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/employeeslist")
public class EmployeesListServlet extends HttpServlet {
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		
		out.println("<html>");
		out.println("<body bgcolor='yellow'>");
		
		out.println("<table border='1' width='100%'>");
		out.println("<tr>");
		out.println("<th>Employee ID</th>");
		out.println("<th>First Name</th>");
		out.println("<th>Last Name</th>");
		out.println("<th>Date of Joining</th>");
		out.println("<th>Email Address</th>");
		out.println("<th>Login Password</th>");
		out.println("</tr>");
		
		Connection dbConn = null;
		Statement dbStmt = null;
		ResultSet dbRes = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			dbConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/cdg_hyd_jfs_050", "root", "Dad143@sis");
			dbStmt =dbConn.createStatement();
			
			String sql = "SELECT * FROM employee";
			dbRes = dbStmt.executeQuery(sql);
			while(dbRes.next()) {
				out.println("<tr>");
				out.println("<td>"+ dbRes.getInt(1)+"</td>");
				out.println("<td>"+ dbRes.getString(2)+"</td>");
				out.println("<td>"+ dbRes.getString(3)+"</td>");
				out.println("<td>"+ dbRes.getString(4)+"</td>");
				out.println("<td>"+ dbRes.getString(5)+"</td>");
				out.println("<td>"+ dbRes.getString(6)+"</td>");
				out.println("</tr>");
			}
		}catch(ClassNotFoundException cnfEx) {
			cnfEx.printStackTrace();
		}catch(SQLException sqlEx) {
			sqlEx.printStackTrace();
		}finally {
			try {
				if(dbRes!=null) {
					dbRes.close();
				}
				if(dbStmt!=null) {
					dbStmt.close();
				}
				if (dbConn != null) {
					dbConn.close();
				}
			} catch (SQLException sqlEx) {
				sqlEx.printStackTrace();
			}
		}
		out.println("</table>");
		out.println("</body>");
		out.println("</html>");
	  
	}

}
