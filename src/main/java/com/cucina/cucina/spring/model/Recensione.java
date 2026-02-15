package com.cucina.cucina.spring.model;

import java.time.LocalDate;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;

@Entity
public class Recensione {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dataRecensione;
	private String testoRecensione;
	private int valutazione;
	private String autoreRecensione;
	@ManyToOne
	@JoinColumn(name = "ricetta_id")
	private Ricetta ricetta;
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	  public Ricetta getRicetta() {
	        return ricetta;
	    }

	    public void setRicetta(Ricetta ricetta) {
	        this.ricetta = ricetta;
	    }
	
	public void setDataRecensione(LocalDate dataRecensione) {
		this.dataRecensione = dataRecensione;
	}
	
	public LocalDate getDataRecensione() {
		return dataRecensione;
	}
	
	public void setTestoRecensione(String testoRecensione) {
		this.testoRecensione = testoRecensione;
	}
	
	public String getTestoRecensione() {
		return testoRecensione;
	}
	
	public void setValutazione(int valutazione) {
		this.valutazione = valutazione;
	}
	
	public int getValutazione() {
		return valutazione;
	}
	
	public void setAutoreRecensione(String autoreRecensione) {
		this.autoreRecensione = autoreRecensione;
	}
	
	public String getAutoreRecensione() {
		return autoreRecensione;
	}
}
