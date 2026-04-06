package com.crud.prova1.service;

import com.crud.prova1.entity.Produto;
import com.crud.prova1.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto  save(Produto produto){
        return produtoRepository.save(produto);
    }
    public List<Produto> findAll(){
        return produtoRepository.findAll();
    }
    public Produto findById(Long id){
        return produtoRepository.findById(id).get();
    }

    public void deleteById(Long id){
        produtoRepository.deleteById(id);
    }

}
