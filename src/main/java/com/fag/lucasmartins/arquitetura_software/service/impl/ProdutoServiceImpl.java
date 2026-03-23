package com.fag.lucasmartins.arquitetura_software.service.impl;

import com.fag.lucasmartins.arquitetura_software.dto.ProdutoDTO;
import com.fag.lucasmartins.arquitetura_software.model.Produto;
import com.fag.lucasmartins.arquitetura_software.repository.ProdutoRepository;
import com.fag.lucasmartins.arquitetura_software.service.ProdutoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;

    // Injeção de dependência via construtor (Recomendado pelo Spring)
    public ProdutoServiceImpl(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @Override
    public Produto salvarProduto(ProdutoDTO produtoDTO) {
        // A lógica de negócio e validações ocorrem na instanciação do Domínio Rico
        Produto novoProduto = new Produto(
                produtoDTO.getNome(),
                produtoDTO.getPreco(),
                produtoDTO.isPremium(),
                produtoDTO.getQuantidadeEstoque()
        );

        // A camada de serviço apenas orquestra a chamada para o banco
        return produtoRepository.save(novoProduto);
    }

    @Override
    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }
}