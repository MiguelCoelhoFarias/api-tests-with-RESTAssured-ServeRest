package org.serveRest.utils;
import io.github.cdimascio.dotenv.Dotenv;
import lombok.Data;

@Data
public class DataEnv {
    Dotenv dotenv = Dotenv.load();
    private String  dotEnvEmail = dotenv.get("EMAIL");
    private String  dotEnvPassword = dotenv.get("PASSWORD");
}
