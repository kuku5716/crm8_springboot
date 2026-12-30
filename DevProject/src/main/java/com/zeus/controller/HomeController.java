package com.zeus.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

// 화면으로부터 요청을 받으면 반응함
@Controller
public class HomeController {
	
	// 1. 브라우저에서 "/" 요청 시 home() 작동
	@RequestMapping(value = "/")
	public String home(Model model) {
		// 2. List<Student> 작업을 하고, 해당 데이터를 home.jsp에 전달
		
		// 3. 브라우저 화면에 보여줄 home.jsp를 콜함
		return "home";
	}
	// 1. 브라우저에서 "/" 요청 시 home() 작동
	@RequestMapping(value = "/my")
	public String my(Model model) {
		// 2. List<Student> 작업을 하고, 해당 데이터를 home.jsp에 전달
		
		// 3. 브라우저 화면에 보여줄 home.jsp를 콜함
		return "member";
	}
}
