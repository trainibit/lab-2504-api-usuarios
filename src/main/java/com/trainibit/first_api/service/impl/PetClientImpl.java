package com.trainibit.first_api.service.impl;

import com.trainibit.first_api.client.PetClient;
import com.trainibit.first_api.response.external.PetResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;

@Service
public class PetClientImpl implements PetClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${petstore.swagger.io.pets}")
    private String CLIENT_PETS;

    @Override
    public PetResponse getPetById(int id) {
        String url = CLIENT_PETS+ "/" + id;
        HttpHeaders headers = new HttpHeaders();
        headers.setAccept(Collections.singletonList(MediaType.APPLICATION_JSON));
        headers.set("api_key", "special-key");
        HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);
        ResponseEntity<PetResponse> petResponse = restTemplate.exchange(url, HttpMethod.GET, entity, PetResponse.class);
        return petResponse.getBody();
    }
}
