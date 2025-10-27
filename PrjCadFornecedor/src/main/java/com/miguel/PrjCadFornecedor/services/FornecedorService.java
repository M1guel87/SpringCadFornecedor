package com.miguel.PrjCadFornecedor.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.miguel.PrjCadFornecedor.entities.Fornecedor;
import com.miguel.PrjCadFornecedor.repositories.FornecedorRepository;

@Service
public class FornecedorService {
	
	private final FornecedorRepository fornecedorRepository;
	
	public FornecedorService(FornecedorRepository fornecedorRepository) {
		this.fornecedorRepository = fornecedorRepository;
	}
	
		public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
			return fornecedorRepository.save(fornecedor);
		}
		
		public Fornecedor getFornecedorById(Long id) {
			return fornecedorRepository.findById(id).orElse(null);
		}
		
		public List<Fornecedor> getAllFornecedor() {
			return fornecedorRepository.findAll();
		}
		
		public void deletarFornecedor(Long id) {
			fornecedorRepository.deleteById(id);
		}
		
		public Fornecedor updateFornecedor(Long id, Fornecedor fornecedorAtualizado) {
			Optional<Fornecedor> fornecedorOptional = fornecedorRepository.findById(id);
			if (fornecedorOptional.isPresent()) {
				Fornecedor fornecedor = fornecedorOptional.get();
				fornecedor.setCnpj(fornecedorAtualizado.getCnpj());
				fornecedor.setEmail(fornecedorAtualizado.getEmail());
				fornecedor.setEndereco(fornecedorAtualizado.getEndereco());
				fornecedor.setFone(fornecedorAtualizado.getFone());
				fornecedor.setInscricaoEstadual(fornecedorAtualizado.getInscricaoEstadual());
				fornecedor.setNomeFantasia(fornecedorAtualizado.getNomeFantasia());
				fornecedor.setRazaoSocial(fornecedorAtualizado.getRazaoSocial());
				
				return fornecedorRepository.save(fornecedor);
				
			} else {
				return null;
			}
		}
}
