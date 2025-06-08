// lab-padroes-projeto-spring/src/main/java/com/dio/labpadroesprojetospring/service/impl/ProdutoServiceImpl.java
package com.dio.labpadroesprojetospring.service.impl;

import com.dio.labpadroesprojetospring.model.Produto;
import com.dio.labpadroesprojetospring.repository.ProdutoRepository;
import com.dio.labpadroesprojetospring.service.ProdutoService;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;

    // Remova o @Autowired daqui:
    // @Autowired
    public ProdutoServiceImpl(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Override
    public Iterable<Produto> buscarTodos() {
        return produtoRepository.findAll();
    }

    @Override
    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }

    @Override
    public Produto inserir(Produto produto) {
        // Lógica de negócio adicional pode vir aqui, ex: validações
        return produtoRepository.save(produto);
    }

    @Override
    public Produto atualizar(Long id, Produto produto) {
        // Busca o produto pelo ID
        Optional<Produto> produtoDb = produtoRepository.findById(id);
        if (produtoDb.isPresent()) {
            Produto produtoExistente = produtoDb.get();
            produtoExistente.setNome(produto.getNome());
            produtoExistente.setPreco(produto.getPreco());
            // Lógica de negócio adicional
            return produtoRepository.save(produtoExistente);
        }
        // Poderia lançar uma exceção mais específica
        return null;
    }

    @Override
    public void deletar(Long id) {
        produtoRepository.deleteById(id);
    }
}