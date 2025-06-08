// lab-padroes-projeto-spring/src/main/java/com/dio/labpadroesprojetospring/service/ProdutoService.java
package com.dio.labpadroesprojetospring.service;

import java.util.Optional;

import com.dio.labpadroesprojetospring.model.Produto;

// Interface que define o contrato do serviço Produto
public interface ProdutoService {

    Iterable<Produto> buscarTodos();
    Optional<Produto> buscarPorId(Long id);
    Produto inserir(Produto produto);
    Produto atualizar(Long id, Produto produto);
    void deletar(Long id);
}