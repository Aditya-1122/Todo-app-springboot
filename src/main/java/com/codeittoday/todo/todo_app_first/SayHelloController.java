package com.codeittoday.todo.todo_app_first;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class SayHelloController {
	// "sayHello" - Hello
	@RequestMapping("/sayHello")
	@ResponseBody
	public String sayHello() {
		return "Hello! Aditya Here";
	}
	
	@RequestMapping("/sayHelloHtml")
	@ResponseBody
	public String sayHelloHtml() {
		StringBuffer sb = new StringBuffer();
		sb.append("<html>");
		sb.append("<head>");
		sb.append("</title>");
		sb.append("Todo");
		sb.append("</title>");
		sb.append("</head>");
		sb.append("<body>");
		sb.append("Hello It is Html");
		sb.append("</body>");
		sb.append("</html>");
		return sb.toString();
	}
	
	//jsp -- It is a view technology
	//src/main/resources/META-INF/resources/WEB-INF/jsp/
	@RequestMapping("/sayHelloJsp")
	public String sayHelloJsp() {
		return "sayHello";
	}
}
