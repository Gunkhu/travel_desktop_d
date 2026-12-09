/*
* File: TravelRepository.java
* Author: Csorba Péter
* Copyright: 2026, Csorba Péter
* Group: Szoft II/N
* Date: 2026-12-09
* Github: https://github.com/Gunkhu
* Licenc: MIT
*/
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
