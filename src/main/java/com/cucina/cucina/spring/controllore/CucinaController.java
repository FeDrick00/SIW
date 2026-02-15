package com.cucina.cucina.spring.controllore;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.cucina.cucina.spring.service.CredenzialiService;

@Controller
public class CucinaController {
	
	@Autowired
    private CredenzialiService credenzialiService;
	
	@RequestMapping(value = {"/", "/index"}, method = RequestMethod.GET)
	public String index(Model model) {
		return "index";
	}
	
	@RequestMapping(value="/admin/elencoUtentiRegistrati", method = RequestMethod.GET)
    public String elencoUtentiRegistrati(Model model) {

        model.addAttribute("listaCredenziali",
        StreamSupport.stream(
        credenzialiService.getAllCredenziali().spliterator(),false)
        .filter(c->!c.getRole().equals("ADMIN"))
        .collect(Collectors.toList()));

        return "admin/elencoUtentiRegistrati";
    }
	
	@PostMapping("/admin/bannaUtente/{username}")
	@PreAuthorize("hasRole('ADMIN')")
	public String bannaUtente(@PathVariable String username){
	    credenzialiService.bannaUtente(username);
	    return "redirect:/admin/elencoUtentiRegistrati";
	}
}