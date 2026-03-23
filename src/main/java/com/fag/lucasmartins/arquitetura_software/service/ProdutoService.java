package com.fag.lucasmartins.arquitetura_software.service;

import com.fag.lucasmartins.arquitetura_software.dto.ProdutoDTO;
import com.fag.lucasmartins.arquitetura_software.model.Produto;

import java.util.List;

public interface ProdutoService {
    Produto salvarProduto(ProdutoDTO produtoDTO);
    List<Produto> listarProdutos();
}