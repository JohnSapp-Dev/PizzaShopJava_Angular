package com.JohnSapp.PizzaAngularApp.Serviceimpl;

import com.JohnSapp.PizzaAngularApp.POJO.User;
import com.JohnSapp.PizzaAngularApp.Service.UserService;
import com.JohnSapp.PizzaAngularApp.Utils.PizzaShopUtils;
import com.JohnSapp.PizzaAngularApp.constants.PizzaShopConstants;
import com.JohnSapp.PizzaAngularApp.dao.UserDao;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

@Slf4j
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserDao userDao;

    @Override
    public ResponseEntity<String> signUp(Map<String, String> requestMap) {
        log.info("Inside signUp {}", requestMap);
        try{
            if(validateSignUpMap(requestMap)) {
                User user = userDao.findByEmail(requestMap.get("email"));
                if(Objects.isNull(user)){
                    userDao.save(getUserFromMap(requestMap));
                    return PizzaShopUtils.getResponseMessage("Successfully Registered", HttpStatus.OK);
                }else{
                    return PizzaShopUtils.getResponseMessage("Email already exits.", HttpStatus.BAD_REQUEST);
                }
            }else {
                return PizzaShopUtils.getResponseMessage(PizzaShopConstants.INVALID_DATA, HttpStatus.BAD_REQUEST);

            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return PizzaShopUtils.getResponseMessage(PizzaShopConstants.SOMETHING_WENT_WRONG, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    private boolean validateSignUpMap(Map<String,String> requestMap){
      if(requestMap.containsKey("user_name") && requestMap.containsKey("contact_number")
                && requestMap.containsKey("email") && requestMap.containsKey("password")){
          return true;
      }else{
          return false;
      }
    }

    private User getUserFromMap(Map<String, String> requestMap){
        User user = new User();
        user.setUserName(requestMap.get("user_name"));
        user.setContactNumber(requestMap.get("contact_number"));
        user.setEmail(requestMap.get("email"));
        user.setPassword(requestMap.get("password"));
        user.setIsAdmin("false");
        user.setStatus("false");
        return user;
    }
}
