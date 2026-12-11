package org.example.mp_webgamestore.service;

import org.springframework.stereotype.Service;

@Service
public class ItemService {
    public int discount(int price){
        return (int) (price-(price*0.2));
    }
}
