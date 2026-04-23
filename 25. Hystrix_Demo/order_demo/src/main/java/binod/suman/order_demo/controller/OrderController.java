package binod.suman.order_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
	
	@GetMapping("/home")
	public String home() {
		return "<h1>This is Home page for Order Server</h1>";
	}
	
	@GetMapping("/order")
	public String order() {
		return "<h1>This is Order page for Order Server</h1>";
	}

}
