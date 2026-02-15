package com.cucina.cucina.spring.controllore;

import java.io.IOException;



import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.cucina.cucina.spring.model.Recensione;
import com.cucina.cucina.spring.model.Ricetta;
import com.cucina.cucina.spring.repository.RicettaRepository;
import com.cucina.cucina.spring.service.RicettaService;



@Controller
public class RicettaController {
	
	
	@Autowired
	private RicettaRepository ricettaRepository;
	
	@Autowired
	private RicettaService ricettaService;
	
	@RequestMapping(value = "/ricetta", method = RequestMethod.GET)
	public String homeRicette(Model model) {
		model.addAttribute("listaRicette", this.ricettaService.tutti());
		model.addAttribute("ricetta", new Ricetta());
		return "elencoRicette";
	}
	
	@RequestMapping(value = "/ricetta/{id}", method = RequestMethod.GET)
	public String dettaglioRicetta(@PathVariable("id") Long id, Model model) {

	    Optional<Ricetta> optional = ricettaRepository.findById(id);

	    if (optional.isPresent()) {
	        model.addAttribute("ricetta", optional.get());
	        model.addAttribute("recensione", new Recensione());
	        return "ricettaDettaglio";
	    } else {
	        return "redirect:/ricetta";
	    }
	}
	
	@RequestMapping(value = "/addRicetta", method = RequestMethod.GET)
	public String add(Model model) {
		model.addAttribute("ricetta", new Ricetta());
		return "aggiungiRicetta";
	}
	
	@RequestMapping(value = "/addRicetta", method = RequestMethod.POST)
	public String add(@ModelAttribute("ricetta") Ricetta ricetta,
	                  @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {
		

		 if (file != null && !file.isEmpty()) {
		        try {
		            String uploadDir = "D:/ImmaginiCucina/";
		            Files.createDirectories(Paths.get(uploadDir));
		            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

		            Path path = Paths.get(uploadDir + fileName);
		            Files.write(path, file.getBytes());

		            ricetta.setImmagine(fileName);
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }


	    ricettaService.inserisci(ricetta);
	    return "redirect:/ricetta";
	}
	
	
	@RequestMapping(value = "/editRicetta/{id}", method = RequestMethod.GET)
		public String modificaRicetta(@PathVariable("id") Long id, Model model) {
			model.addAttribute("ricetta", this.ricettaRepository.findById(id));
			return "editRicetta";
		}
	
	
	@RequestMapping(value = "/editRicetta", method = RequestMethod.POST)
	public String modifica(@ModelAttribute("ricetta") Ricetta ricetta,
	                       @RequestParam(value = "file", required = false) MultipartFile file) throws IOException {
		
	    Ricetta ricettaDB = ricettaRepository.findById(ricetta.getId()).get();

	    if (file != null && !file.isEmpty()) {
	        String uploadDir = "D:/ImmaginiCucina/";
	        Files.createDirectories(Paths.get(uploadDir));

	        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
	        Path path = Paths.get(uploadDir + fileName);
	        Files.write(path, file.getBytes());

	        ricettaDB.setImmagine(fileName); //nuova immagine
	    }

	    ricettaDB.setCategoria(ricetta.getCategoria());
	    ricettaDB.setDescrizione(ricetta.getDescrizione());
	    ricettaDB.setTitolo(ricetta.getTitolo());
	    ricettaDB.setListaIngredienti(ricetta.getListaIngredienti());
	    ricettaDB.setDifficolta(ricetta.getDifficolta());
	    ricettaDB.setProcedimento(ricetta.getProcedimento());
	    ricettaDB.setTempoDiPreparazione(ricetta.getTempoDiPreparazione());

	    ricettaService.inserisci(ricettaDB);

	    return "redirect:/ricetta";
	}
	
	@RequestMapping(value = "/deleteRicetta", method = RequestMethod.POST)
	public String cancellaRicetta(@ModelAttribute("ricetta") Ricetta ricetta, Model model, BindingResult bindingResult) {
		System.out.println(ricetta.getId());
		this.ricettaRepository.deleteById(ricetta.getId());
		return "redirect:/ricetta";
	}
	
}
