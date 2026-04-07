package org.example.manager;

import org.example.entities.Comment;
import org.example.entities.Post;

import java.util.HashMap;
import java.util.Map;

public class CommentManager {
    private Map<String, Comment> commentMap;
    private PostManager postManager;

    public CommentManager(PostManager postManager){
        this.commentMap=new HashMap<>();
        this.postManager=postManager;
    }

    public boolean replyToPost(String commentId, String userId, String postId, String commentText, long timestamp) {
        if(commentMap.containsKey(commentId) || !postManager.isPostPresent(postId) || !postManager.isUserPresent(userId)){
            return false;
        }
        Post post=postManager.getPost(postId);
        post.setCountComments(post.getCountComments()+1);
        Comment comment=new Comment(commentId,postId,userId,commentText,timestamp);
        commentMap.put(commentId,comment);
        return true;
    }
}
