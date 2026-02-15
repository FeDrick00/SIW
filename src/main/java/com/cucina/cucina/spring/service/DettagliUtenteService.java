package com.cucina.cucina.spring.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cucina.cucina.spring.model.Credenziali;
import com.cucina.cucina.spring.model.StatoUtente;
import com.cucina.cucina.spring.repository.CredenzialiRepository;

@Service
public class DettagliUtenteService implements UserDetailsService{
	
	@Autowired
    private CredenzialiRepository credenzialiRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Credenziali cred = credenzialiRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Utente non trovato"));

	    if(cred.getStato() == StatoUtente.BANNATO){
	        throw new DisabledException("Utente bannato");
	    }

	    return User.builder()
	            .username(cred.getUsername())
	            .password(cred.getPassword())
	            .authorities(cred.getRole())
                .disabled(cred.getStato() == StatoUtente.BANNATO)
	            .build();
	}
}
