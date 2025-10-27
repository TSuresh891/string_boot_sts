package org.google.linkedin.controller;

import org.google.linkedin.entity.Education;
import org.google.linkedin.service.EducationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EductionController {
   @Autowired
   EducationService es;
   
   @PostMapping("/educations/{id}")
   public ResponseEntity<?> saveEducation(@RequestBody Education e,@PathVariable int id){
	   return es.saveEducation(e,id);
   }
   
   @GetMapping("/educations")
   public ResponseEntity<?> findAll(){
	   return es.findAll();
   }
   
   @GetMapping("/educations/{uid}")
   public ResponseEntity<?> findAllById(@PathVariable int uid){
	   return es.findAllById(uid);
   }
 
   //@DeleteMapping("/educations{id}")
   
}
