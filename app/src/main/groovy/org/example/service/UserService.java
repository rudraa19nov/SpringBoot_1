package org.example.service;
import org.example.bean.UserConfig;

public class UserService {
    UserConfig userConfig;//pass krnge through IOC container

    public UserService(UserConfig userConfig){
        this.userConfig= userConfig;//jb bhi koi userService bnna chega to mai usee kh rha ki muje uonfig do ar phr use global use kr pau
    }

}
