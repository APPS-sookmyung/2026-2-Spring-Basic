## Apache Tomcat

- Apache (비영리 재단)
- tomcat : 웹서버
  -> 인터넷 상에서 공간을 만들어주는 것이 톰캣
  -> 공간을 어디에 만들어 놨을까? **내 컴퓨터**
  -> 내 컴퓨터 주소는 어떻게 될까? http://localhost

- 포트란? port 항구
- 내 컴퓨터를 하나의 프로젝트만을 위해서 사용하지는 않음.
  -> ex. 스프링 상품조회 서비스 이용하실 분들은 1번 항구로 오세요
- 8080


## @Controller
사실 @controller는 @component를 포함 
-> 따로 쓸 필요 없다. 

- To. 스프링 : 이 클래스 스프링 빈으로 등록하는 것은 물론 나 컨트롤러로 쓸 거야.
- 사용법: @RequestMapping handler method
- 핸들러(handler)란? 사용자의 요청에 의해 자동으로 호출되는 메소드 
- <-> 일반메소드: 개발자의 요청에 의해 호출되는..

- @RequestMapping은 어떤 사용자의 요청에 대응하는 걸까?
-> 소괄호를 사용해  HTTP 내용을 구체적으로..


## HTTP

**Request 요청**
- URL (주소)
- Method (목적)  ex. 조회, 삽입, 수정...
  - 조회 : GET (데이터를 얻는다)
  - 등록/생성/삽입 : POST
  - 수정 : PUT (전체 수정) cf. 부분수정은 PATCH
  - 삭제 : DELETE

## @RestController
**Response**
- Body : 데이터
- 

