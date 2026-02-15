package com.cucina.cucina.spring.controllore;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.cucina.cucina.spring.controller.validator.CredenzialiValidator;
import com.cucina.cucina.spring.controller.validator.UtenteValidator;
import com.cucina.cucina.spring.model.Credenziali;
import com.cucina.cucina.spring.model.Utente;
import com.cucina.cucina.spring.service.CredenzialiService;

@Controller
public class AuthenticationController {
	
	@Autowired
	private CredenzialiService credenzialiService;
	
	@Autowired
	private CredenzialiValidator credenzialiValidator;
	
	@Autowired
	private UtenteValidator utenteValidator;
	
	@RequestMapping(value = "/register", method = RequestMethod.GET)
	public String registra(Model model) {
		model.addAttribute("utente", new Utente());
		model.addAttribute("credenziali", new Credenziali());
		return "registrati";
	}
	
	@RequestMapping(value = "/register", method = RequestMethod.POST)
	public String registra(@ModelAttribute("utente") Utente utente, @ModelAttribute("credenziali") Credenziali credenziali,
			                     BindingResult UtenteBindingResult, BindingResult CredenzialiBindingResult, Model model) {
		
		this.utenteValidator.validate(utente, UtenteBindingResult);
		this.credenzialiValidator.validate(credenziali, CredenzialiBindingResult);
		if(!UtenteBindingResult.hasErrors() && !CredenzialiBindingResult.hasErrors()) {
			credenziali.setUtente(utente);
			credenzialiService.saveCredenziali(credenziali);
			return "registrazioneConfermata";
		}
		return "registrati";
	}
	
	@RequestMapping(value = "/login", method = RequestMethod.GET)
	public String loggin(Model model) {
		return "login";
	}
	
	
	@RequestMapping(value = "/logout", method = RequestMethod.GET)
	public String slogga(Model model) {
		return "index";
	}
	
	@RequestMapping(value = "/default", method = RequestMethod.GET)
	public String paginaDefault(Model model) {
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if(auth == null || auth instanceof AnonymousAuthenticationToken) {
			return "index";
		}
		
		UserDetails utenteDettagli = (UserDetails)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Credenziali credenziali = credenzialiService.getCredenziali(utenteDettagli.getUsername());
		if(credenziali.getRole().equals(Credenziali.ADMIN_ROLE)) {
			return "admin/adminHome";
		}
		return "userHome";
	}
}
