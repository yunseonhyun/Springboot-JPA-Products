package com.example.demoTESTproject.controller;

import com.example.demoTESTproject.medel.Products;
import com.example.demoTESTproject.repository.ProductsRepository;
import org.antlr.v4.runtime.tree.pattern.ParseTreePattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
// http://localhost:8080/   개발용 주소
// https://localhost:8080/ https 배포후 클라이언트 사용 주소

/*
@ 어노테이션 = .java에 작성한 기능을 @명칭으로 축소하여 작성된 문서 기능을 사용하는 것
                기존에 제공되는 어노테이션 존재, 우리도 어노테이션을 생성할 수 있음

기본적인 어노테이션 이외에 너무 많은 어노테이션을 사용할 경우 어노테이션 개발자들이 만든
규약을 따라야하고, 따르기 위해서는 방대한 지식을 어노테이션 사용자가 보유해야하기 때문에 많은 사용 지양

우리나라는 적당히 필요한 어노테이션만 사용

@Controller     = .html과 연결할 때 사용하는 어노테이션
                  jsp의 경우에는 .html이 인텔리제이 내부에서 사용할 것이기 때문에
                  Controller
                  React로 만든 프로젝트를 프론트엔드에서 build 작업을 하고 나면
                  React에서 만든 프론트엔드 또한 @RestController -> @Controller로 변경해야함

@RestController = DB나 SNS 로그인, 토큰과 같은 데이터를 전송할 때 사용하는 어노테이션
                  React 와 연결 작업을 하여 코딩을 진행할 경우에는
                  주로 @RestController 사용할 것


==============================================================================================
http 메서드(=기능) 매핑 어노테이션
==============================================================================================
@RequestMapping("/주소들") : 아래 작성한 http 메서드를 사용하기 전에 많이 사용했던 방법
                             특정 Controller의 전체 시작하는 주소 명칭을 묶어서 작성하기도 함
----------------------------------------------------------------------------------------------
@GetMapping("/주소들")    : 데이터를 DB에서 가져온 후 프론트엔드에서 주로 조회할 때 사용
                      이외에도 이메일 인증이나 다양한 작업을 하기도 함
@PostMapping("/주소들")   : 프론트엔드에서 전달 받은 데이터를 DB에 저장할 때 사용
@PutMapping("/주소들")    : 프론트엔드에서 전달 받은 데이터로 기존에 저장된 데이터를 전체 수정할 때 사용
@PatchMapping("/주소들")    : 프론트엔드에서 전달 받은 데이터로 기존에 저장된 데이터를 부분 수정할 때 사용
@DeleteMapping("/주소들") : DB 내부 존재하는 데이터를 제거할 때 사용
*/
@RestController
public class IndexController {

    @Autowired
    private ProductsRepository productsRepository;

    @GetMapping("/")
    public String index() {
        return "index.html";
    }

    @GetMapping("/products/all")
    public List<Products> findall(){
        return productsRepository.findAll();
    }
}
