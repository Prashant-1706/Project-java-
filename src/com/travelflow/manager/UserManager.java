package com.travelflow.manager;

import com.travelflow.model.User;

public class UserManager {

    public User users[] = new User[20];
    public int count = 0;

    public void addUser(User u){
        users[count++] = u;
    }
}