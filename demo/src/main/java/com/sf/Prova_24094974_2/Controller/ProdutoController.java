package com.sf.Prova_24094974_2.Controller;

import com.sf.Prova_24094974_2.Model.ProdutoModel;
import com.sf.Prova_24094974_2.Service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequestMapping(path = "/produto")
@RestController
public class ProdutoController {
    @Autowired
    public ProdutoService produtoService;

    @PostMapping
    public ProdutoModel save(@RequestBody ProdutoModel produto) {
        return produtoService.save(produto);
    }

    @GetMapping
    public List<ProdutoModel> listar() {
        return produtoService.findAll();
    }
    @GetMapping("/{id}")
    public Optional<ProdutoModel> findByid(@PathVariable Long id){
        return produtoService.findByid(id);
    }
    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id){
        produtoService.delete(id);
    }
}
