package com.es.test;



import javax.servlet.http.HttpServletRequest;

public class Model {
    public static void makeInfo(HttpServletRequest request) {
        //    1. 값 받기
        String name = request.getParameter("name");
        String age = request.getParameter("age");
        String gender = request.getParameter("gender");
        String inter[] =  request.getParameterValues("inter");
        // 스트링 배열
        // 컨트롤 디 = 복제

        String inter2 = "";
        for(String i : inter){
            System.out.println(i);
            inter2 += i + " / ";
        }

        // 결과에서 무엇을 쓸 것인가?
        // 한 번에 뭉쳐서 보내자 = 객체를 만들자.
        Information info = new Information(name, age,gender,inter2);

        request.setAttribute("information", info);
    }


}
