package config;

import io.restassured.RestAssured;
import java.util.Map;

public class BaseConfig {

    public static final String BASE_URL = "https://sicredi-desafio-qe.readme.io";
    public static final Map<String, String> DEFAULT_HEADERS = Map.of(
            "Content-Type", "application/json"
    );

    private BaseConfig() {} // impede instância

    public static void setup() {
        RestAssured.baseURI = BASE_URL;
    }
}