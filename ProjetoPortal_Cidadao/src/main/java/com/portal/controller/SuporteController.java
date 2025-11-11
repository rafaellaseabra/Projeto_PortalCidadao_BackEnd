package com.portal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.portal.entity.Suporte;
import com.portal.service.SuporteService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Módulo Controle de Suportes -", description = "API DE SUPORTES")
@RestController
@RequestMapping("/suporte")
public class SuporteController {
	
private final SuporteService suporteService;
	
	@Autowired
	public SuporteController(SuporteService suporteService) {
		this.suporteService = suporteService;
	}
	
	@Operation(summary = "Localizar suporte por ID")
	@GetMapping("/{id}")
	public ResponseEntity<Suporte> buscaQuartSuporteControlId(@PathVariable Long id) {
		Suporte suporte = suporteService.getSuporteById(id);
		if(suporte != null) {
			return ResponseEntity.ok(suporte);
		}else {
			return ResponseEntity.notFound().build();
		}
	}

	@Operation (summary = "Visualizar todos os  suportes")
	@GetMapping
	public ResponseEntity<List<Suporte>> buscaTodosSuporteControl(){
		List <Suporte> Suporte = suporteService.getAllSuporte();
		return ResponseEntity.ok(Suporte);
	}
	
	@Operation(summary = "Inserir um novo suporte")
	@PostMapping
	public ResponseEntity<Suporte> salvarSuporteControl(@RequestBody @Valid Suporte suporte){
		Suporte salvarSuporte = suporteService.salvarSuporte(suporte);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvarSuporte);
		}
	
	
	@Operation(summary = "Alterar suporte por ID")
	@PutMapping("/{id}")
	public ResponseEntity<Suporte> alterarSuporteControl(@PathVariable Long id, @RequestBody Suporte suporte) {
		Suporte alteraSuporte = suporteService.updateSuporte(id, suporte);
		if (alteraSuporte != null) {
			return ResponseEntity.ok(suporte);
		}else {
			return ResponseEntity.notFound().build();
		
	}
}
	@Operation(summary = "Excluir suporte por ID")
	@DeleteMapping("/{id}")
	public ResponseEntity<Suporte> apagaSuporteControl(@PathVariable Long id) {
		boolean apagar = suporteService.deleteSuporte(id);
		if(apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.notFound().build();
		}
	}
}
	


