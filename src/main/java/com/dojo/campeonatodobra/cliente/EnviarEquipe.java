package com.dojo.campeonatodobra.cliente;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EnviarEquipe {

    static final String ARENA = "https://qz489507-8080.brs.devtunnels.ms";

    public static void main(String[] args) throws Exception {
        String json = """
                {
                  "nome": "Os sem dobra",
                  "teamKey": "OS-sem-dobra",
                  "lutadores": [
                    {
                      "nome": "LUTADOR FOGO",
                      "elemento": "FOGO",
                      "habilidades": {
                        "FORCA": 100,
                        "VELOCIDADE": 85,
                        "STAMINA": 70,
                        "INTELIGENCIA": 60,
                        "DOMINIO_TECNICA": 50
                      },
                      "ordemCombate": ["FORCA", "VELOCIDADE", "STAMINA"]
                    },
                    {
                      "nome": "LUTADOR AGUA",
                      "elemento": "AGUA",
                      "habilidades": {
                        "FORCA": 50,
                        "VELOCIDADE": 60,
                        "STAMINA": 85,
                        "INTELIGENCIA": 100,
                        "DOMINIO_TECNICA": 70
                      },
                      "ordemCombate": ["INTELIGENCIA", "STAMINA", "DOMINIO_TECNICA"]
                    },
                    {
                      "nome": "LUTADOR TERRA",
                      "elemento": "TERRA",
                      "habilidades": {
                        "FORCA": 85,
                        "VELOCIDADE": 50,
                        "STAMINA": 100,
                        "INTELIGENCIA": 60,
                        "DOMINIO_TECNICA": 70
                      },
                      "ordemCombate": ["STAMINA", "FORCA", "DOMINIO_TECNICA"]
                    }
                  ]
                }
                """;

        HttpRequest req = HttpRequest.newBuilder(URI.create(ARENA + "/api/equipes"))
                .header("Content-Type", "application/json")
                .header("X-Team-Key", "OS-sem-dobra")
                .header("X-Tunnel-Skip-AntiPhishing-Page", "true")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> resp = HttpClient.newHttpClient()
                .send(req, HttpResponse.BodyHandlers.ofString());
        System.out.println(resp.statusCode() + " " + resp.body());
    }
}
