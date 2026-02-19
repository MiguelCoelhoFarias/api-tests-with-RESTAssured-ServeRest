package org.serveRest.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
//notacao para ignorar chaves nao reconhecidas
public class UserResponse {
    private String nome;
    private String email;
    private String password;
    private String administrador;
    @JsonProperty("_id")
    private String idUser;
}
