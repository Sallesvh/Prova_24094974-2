package com.sf.Prova_24094974_2.Service;

import com.sf.Prova_24094974_2.Model.ProdutoModel;
import com.sf.Prova_24094974_2.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel save(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }
    public List<ProdutoModel> findAll() {
        return produtoRepository.findAll();
    }
    public Optional <ProdutoModel> findByid(Long id){
        return produtoRepository.findById(id);
    }
    public void delete (long id){
        produtoRepository.deleteById(id);
    }
}