package com.hieu.service.interservice;

import com.hieu.payload.response.AirlineResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class AirlineIntergationService {
    private final RestTemplate restTemplate;


    public AirlineResponse getAirlineById(Long id){
        String url = "http://localhost:5002/api/airlines/" + id;

        return restTemplate.getForObject(url, AirlineResponse.class);
    }
}
