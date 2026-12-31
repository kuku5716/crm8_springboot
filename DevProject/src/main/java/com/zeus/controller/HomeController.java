package com.zeus.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.zeus.domain.Member;
import com.zeus.domain.Person;

import lombok.extern.java.Log;

// 화면으로부터 요청을 받으면 반응함
@Log
@Controller
public class HomeController {
	
	// @RequestMapping(value = {"/home"}, method = RequestMethod.GET)
	@GetMapping("/home")
	public String home(Locale locale, Model model) {
		// home.jsp 데이터 전달
		LocalDateTime date = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		String formatted = date.format(formatter);
		
		model.addAttribute("formatted", formatted);
		log.info("환영합니다. 지역은 " + locale);
		return "home";
	}
	
	@GetMapping("/home2")
	public String home2(Model model) {
		return "home2";
	}
	
	@GetMapping("/home3")
	public String home3(Model model) {
		List<String> ls = new ArrayList<String>();
		ls.add("홍길동");
		ls.add("저길동");
		ls.add("고길동");
		//String[] ls = {"홍길동1", "저길동1", "구길동1"};
		//List<String> ls = Arrays.asList("홍길동2", "저길동2", "구길동2");
		
		model.addAttribute("ls",ls);
		
		return "home3";
	}
	
	@GetMapping("/home4")
	public String home4(Model model) {
		Map<String, String> map = new HashMap();
		map.put("userId", "user1234");
		map.put("userPw", "pw1234");
		map.put("userEmail", "idongjun952@gmail.com");
		map.put("userName", "홍길동");
		
		model.addAttribute("map", map);
		
		return "home4";
	}
	
	@GetMapping("/home5")
	public String home5(Model model) {
		Member member = new Member();
		List<String> hobbyList = Arrays.asList("Music", "movie");
		member.setHobbyList(hobbyList);
		model.addAttribute("member",member);
		
		return "home5";
	}
	
	@GetMapping("/home6")
	public void home6(Model model) {
		model.addAttribute("message", "안녕하세요.");
	}
	
	@GetMapping("/person")
	public String person(Model model) {
		Person person = Person.builder().name("ldj").age(27).phone("010-5789-5716").build();
		model.addAttribute("person", person);
		return "person";
	}
	
	@RequestMapping(value = {"/person2"}, method = RequestMethod.GET)
	public String person2(Model model) {
		Person person = Person.builder().name("ldj").age(27).phone("010-5789-5716").build();
		model.addAttribute("person", person);
		return "person2";
	}
}
