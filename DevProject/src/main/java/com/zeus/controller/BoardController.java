package com.zeus.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import lombok.extern.java.Log;

// 화면으로부터 요청을 받으면 반응함
@Log
@Controller
@RequestMapping("/board")
public class BoardController {
	
	// @RequestMapping(value = {"/home"}, method = RequestMethod.GET)
	@GetMapping("/home")
	public String home() {
		return "board/home";
	}
	
	@GetMapping("/read/{boardNo}")
	public String read(@PathVariable("boardNo") int boardNo, Model model) {
		String strDate = "오늘 날씨 매우 추움. /board/read";
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo",boardNo);
		return "board/read";
	}
	
	@PostMapping("/read/{boardNo}")
	public String postRead(@PathVariable("boardNo") int boardNo, Model model) {
		String strDate = "오늘 날씨 매우 추움. /board/read";
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo",boardNo);
		return "board/read";
	}
	
	// get 방식으로 게시판 번호 읽기
	@GetMapping("/boardRead")
	public String boardRead(int boardNo, Model model) {
		String strDate = String.format("게시판 번호 %d /board/read", boardNo);
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", boardNo);
		return "board/read";
	}
	
	// post 방식으로 게시판 번호 읽기
	@PostMapping("/boardRead")
	public String postBoardRead(int boardNo, Model model) {
		String strDate = String.format("(Post방식)게시판 번호 %d /board/read", boardNo);
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", boardNo);
		return "board/read";
	}
	
	// get 방식으로 게시판 번호 읽기
	@GetMapping(value = "/boardRead", params = "boardNo")
	public String boardReadParam(Model model) {
		String strDate = String.format("게시판 번호 /boardread");
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", 10);
		return "board/read";
	}
	
	// get 방식으로 게시판 번호 읽기
	@GetMapping(value = "/boardRead", params = "boardNo1")
	public String boardReadParam1(Model model) {
		String strDate = String.format("게시판 번호 /boardreadParam boardNo1");
		model.addAttribute("strDate", strDate);
		model.addAttribute("boardNo", 10);
		return "board/read";
	}
	
}
