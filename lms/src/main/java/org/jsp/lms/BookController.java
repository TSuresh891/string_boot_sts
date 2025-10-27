package org.jsp.lms;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {
	@Autowired
	BookRepository br;
	

	@PostMapping("/savebook")
	public Book saveBook(@RequestBody Book b) {

		return br.save(b);
	}
	
	
	@GetMapping("/findAll")
	public List<Book> findAll() {
		
		 return  br.findAll();
	}
	
	
	@DeleteMapping("/deletebook")
	public String deletebook( @RequestParam int id) {
		 br.deleteById(id);
		 
		 return "Book Deleted Successfully";
	}
	
	
	@GetMapping("/findbyid")
	public Book findById(@RequestParam int id) {
		Book b=br.findById(id).get();
		return b;
	}

}
