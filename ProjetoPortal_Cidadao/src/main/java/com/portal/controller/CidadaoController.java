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

import com.portal.entity.Cidadao;
import com.portal.service.CidadaoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = "Módulo Controle de Cidadaos -", description = "API DE CIDADAOS")
@RestController
@RequestMapping("/cidadao")
public class CidadaoController {
	
private final CidadaoService cidadaoService;
	
	@Autowired
	public CidadaoController(CidadaoService cidadaoService) {
		this.cidadaoService = cidadaoService;
	}
	
	@Operation(summary = "Localizar cidadão por ID")
	@GetMapping("/{id}")
	public ResponseEntity<Cidadao> buscaCidadaoControlId(@PathVariable Long id) {
		Cidadao cidadao = cidadaoService.getCidadaoById(id);
		if(cidadao != null) {
			return ResponseEntity.ok(cidadao);
		}else {
			return ResponseEntity.notFound().build();
		}
	}

	@Operation (summary = "Visualizar todos os  cidadãos")
	@GetMapping
	public ResponseEntity<List<Cidadao>> buscaTodosCidadaoControl(){
		List <Cidadao> Cidadao = cidadaoService.getAllCidadao();
		return ResponseEntity.ok(Cidadao);
	}
	@Operation(summary = "Inserir um novo cidadão")
	@PostMapping
	public ResponseEntity<Cidadao> salvarCidadaoControl(@RequestBody @Valid Cidadao cidadao){
		Cidadao CidadaoQuarto = cidadaoService.salvarCidadao(cidadao);
		return ResponseEntity.status(HttpStatus.CREATED).body(CidadaoQuarto);
		}
	
	@Operation(summary = "Alterar cidadão por ID")
	@PutMapping("/{id}")
	public ResponseEntity<Cidadao> alterarCidadaoControl(@PathVariable Long id, @RequestBody Cidadao cidadao) {
		Cidadao alteraCidadao = cidadaoService.updateCidadao(id, cidadao);
		if (alteraCidadao != null) {
			return ResponseEntity.ok(cidadao);
		}else {
			return ResponseEntity.notFound().build();
		
	}
}
	@Operation(summary = "Excluir cidadão por ID")
	@DeleteMapping("/{id}")
	public ResponseEntity<Cidadao> apagaVCidadaoControl(@PathVariable Long id) {
		boolean apagar = cidadaoService.deleteCidadao(id);
		if(apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.notFound().build();
		}
	}
}
	


