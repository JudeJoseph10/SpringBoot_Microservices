package binod.suman.Server_Second.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Server_Second_Controller {
	
	@GetMapping("/home")	
	public String base() {
		return "<h1>This is Home page for Server Second</h1>";
	}
	
	@GetMapping("/user")	
	public String user() {
		return "<h1>This is User page for Server Second</h1>";
	}
	
	@GetMapping("/admin")	
	public String admin() {
		return "<h1>This is Admin page for Server Second</h1>";
	}
	

}
