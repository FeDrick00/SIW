package com.cucina.cucina.spring.service;

import java.util.List;
import java.util.Optional;

import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cucina.cucina.spring.model.Recensione;
import com.cucina.cucina.spring.repository.RecensioneRepository;

@Service
public class RecensioneService {
	
	@Autowired
	private RecensioneRepository recensioneRepository;
	
	@Transactional
	public Recensione inserisci(Recensione recensione) {
		return recensioneRepository.save(recensione);
	}
	
	@Transactional
	public List<Recensione> tutti(){
		return (List<Recensione>) recensioneRepository.findAll();
	}
	
	@Transactional
	public Optional<Recensione> getRecensioneById(Long id){
		return recensioneRepository.findById(id);
	}
}