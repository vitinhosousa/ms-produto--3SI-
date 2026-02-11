package com.github.vitinhosousa.ms.produto.controller;

import com.github.vitinhosousa.ms.produto.dto.ProdutoInputDTO;
import com.github.vitinhosousa.ms.produto.dto.ProdutoResponseDTO;
import com.github.vitinhosousa.ms.produto.entities.Produto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController // define
@RequestMapping("/produtos") // mapenado a requisição

public class ProdutoController {

    @GetMapping // sempre colocar para encontrar o recurso
    public ResponseEntity<ProdutoResponseDTO> createProduto(
        @RequestBody ProdutoInputDTO inputDTO) {
        ProdutoResponseDTO dto = new ProdutoResponseDTO(1L, inputDTO.getValor(), inputDTO.getDescricao(), inputDTO.getNome());

        return ResponseEntity.created(null).body(dto);
    }

}

//  List <Produto> produtos = new ArrayList<>();
//
//        produtos.add(new Produto(1L,"Smart TV","Smart TV LG 50 polegadas ", 2285.0));
//        produtos.add(new Produto(2L,"Mouse ","Mouse Gamer sem fio ", 300.0));
//        produtos.add(new Produto(3L,"Monitor","Monitor 320hz 25 polegadas", 1590.0));