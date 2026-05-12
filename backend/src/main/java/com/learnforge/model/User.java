package com.learnforge.model;

public class User {
    private Long id;
    private String name;
    private String email;
    private String passwordHash;
    private String role;   // STUDENT | ADMIN
    private String provider; // email | google

    public Long getId(){return id;}public void setId(Long id){this.id=id;}
    public String getName(){return name;}public void setName(String n){this.name=n;}
    public String getEmail(){return email;}public void setEmail(String e){this.email=e;}
    public String getPasswordHash(){return passwordHash;}public void setPasswordHash(String p){this.passwordHash=p;}
    public String getRole(){return role;}public void setRole(String r){this.role=r;}
    public String getProvider(){return provider;}public void setProvider(String p){this.provider=p;}
}
