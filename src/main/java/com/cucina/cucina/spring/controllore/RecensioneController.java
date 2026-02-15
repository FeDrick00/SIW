package com.cucina.cucina.spring.controllore;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import com.cucina.cucina.spring.model.Recensione;
import com.cucina.cucina.spring.model.Ricetta;
import com.cucina.cucina.spring.repository.RecensioneRepository;
import com.cucina.cucina.spring.repository.RicettaRepository;
import com.cucina.cucina.spring.service.RecensioneService;

import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class RecensioneController {
	
	@Autowired
	private RecensioneRepository recensioneRepository;
	
	@Autowired
	private RecensioneService recensioneService;
	
	@Autowired
	private RicettaRepository ricettaRepository;
	
	@RequestMapping(value = "/recensione", method = RequestMethod.GET)
	public String homeRecensioni(Model model) {
		model.addAttribute("listaRecensioni", this.recensioneService.tutti());
		model.addAttribute("recensione", new Recensione());
		return "elencoRecensioni";
	}
	
	@RequestMapping(value = "/ricetta/{id}/recensione", method = RequestMethod.GET)
	public String recensioniPerRicetta(@PathVariable Long id, Model model) {

	    model.addAttribute("listaRecensioni",recensioneRepository.findByRicettaId(id));
	    return "elencoRecensioni";
	}
	
	
	@RequestMapping(value = "/addRecensione/{id}", method = RequestMethod.GET)
	public String mostraFormRecensione(@PathVariable("id") Long id, Model model) {

	    Ricetta ricetta = ricettaRepository.findById(id).get();

	    model.addAttribute("ricetta", ricetta);
	    model.addAttribute("recensione", new Recensione());

	    return "aggiungiRecensione";
	}
	
	
	@RequestMapping(value = "/addRecensione", method = RequestMethod.POST)
	public String add(@RequestParam("ricettaId") Long ricettaId,
	                  @ModelAttribute("recensione") Recensione recensione) {

	    Ricetta ricetta = ricettaRepository.findById(ricettaId).get();

	    recensione.setRicetta(ricetta);

	    recensioneService.inserisci(recensione);

	    return "redirect:/ricetta";
	}
	
	
	@RequestMapping(value = "/editRecensione/{id}", method = RequestMethod.GET)
	public String modificaRecensione(@PathVariable("id") Long id, Model model) {

	    Recensione recensione = recensioneRepository.findById(id).get();

	    model.addAttribute("recensione", recensione);

	    return "editRecensione";
	}
	
	@RequestMapping(value = "/editRecensione", method = RequestMethod.POST)
	public String modificaRecensione(@ModelAttribute("recensione") Recensione recensione, Model model, BindingResult bindingResult) {
		Recensione recensioneDB = recensioneRepository.findById(recensione.getId()).get();
		recensioneDB.setValutazione(recensione.getValutazione());
		recensioneDB.setTestoRecensione(recensione.getTestoRecensione());
		recensioneService.inserisci(recensioneDB);
		Long ricettaId = recensioneDB.getRicetta().getId();
		return "redirect:/ricetta/" + ricettaId + "/recensione";
	}
	
	@RequestMapping(value = "/deleteRecensione", method = RequestMethod.POST)
	public String cancellaRecensione(@ModelAttribute("recensione") Recensione recensione, Model model, BindingResult bindingResult) {
		Recensione recensioneDB = recensioneRepository.findById(recensione.getId()).get();
		Long ricettaId = recensioneDB.getRicetta().getId();
		System.out.println(recensione.getId());
		this.recensioneRepository.deleteById(recensione.getId());
		return "redirect:/ricetta/" + ricettaId+ "/recensione";
	}
}