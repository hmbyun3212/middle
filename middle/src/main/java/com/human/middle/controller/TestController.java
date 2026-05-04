package com.human.middle.controller;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController // JSON 역직렬화 기능이 포함되어 있음
@RequestMapping("/api")
public class TestController {
    // DB 대신에 List 사용
    // 상품 리스트와는 별도로 회원 정보를 담을 리스트 생성
    private static final List<Map<String, Object>> productList = new ArrayList<>();
    private static int nextId = 1;


    @RequestMapping("/hello")
    public  String hello() {
        return "Hello, World!";
    }
    // 매개변수가 없는 Get 메서드 구현
    @GetMapping("/name")
    public  String getName() {
        return "휴먼교육센터";
    }
    // pathVariable : URL 경로에 값을 포함하여 요청을 처리
    @GetMapping("/post/{id}")
    public String getPost(@PathVariable String id) {
        return id;
    }
    // RequestParam : 쿼리 형식으로 값을 전달
    // http://localhost:8111/api/request?name=변후민&email=bhm3212@naver.com&phone=010-7376-3212
    @GetMapping("/request")
    public String getRequestParam(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String phone
    ) {
        return name + " " + email + " " + phone;
    }

    // POST 방식 : Body에 정보를 실어서 전송 하는 방식
    // email, pwd, name 전송 해서 수신 받기
    @PostMapping("/register")
    public String register(@RequestBody Map<String, String> map) {
        Map<String, String> result = new HashMap<>();
        result.put("name", map.get("name"));
        result.put("email", map.get("email"));
        result.put("pwd", map.get("pwd"));


        return result.toString();
    }

    // POST 방식
    // email, pwd를 입력해서 로그인 성공 실패를 전달하기
    // 반환값은 boolean 타입으로 성공/실패
    @PostMapping("/login")
    public boolean login(@RequestBody Map<String, String> map) {
        String email = map.get("email");
        String pwd = map.get("pwd");

        // 임시 로직: admin / 1234 일 때만 성공
        return "admin".equals(email) && "1234".equals(pwd);
    }


    // POST 방식으로 상품 등록 하기
    // id(자동증가), name, price, category, desc
    @PostMapping("/product")
    public Map<String, Object> creatProduct(@RequestBody Map<String, Object> map) {
        // 등록할 상품 구성
        Map<String, Object> product = new HashMap<>();
        product.put("id", nextId++);
        product.put("name", map.get("name"));
        product.put("price", map.get("price"));
        product.put("category", map.get("category"));
        product.put("desc", map.get("desc"));

        productList.add(product);

        return product;
    }

    // GET으로 상품 조회 하기
    @GetMapping("/product/{id}")
    public Object getProduct(@PathVariable int id) {
        for (Map<String, Object> p : productList) {
            if (p.get("id").equals(id)) {
                return p;
            }
        }
        return "해당 ID의 상품이 없습니다.";
    }


    // PUT으로 상품 수정하기
    @PutMapping("/product/{id}")
    public String updateProduct(@PathVariable int id, @RequestBody Map<String, Object> map) {
        for (Map<String, Object> p : productList) {
            if (p.get("id").equals(id)) {
                p.put("name", map.get("name"));
                p.put("price", map.get("price"));
                p.put("category", map.get("category"));
                p.put("desc", map.get("desc"));
                return id + "번 상품 수정 완료";
            }
        }
        return "수정할 상품을 찾지 못했습니다.";
    }

    // DELETE로 상품 삭제 하기
    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable int id) {
        boolean removed = productList.removeIf(p -> p.get("id").equals(id));
        return removed ? id + "번 상품 삭제 완료" : "삭제할 상품이 없습니다.";
    }
}

