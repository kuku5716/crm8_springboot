package com.zeus.domain;

import java.util.Date;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class LombokTest {

	// 자바에서 테스트할 때(main 함수같이)
	//@Test
	public void testLombok() {
		BoardLombok bl = new BoardLombok();
		System.out.println(bl.toString());
	}
	
	//@Test
	public void testLombok2() {
		BoardLombok bl = new BoardLombok("게시판에 글 올리기");
		System.out.println(bl.toString());
	}
	//@Test
	public void testLombokGetter() {
		BoardLombok bl = new BoardLombok(10, 11, "게시판", "게시판 조아", 5, 1, new Date());
		System.out.println(bl.toString());
	}
}
