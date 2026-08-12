package com.example.printing.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.printing.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long>{

}
