package com.StudentManagement.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagement.dao.contactInformation;
import com.StudentManagement.repo.contactRepo;
@Service
public class contactServImpl implements contactService{
	
	@Autowired
	private contactRepo contactrepo;

	@Override
	public contactInformation createContactData(contactInformation contact) {
		contactInformation save = contactrepo.save(contact);
		return save;
	}

	@Override
	public contactInformation findById(Long id) {
		Optional<contactInformation> byId = contactrepo.findById(id);
		if(byId.isEmpty()) {
			throw new RuntimeException("data not found");
		}
		contactInformation contactInformation = byId.get();
		return contactInformation;
	}

	@Override
	public List<contactInformation> contactfindAll() {
List<contactInformation> all = contactrepo.findAll();
		return all;
	}
	@Override
	public contactInformation updateContactDataById(contactInformation contact, Long id) {
Optional<contactInformation> byId = contactrepo.findById(id);
if(byId.isEmpty()) {
	throw new RuntimeException("data mot found");
}
contactInformation contactInformation = byId.get();
return contactInformation;
	}
	@Override
	public void DeleteData(Long id) {
		// TODO Auto-generated method stub
	contactrepo.deleteById(id);
	}

	

}
