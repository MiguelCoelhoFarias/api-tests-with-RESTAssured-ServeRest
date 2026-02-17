package org.serveRest.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {

    private String email;
    private String password;
}


/*
* porque estou fazendo isso:
* essa classe serve para o que vou enviar na requisicao como objeto.
* foi visto que na requisicao de login é necessário email e senha
* entao foi criada uma classe para um objeto loginRequest
* */
