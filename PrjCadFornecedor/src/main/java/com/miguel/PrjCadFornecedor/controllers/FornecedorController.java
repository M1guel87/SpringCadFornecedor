package com.miguel.PrjCadFornecedor.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.miguel.PrjCadFornecedor.entities.Fornecedor;
import com.miguel.PrjCadFornecedor.services.FornecedorService;

@RestController
@RequestMapping("/fornecedor")
public class FornecedorController {
	
	private final FornecedorService fornecedorService;
	
	public FornecedorController(FornecedorService fornecedorService) {
		this.fornecedorService = fornecedorService;
	}
	
	@PostMapping
	public Fornecedor criarFornecedor(@RequestBody Fornecedor fornecedor) {
		return fornecedorService.salvarFornecedor(fornecedor);
	}
	
	@GetMapping("/{id}") 
	public Fornecedor buscarFornecedorPorId(@PathVariable Long id) {
		return fornecedorService.getFornecedorById(id);
	}
	
	@GetMapping
	public List<Fornecedor> buscarFornecedorPorId() {
		return fornecedorService.getAllFornecedor();
	}
	
	@DeleteMapping("/{id}")
	public void deletarFornecedor(@PathVariable Long id) {
		fornecedorService.deletarFornecedor(id);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Fornecedor> atualizaFornecedor(@PathVariable Long id, @RequestBody Fornecedor fornecedor) {
		Fornecedor atualizado = fornecedorService.updateFornecedor(id, fornecedor);
		if (atualizado != null) {
			return ResponseEntity.ok(atualizado);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
