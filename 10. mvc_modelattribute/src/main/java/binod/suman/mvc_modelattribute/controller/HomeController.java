package binod.suman.mvc_modelattribute.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import binod.suman.mvc_modelattribute.entity.Student;

@Controller
public class HomeController {

	@RequestMapping(value="/")
	public ModelAndView test(HttpServletResponse response) throws IOException{
		return new ModelAndView("home");
	}
	
	@RequestMapping(value="/result")
	public ModelAndView showMessage(@ModelAttribute("student")Student student) {
 
		
		
		System.out.println("Roll :"+student.getRoll());
		System.out.println("Name :"+student.getName());
		
		if(student.getRoll() == 120) {
			student.setPhysics(80);
			student.setMath(70);
		}
		
		student.setTotal(student.getMath() + student.getPhysics());
		
		ModelAndView mv = new ModelAndView("show");
		mv.addObject("student",student);
		return mv;
	}
	
	
}
