package org.serveRest.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
//notacao para ignorar chaves nao reconhecidas
public class LoginResponse {
    private String email;
    private String password;
    private String authorization;

}
