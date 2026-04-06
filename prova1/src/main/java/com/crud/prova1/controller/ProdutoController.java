package com.crud.prova1.controller;


import com.crud.prova1.entity.Produto;
import com.crud.prova1.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public Produto save(@RequestBody Produto produto){
        return ResponseEntity.status(201).body(produtoService.save(produto)).getBody();
    }
    @GetMapping
    public List<Produto> findAll(){
        return ResponseEntity.status(200).body(produtoService.findAll()).getBody();
    }
    @GetMapping ("/{id}")
    public Produto findById(@PathVariable Long id){
        return ResponseEntity.status(200).body(produtoService.findById(id)).getBody();
    }
    @DeleteMapping ("/{id}")
    public void deleteById(@PathVariable Long id){
        produtoService.deleteById(id);
    }

}
