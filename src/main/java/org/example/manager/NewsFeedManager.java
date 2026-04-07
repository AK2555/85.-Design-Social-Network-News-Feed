package org.example.manager;

import org.example.comparator.FeedComparator;
import org.example.entities.Post;
import org.example.entities.User;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class NewsFeedManager {
   private final PostManager postManager;
   public NewsFeedManager(PostManager postManager){
       this.postManager=postManager;
   }

    public List<String> showNewsFeed(User user, int limit) {
        List<Post> posts=postManager.getAllPosts();
        Collections.sort(posts,new FeedComparator(user));
        List<String> res=new ArrayList<>();
        int len=Math.min(posts.size(),limit);
        for(int i=0;i<len;i++){
            Post post=posts.get(i);
            String str= "postId="+post.getPostId()+" | "+"user="+post.getUserId()+" | score="+(post.getUpvote()-post.getDownvote())+" (up="+post.getUpvote()+", down="+post.getDownvote()+") | comments="+post.getCountComments()+" | time="+post.getTimestamp()+" | text="+post.getContent();
            res.add(str);
        }
        return res;
    }

}
