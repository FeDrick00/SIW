package com.cucina.cucina.spring.model;

import java.time.LocalDate;


import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;

@Entity
public class Ricetta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	private String titolo;
	private String descrizione;
	private String listaIngredienti;
	private String procedimento;
	private String tempoDiPreparazione;
	private String difficolta;
	private String autoreRicetta;
	private String categoria;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate dataInserimento;
	private String immagine;
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}
	
	public String getTitolo() {
		return titolo;
	}
	
	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}
	
	public String getDescrizione() {
		return descrizione;
	}
	
	public void setListaIngredienti(String listaIngredienti) {
		this.listaIngredienti = listaIngredienti;
	}
	
	public String getListaIngredienti() {
		return listaIngredienti;
	}
	
	public void setProcedimento(String procedimento) {
		this.procedimento = procedimento;
	}
	
	public String getProcedimento() {
		return procedimento;
	}
	
	public void setTempoDiPreparazione(String tempoDiPreparazione) {
		this.tempoDiPreparazione = tempoDiPreparazione;
	}
	
	public String getTempoDiPreparazione() {
		return tempoDiPreparazione;
	}
	
	public void setDifficolta(String difficolta) {
		this.difficolta = difficolta;
	}
	
	public String getDifficolta() {
		return difficolta;
	}
	
	public void setAutoreRicetta(String autoreRicetta) {
		this.autoreRicetta = autoreRicetta;
	}
	
	public String getAutoreRicetta() {
		return autoreRicetta;
	}
	
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	
	public String getCategoria() {
		return categoria;
	}
	
	public void setDataInserimento(LocalDate dataInserimento) {
		this.dataInserimento = dataInserimento;
	}
	
	public LocalDate getDataInserimento() {
		return dataInserimento;
	}
	
	public void setImmagine(String immagine) {
		this.immagine = immagine;
	}
	
	public String getImmagine() {
		return immagine;
	}
}
