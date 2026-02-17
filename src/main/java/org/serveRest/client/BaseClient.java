package org.serveRest.client;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;


public abstract class BaseClient {

    final String BASE_URI = "http://localhost:3000";

    public RequestSpecification set() {
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setContentType(ContentType.JSON)
                .setConfig(RestAssured.config().logConfig(
                        LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails()
                )).build();
    }
    /*
    * aqui to montando uma estrutura base de conexao, chamada baseClient
    * estou setando as configs base de conexao passando minha base uri para contectar com o container docker local
    * alterando as configuracoes para o restAssure e passando config de log quando o teste falhar!
    *  */


}
