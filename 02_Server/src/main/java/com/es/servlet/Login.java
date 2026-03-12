package com.es.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Login")
public class Login extends HttpServlet {
	// 여기가 아니라 인풋에서 실행해야 함!!!!!!!!!!!!!!!!!!!!

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		1. 유저가 입력한 값 가져오기
		String i =	request.getParameter("id");
		String p =	request.getParameter("pw");
//		2. 입력한 값 확인 
		System.out.println(i);
		System.out.println(p);

		
//		브라우저에 보여주기(output.java에 있는 것 복붙)
		response.setCharacterEncoding("utf-8");
		PrintWriter out =	response.getWriter();
		out.print("<html>");
		
		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");
		
//		6. 글자 색상 빨간색
		out.print("<style>");
		out.print("h2{color:red}");
		out.print("</style>");
		
		out.print("</head>");
		
//		3. 바디 만들기
		out.print("<body>");
		
			
//		4. 변수 준비
			String status = ""; 
		
			if (i.equals("es")) {
				if (p.equals("1004")) {
//					out.print("로그인 성공!");
					status = "로그인 성공!";
				} else {
//					out.print("비번 오류");
					status = "비번 오류";
					}
			} else {
//				out.print("존재하지 않는 회원입니다.");
				status = "존재하지 않는 회원입니다.";
			}
		
//			5. 디자인 <h1>, %s 등
			out.print("<h1>ID : " + i + "</h1>");
			out.printf("<h1>PW : %s</h1>" , p);
			out.printf("<h2>%s</h2>", status);
		
		out.print("</body>");
		
		out.print("</html>");
	
	}
	
	
// 7. 여기에 붙여넣기
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
//		1. 유저가 입력한 값 가져오기
		String i =	request.getParameter("id");
		String p =	request.getParameter("pw");
//		2. 입력한 값 확인 
		System.out.println(i);
		System.out.println(p);

		
//		브라우저에 보여주기(output.java에 있는 것 복붙)
		response.setCharacterEncoding("utf-8");
		PrintWriter out =	response.getWriter();
		out.print("<html>");
		
		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");
		
//		6. 글자 색상 빨간색
		out.print("<style>");
		out.print("h2{color:red}");
		out.print("</style>");
		
		out.print("</head>");
		
//		3. 바디 만들기
		out.print("<body>");
		
			
//		4. 변수 준비
			String status = ""; 
		
			if (i.equals("es")) {
				if (p.equals("1004")) {
//					out.print("로그인 성공!");
					status = "로그인 성공!";
				} else {
//					out.print("비번 오류");
					status = "비번 오류";
					}
			} else {
//				out.print("존재하지 않는 회원입니다.");
				status = "존재하지 않는 회원입니다.";
			}
		
//			5. 디자인 <h1>, %s 등
			out.print("<h1>ID : " + i + "</h1>");
			out.printf("<h1>PW : %s</h1>" , p);
			out.printf("<h2>%s</h2>", status);
		
		out.print("</body>");
		
		out.print("</html>");
	
	}
	
//	get은 url에 값이 뜸. post는 url에 값이 뜨지 않음!!!
		
		
	}


