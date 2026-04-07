package org.example.manager;

import org.example.entities.Post;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostManager {
    private Map<String, Post> postMap;

    private UserManager userManager;

    public PostManager(UserManager userManager){
        postMap=new HashMap<>();
        this.userManager=userManager;
    }

    public boolean post(String postId, String userId, String content, long timestamp) {
        if(postMap.containsKey(postId) || userManager.getUser(userId)==null){
            return false;
        }
        Post post=new Post(postId,userId,content,timestamp);
        postMap.put(postId,post);
        return true;
    }

    public boolean votePost(String userId, String postId, int voteType) {
        if(!postMap.containsKey(postId) || userManager.getUser(userId)==null){
            return false;
        }
        Post post = postMap.get(postId);
        return post.vote(userId,voteType);
    }

    public boolean isPostPresent(String postId){
        return postMap.containsKey(postId);
    }

    public boolean isUserPresent(String userId){
        return userManager.isUserPresent(userId);
    }

    public Post getPost(String postId){
        return postMap.get(postId);
    }

    public List<Post> getAllPosts(){
        List<Post> res=new ArrayList<>();
        for(Map.Entry<String,Post> me: postMap.entrySet()){
            res.add(me.getValue());
        }
        return res;
    }

}
