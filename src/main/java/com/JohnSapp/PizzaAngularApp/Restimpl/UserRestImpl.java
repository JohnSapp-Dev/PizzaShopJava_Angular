package com.JohnSapp.PizzaAngularApp.Restimpl;

import com.JohnSapp.PizzaAngularApp.Rest.UserRest;
import com.JohnSapp.PizzaAngularApp.Service.UserService;
import com.JohnSapp.PizzaAngularApp.Utils.PizzaShopUtils;
import com.JohnSapp.PizzaAngularApp.constants.PizzaShopConstants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserRestImpl implements UserRest {

    @Autowired
    UserService userService;

    @Override
    public ResponseEntity<String> signUp(Map<String, String> requestMap){

        try{

            return userService.signUp(requestMap);

        }catch(Exception e){
            e.printStackTrace();
        }
        return PizzaShopUtils.getResponseMessage(PizzaShopConstants.SOMETHING_WENT_WRONG,HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> login(Map<String, String> requestMap){

        try{

            return userService.login(requestMap);

        }catch(Exception e){
            e.printStackTrace();
        }
        return PizzaShopUtils.getResponseMessage(PizzaShopConstants.SOMETHING_WENT_WRONG,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
