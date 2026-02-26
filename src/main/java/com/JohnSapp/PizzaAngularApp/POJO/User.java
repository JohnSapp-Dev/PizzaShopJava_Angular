package com.JohnSapp.PizzaAngularApp.POJO;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import java.io.Serializable;

@NamedQuery(
        name = "User.findByEmail",
        query = "select u from User u where u.email=:email")


@Data // creates boiler plate getter and setter methods
@Entity
@DynamicInsert
@DynamicUpdate
@Table(name="users") // creates "users" table in MySQL DB
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "contact_number")
    private String contactNumber;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "status")
    private String status;

    @Column(name = "is_admin")
    private String isAdmin;

}


