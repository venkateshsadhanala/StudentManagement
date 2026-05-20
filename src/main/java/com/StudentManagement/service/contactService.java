package com.StudentManagement.service;

import java.util.List;

import com.StudentManagement.dao.contactInformation;

public interface contactService {
public contactInformation createContactData(contactInformation contact);

public contactInformation findById(Long id);

public List<contactInformation> contactfindAll();

public contactInformation updateContactDataById(contactInformation contact,Long id);

public void DeleteData(Long id);

}
