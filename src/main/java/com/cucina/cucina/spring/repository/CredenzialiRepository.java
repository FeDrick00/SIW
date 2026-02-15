package com.cucina.cucina.spring.repository;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

import com.cucina.cucina.spring.model.Credenziali;

public interface CredenzialiRepository extends CrudRepository<Credenziali, Long>{
	
	public Optional<Credenziali> findByUsername(String username);
}

