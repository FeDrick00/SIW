package com.cucina.cucina.spring.service;


import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cucina.cucina.spring.model.Credenziali;
import com.cucina.cucina.spring.model.StatoUtente;
import com.cucina.cucina.spring.repository.CredenzialiRepository;

@Service
public class CredenzialiService {
	
	@Autowired
	protected PasswordEncoder passwordEncoder;
	
	@Autowired
	protected CredenzialiRepository credenzialiRepository;
	
	@Transactional
	public Credenziali getCredenziali(Long id) {
		Optional<Credenziali> result = this.credenzialiRepository.findById(id);
		return result.orElse(null);
	}
	
	@Transactional
	public Credenziali getCredenziali(String username) {
		Optional<Credenziali> result = this.credenzialiRepository.findByUsername(username);
		return result.orElse(null);
	}
	
	@Transactional
	public Credenziali saveCredenziali(Credenziali credenziali) {
		if(credenziali.getUsername().equals("admin")) {
		credenziali.setRole(Credenziali.ADMIN_ROLE);
		}
		else {
			credenziali.setRole(Credenziali.DEFAULT_ROLE);
		}
		credenziali.setPassword(this.passwordEncoder.encode(credenziali.getPassword()));
		return this.credenzialiRepository.save(credenziali);
	}
	
	@Transactional
    public Iterable<Credenziali> getAllCredenziali() {
        return credenzialiRepository.findAll();
    }
	
	@Transactional
	public void bannaUtente(String username) {
	    Credenziali c = credenzialiRepository
	        .findByUsername(username)
	        .orElseThrow(() -> new RuntimeException("Utente non trovato"));

	    c.setStato(StatoUtente.BANNATO);
	}
}