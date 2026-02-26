package org.serveRest.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductRequest {
    private String nome;
    private String preco;
    private String descricao;
    private String quantidade;
}
