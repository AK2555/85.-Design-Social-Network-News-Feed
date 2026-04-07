package org.example;

import org.example.entities.User;
import org.example.manager.CommentManager;
import org.example.manager.NewsFeedManager;
import org.example.manager.PostManager;
import org.example.manager.UserManager;

import java.util.ArrayList;
import java.util.List;

public class SocialNetworkNewsFeed {
    private UserManager userManager;
    private PostManager postManager;
    private NewsFeedManager newsFeedManager;
    private CommentManager commentManager;

    public SocialNetworkNewsFeed(){
        this.userManager=new UserManager();
        this.postManager=new PostManager(userManager);
        this.newsFeedManager=new NewsFeedManager(postManager);
        this.commentManager=new CommentManager(postManager);
    }

    public boolean signUp(String userId) {
       return userManager.signUp(userId);
    }

    public boolean follow(String followerUserId, String followeeUserId) {
        return userManager.follow(followerUserId,followeeUserId);
    }

    public boolean post(String postId, String userId, String content, long timestampMillis) {
        return postManager.post(postId,userId,content,timestampMillis);
    }

    public boolean replyToPost(String commentId, String userId, String postId, String commentText, long timestampMillis) {
        return commentManager.replyToPost(commentId,userId,postId,commentText,timestampMillis);
    }

    public boolean votePost(String userId, String postId, int voteType) {
        return postManager.votePost(userId,postId,voteType);
    }

    public List<String> showNewsFeed(String viewerUserId, int limit) {
        User user=userManager.getUser(viewerUserId);
        if(user==null){
            return new ArrayList<>();
        }
        return newsFeedManager.showNewsFeed(user,limit);
    }

}
