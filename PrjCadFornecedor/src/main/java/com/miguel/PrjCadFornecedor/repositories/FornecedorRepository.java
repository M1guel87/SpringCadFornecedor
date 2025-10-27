package com.miguel.PrjCadFornecedor.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miguel.PrjCadFornecedor.entities.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
}
