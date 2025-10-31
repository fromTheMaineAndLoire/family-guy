package com.falkenberg.family_guy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;

@RestController
@RequestMapping(path = "/api/v1")
public class ClientApplicationController {

    private final RestClient restClient;

    @Value("${grant_type}")
    private String grantType;

    @Value("${scope}")
    private String scope;

    @Value("${client_id}")
    private String clientId;

    @Value("${client_secret}")
    private String clientSecret;

    @Value("${authentification_server}")
    private String authentificationServer;

    @Autowired
    public ClientApplicationController(RestClient.Builder restClient){
        this.restClient=restClient.build();
    }


    @PostMapping(path = "/authentification")
    public String  authentification() throws URISyntaxException {

        URI uri = new URI(authentificationServer);

        MultiValueMap<String,String> multiValueMap = new LinkedMultiValueMap<>();
        multiValueMap.add ("grant_type", grantType);
        multiValueMap.add("scope",scope);
        multiValueMap.add("client_id",clientId);
        multiValueMap.add("client_secret",clientSecret);


        var response = restClient.post()
                .uri(uri)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .body(multiValueMap)
                .retrieve()
                .body(Map.class);


        return response.getOrDefault("access_token","").toString();
    }


}
