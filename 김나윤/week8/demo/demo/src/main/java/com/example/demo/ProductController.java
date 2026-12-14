package com.example.demo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
@ResponseBody
//객체를 주입해주는 것은 스프링 담당임 -> 이 클래스를 스프링한테 맡겨야함.
// ->스프링한테 "이거 객체로 잘 부탁한다" 라고 말해줘야함. -> How? -> 어노테이션으로
public class ProductController {
    //상품조회, 상품 등록 담당
    public ProductController (){
        //생성자 추가
        System.out.println("진짜 되나..? 진짜 스프링이 알아서 객체 생성을 하나..?");
    }


    //사용자의 요청이 날아오면 아래 메소드를 호출
    //http://localhost:8080는 메인 주소라서 생략 가능
    @RequestMapping(value = "", method = RequestMethod.GET)
    public String getProduct() {
        return "NoteBook";
    }




}
