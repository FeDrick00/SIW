package com.cucina.cucina.spring.service;

import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cucina.cucina.spring.model.Utente;
import com.cucina.cucina.spring.repository.UtenteRepository;

@Service
public class UtenteService {
	
	@Autowired
	protected UtenteRepository utenteRepository;
	
	@Transactional
	public Utente getUtente(Long id) {
		Optional<Utente> result = this.utenteRepository.findById(id);
		return result.orElse(null);
	}
	
	@Transactional
	public Utente saveUtente(Utente utente) {
		return this.utenteRepository.save(utente);
	}
	
}