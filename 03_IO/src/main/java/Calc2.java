

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Calc2")
public class Calc2 extends HttpServlet {
	// 여기가 아니라 인풋에서 실행해야 함!!!!!!!!!!!!!!!!!!!!

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		int xx = Integer.parseInt(request.getParameter("x"));
		int yy = Integer.parseInt(request.getParameter("y"));
		
		String[] op = request.getParameterValues("oper");
		
		System.out.println(xx);
		System.out.println(yy);
		
		
//		브라우저에 보여주기(output.java에 있는 것 복붙)
		response.setCharacterEncoding("utf-8");
		PrintWriter out =	response.getWriter();
		out.print("<html>");
		
		out.print("<head>");
		out.print("<meta charset=\"UTF-8\">");
		out.print("</head>");
		
		out.print("<body>");
		
			out.print("<div style=\"width: 500px; background-color: ivory; border: 2px solid\">");
			
			for (String operator : op) {
				if (operator.equals("+")) {
					out.printf("<div> %d + %d = %d</div>", xx, yy, xx+yy);
				} else if (operator.equals("-")) {
					out.printf("<div> %d - %d = %d</div>", xx, yy, xx-yy);
				} else if (operator.equals("*")){
					out.printf("<div> %d * %d = %d</div>", xx, yy, xx*yy);
				} else if (operator.equals("/")) {
					if (yy == 0) {
						out.println("0으로 나눌 수 없어요.");
					} else {
						double result = xx / (double)yy;
						DecimalFormat df = new DecimalFormat("#.##");
						String ttt = df.format(result);
						out.printf("<div> %d / %d = %s</div>", xx, yy, ttt);
					} 
					
//					DecimalFormat df = new DecimalFormat("#.##");
//
//					DecimalFormat은 자바에서 숫자를 원하는 모양(포맷)으로 바꿀 때 사용하는 클래스입니다.
//
//					"#.##"는 "소수점 둘째 자리까지만 표시해 줘"라는 규칙(패턴)입니다.
//
//					참고: #은 해당 자리에 숫자가 있으면 보여주고, 없으면 보여주지 않는 깔끔한 기호입니다. (예: 결과가 2.5라면 2.50이 아니라 2.5로 출력됨)
//					
					
				}
				
				
			}
			out.print("</div>");
		
		out.print("</body>");
		
		out.print("</html>");
	
	}
	
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	}

}
