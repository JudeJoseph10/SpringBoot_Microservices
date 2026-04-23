package binod.suman.Product.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {
	
	@GetMapping("/home")	
	public String base() {
		return "<h1>This is Home page for Product Server</h1>";
	}
	
	@GetMapping("/user")	
	public String user() {
		return "<h1>This is User page for Product Server</h1>";
	}
	
	@GetMapping("/admin")	
	public String admin() {
		return "<h1>This is Admin page for Product Server</h1>";
	}

}
