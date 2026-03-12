package com.es.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Output") // url
public class Output extends HttpServlet {
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String s =	request.getParameter("say");
		String c =	request.getParameter("cnt");
		int cc = Integer.parseInt(c);
		
		
		// 브라우저에 뭘 쓰고 싶음(html)
		response.setCharacterEncoding("utf-8");
		PrintWriter out =	response.getWriter();
		out.print("<html>");
		
		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");
//		<meta charset="UTF-8">은 웹 브라우저에게 "이 웹페이지의 글자들을 UTF-8 방식으로 읽고 화면에 보여줘"라고 알려주는 HTML 명령어(태그)입니다.
		out.print("</head>");
		
		out.print("<body>");
			for (int i = 0; i < cc; i++) {
				out.print("<h1>" + s + "</h>");
			}
		
		
		out.print("</body>");
		
		out.print("</html>");
		// 여기가 아니라 인풋에서 실행해야 함!!!!!!!!!!!!!!!!!!!!
	}
	// 브라우저에 뭘 쓰고 싶음(html)

	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

}
