package org.example.manager;

import org.example.entities.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class UserManager {
    private Map<String, User> userMap;

    public UserManager(){
        this.userMap=new HashMap<>();
    }

    public boolean signUp(String userId){
        if(userMap.containsKey(userId)){
            return false;
        }
        User user=new User(userId);
        userMap.put(userId,user);
        return true;
    }

    public boolean follow(String followerUserId, String followeeUserId){
        if(!userMap.containsKey(followeeUserId) || !userMap.containsKey(followerUserId) || followerUserId.equals(followeeUserId)){
            return false;
        }
        User follower=userMap.get(followerUserId);
        follower.addFollowing(followeeUserId);
        return true;
    }

    public User getUser(String userId){
        return userMap.get(userId);
    }

    public boolean isUserPresent(String userId){
        return userMap.containsKey(userId);
    }

}
