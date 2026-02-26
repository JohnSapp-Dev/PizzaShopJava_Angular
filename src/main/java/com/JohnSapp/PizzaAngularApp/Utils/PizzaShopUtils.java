package com.JohnSapp.PizzaAngularApp.Utils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class PizzaShopUtils {

    private PizzaShopUtils() {

    }

    public static ResponseEntity<String> getResponseMessage(String responseMessage, HttpStatus httpstatus) {
        return new ResponseEntity<String>("{\"message\": \""+responseMessage+"\"}", httpstatus);
    }
}
