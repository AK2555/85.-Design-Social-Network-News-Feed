package org.example.entities;

import java.util.HashSet;
import java.util.Set;

public class User {
    private final String userId;
    private Set<String> following;

    public User(String userId){
        this.userId=userId;
        following=new HashSet<>();
    }

    public String getUserId() {
        return userId;
    }

    public Set<String> getFollowing() {
        return following;
    }

    public void setFollowing(Set<String> following) {
        this.following = following;
    }

    public void addFollowing(String userId){
        following.add(userId);
    }
}
