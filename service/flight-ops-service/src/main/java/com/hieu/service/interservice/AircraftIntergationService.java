package com.hieu.service.interservice;


import com.hieu.payload.response.AircraftResponse;
import com.hieu.payload.response.AirlineResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class AircraftIntergationService {

    private final RestTemplate restTemplate;


    public AircraftResponse getAircraftById(Long id){
        String url = "http://localhost:5002/api/aircrafts/" + id;

        return restTemplate.getForObject(url, AircraftResponse.class);
    }


}
