package com.cucina.cucina.spring.controller.validator;

import org.springframework.stereotype.Component;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.cucina.cucina.spring.model.Utente;

@Component
public class UtenteValidator implements Validator{
	
	final Integer MAX_NAME_LENGHT = 50;
	final Integer MIN_NAME_LENGHT = 1;
	
	@Override
	public void validate(Object o, Errors errors) {
		Utente utente = (Utente) o;
		String nome = utente.getNome().trim();
		String cognome = utente.getCognome().trim();
		
		if(nome.isEmpty())
			errors.rejectValue("nome", "required");
		else if(nome.length() < MIN_NAME_LENGHT || nome.length() > MAX_NAME_LENGHT)
			errors.rejectValue("nome", "size");
	
	if(cognome.isEmpty())
		errors.rejectValue("cognome", "required");
	else if(cognome.length() < MIN_NAME_LENGHT || cognome.length() > MAX_NAME_LENGHT)
		errors.rejectValue("cognome", "size");
	}
	
	@Override
	public boolean supports(Class<?> clazz) {
		return Utente.class.equals(clazz);
	}
}
