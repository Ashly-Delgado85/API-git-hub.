package com.mycompany.api.git.hub.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class User {

    private String login;
    private String name;
    private String bio;
    private String avatar_url;
    private int followers;
    private int following;
    private String location;    
    private String blog;       
    private String created_at;  

    public String getLogin() { return login; }
    public String getName() { return name; }
    public String getBio() { return bio; }
    public String getAvatar_url() { return avatar_url; }
    public int getFollowers() { return followers; }
    public int getFollowing() { return following; }
    public String getLocation() { return location; }
    public String getBlog() { return blog; }
    public String getCreated_at() { return created_at; }
}
