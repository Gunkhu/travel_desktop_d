package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class TravelRepository implements Repository{

    String url = "http://localhost:8000/api/destinations";

    @Override
    public List<Travel> findAll() {
        ResClient client = new ResClient();
        String json = client.get(url);
        TravelResponse response = ResConvert.toObject(json, TravelResponse.class);
        if(response.success){
            return response.data;
        }
        return new ArrayList<>();
    }
    
}
