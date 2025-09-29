package com.example.demoTESTproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
프로젝트 실행하면서 문제가 생길경우
build.gradle이나 @SpringBootApllication이 존재하는 파일에
코드를 수정하라 할 것

build와 @SpringBootApplication 메인 실행 파일은
수정할 것이 없음 변경 금지

개발자가 작성한 코드 문제

1) 데이터베이스 연결하면서 mybatis 문제 터질 것
    -> mapper sql 구문을 읽을 수 없다.
    @Mapper 실행하는 것을 추가해라.. -> 할 이유 없음
    본인이 작성한 mapper와 자바 파일에서 id와 기능 명칭 불일치로 인하여 발생하는 문제

 */

// Tomcat started
@SpringBootApplication
public class DemoTesTprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoTesTprojectApplication.class, args);
	}

}
