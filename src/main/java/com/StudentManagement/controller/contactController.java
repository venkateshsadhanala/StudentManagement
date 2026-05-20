package com.StudentManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.StudentManagement.dao.contactInformation;
import com.StudentManagement.service.contactServImpl;

@RestController
@RequestMapping("/contact")
public class contactController {
	@Autowired
	private contactServImpl contactservimpl;
	@PostMapping("/cre")
	public ResponseEntity<contactInformation> createContactData(@RequestBody contactInformation contactinformation){
		contactInformation contactData = contactservimpl.createContactData(contactinformation);
		return new ResponseEntity<contactInformation>(contactData,HttpStatus.OK);
		
	}
@GetMapping("/get/{id}")
	public ResponseEntity<contactInformation> findById(@PathVariable Long id){
		contactInformation byId = contactservimpl.findById(id);
		return new ResponseEntity<contactInformation>(byId,HttpStatus.OK);
		
	}
	@GetMapping("/getall")
	public List<contactInformation> contactfindAll(){
		List<contactInformation> contactfindAll = contactservimpl.contactfindAll();
		return contactfindAll;
		
	}
	@PutMapping("/update/{id}/{phoneNumber}")
	public ResponseEntity<contactInformation> updateContactDataById(@RequestBody contactInformation contact,@PathVariable Long id){
		contactInformation updateContactDataById = contactservimpl.updateContactDataById(contact, id);
		return new ResponseEntity<contactInformation>(updateContactDataById,HttpStatus.OK);
		
	}
	@DeleteMapping("/del/{id}")
	public void deleteData(@PathVariable Long id) {
		contactservimpl.DeleteData(id);	
	}
}
