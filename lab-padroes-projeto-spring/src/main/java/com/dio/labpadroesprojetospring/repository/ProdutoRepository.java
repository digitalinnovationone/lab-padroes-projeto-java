// lab-padroes-projeto-spring/src/main/java/com/dio/labpadroesprojetospring/repository/ProdutoRepository.java
package com.dio.labpadroesprojetospring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dio.labpadroesprojetospring.model.Produto;

@Repository // Indica que esta interface é um componente de acesso a dados
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    // O JpaRepository já fornece métodos CRUD básicos (findById, save, findAll, deleteById, etc.)
}