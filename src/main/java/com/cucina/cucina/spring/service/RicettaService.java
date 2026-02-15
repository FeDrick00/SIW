package com.cucina.cucina.spring.service;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cucina.cucina.spring.model.Ricetta;
import com.cucina.cucina.spring.repository.RicettaRepository;

@Service
public class RicettaService {
	
	@Autowired
	private RicettaRepository ricettaRepository;
	
	@Transactional
	public Ricetta inserisci(Ricetta ricetta) {
		return ricettaRepository.save(ricetta);
	}
	
	@Transactional
	public List<Ricetta> tutti(){
		return (List<Ricetta>) ricettaRepository.findAll();
	}
	
	@Transactional
	public Optional<Ricetta> getRicettaById(Long id){
		return ricettaRepository.findById(id);
	}
}