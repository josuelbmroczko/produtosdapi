package com.meudominio.produtosdapi.controller;

import com.meudominio.produtosdapi.model.Produto;
import com.meudominio.produtosdapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;///PROPRIEDADE QUE TRAZ DA INTERFACE REPOSITORY
    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;       ////ESSAS 3 LINHAS É O CONSTRUTOR PARA UAR NO MAPPING
    }

    @PostMapping
    public Produto salvar(@RequestBody Produto produto){
        System.out.println("´Produto recebido" + produto);

        var id = UUID.randomUUID().toString();///AQUI VOU GERAR UM ID ALEATORIO
        produto.setId(id);///AQUI EU VOU CHAMAR O ID DE PRODUTOS E PASSAR O ID ALEATORIO DA LINHA DE CIMA

        produtoRepository.save(produto);
        return produto;
    }

    @GetMapping("/{id}")  /// esse id vem do @PathVariable("id") que recebe o id
    public Produto obterPorId(@PathVariable("id") String id){
        return produtoRepository.findById(id).orElse(null);///SE TIVER PRESENTE RETORNA O ID SE NAO RETORNA NULO
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable("id") String id){
        produtoRepository.deleteById(id);
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable("id") String id,@RequestBody Produto produto){
        produto.setId(id);
        produtoRepository.save(produto);
    }

    @GetMapping   /// VAI BUSCAR APENAS O NOME DO PRODUTO
    public List<Produto> buscar(@RequestParam("nome") String nome){
         return produtoRepository.findByNome(nome);
    }
}
