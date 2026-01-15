package it.unicam.cs.mpgc.jtime125218.jtimeCore.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    public User() {}

    public User(String name, String email,  String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

}
