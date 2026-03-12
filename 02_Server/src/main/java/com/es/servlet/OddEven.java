package com.es.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/OddEven")
public class OddEven extends HttpServlet {
	// 여기가 아니라 인풋에서 실행해야 함!!!!!!!!!!!!!!!!!!!!

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String n =	request.getParameter("num");
		System.out.println(n);
//		유저가 입력한 값을 잘 입력했다.
		
		
		
		int n2 = Integer.parseInt(n);
//		인트가 된 n2, 이것을 이용해 if문 사용!
		
		
		
		if (n2 % 2 == 0) {
			System.out.println("짝");
		} else {
			System.out.println("홀");
		}
		
		
		
//		브라우저에 보여주기(output.java에 있는 것 복붙)
		response.setCharacterEncoding("utf-8");
		PrintWriter out =	response.getWriter();
		out.print("<html>");
		
		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");
		out.print("</head>");
		
		out.print("<body>");
		
		if (n2 % 2 == 0) {
//			out.print("짝");
			out.print("<h1>짝</h1>");
		} else {
//			out.print("홀");
			out.print("<h1>홀</h1>");
//			out.print로 고쳐주기!
		}
		
		
		out.print("</body>");
		
		out.print("</html>");
	
	}
	
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

}
