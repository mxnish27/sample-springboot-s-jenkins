package com.sutherland.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sample")
public class SampleController {
    
	    @GetMapping
		public String welcome() {
			return "Welcome to spring boot";
			
			
		}
	    @GetMapping("/getreq")
		public String anotherreq() {
			return "another get request";
			
		}
	    @PostMapping
	    public String postmethod() {
	    	return "foahfoahfae postmapping";
	    	
	    	
	    }
	    @PutMapping
	    public String putRequest() {
	    	return "aoaeoifadf";
	    	
	    }
	    @DeleteMapping
	    public String DeleteMethod() {
	    	return "thisis delete method";
	    }
}


