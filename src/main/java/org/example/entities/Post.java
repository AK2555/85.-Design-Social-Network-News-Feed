package org.example.entities;

import java.util.HashMap;
import java.util.Map;

public class Post {
    private String postId;
    private String userId;
    private String content;
    private long timestamp;
    private int upvote;
    private int downvote;
    private int countComments;
    // <userId, (-1,0,1)>
    private Map<String,Integer> userVotes;

    public Post(String postId, String userId, String content, long timestamp) {
        this.postId = postId;
        this.userId = userId;
        this.content = content;
        this.timestamp = timestamp;
        upvote=0;
        downvote=0;
        countComments=0;
        userVotes=new HashMap<>();
    }

    public boolean vote(String userId,int voteType){

        if(voteType<-1 || voteType==0 || voteType >1){
            return false;
        }

        int prev=userVotes.getOrDefault(userId,0);
        int finalVote=prev+voteType;
        if(finalVote<-1 || finalVote>1){
            return false;
        }

        if(voteType==1){
           // upvote+=voteType;
           // userVotes.put(userId,userVotes.getOrDefault(userId,0)+voteType);

//            if(finalVote==0){
//                downvote--;
//            }
//            if(finalVote==1){
                upvote++;
          //  }
            userVotes.put(userId,finalVote);

        } // voteType = -1
        else{
//            if(finalVote==0){
//                upvote--;
//            }
           // if(finalVote==-1){
                downvote++;
          //  }
            userVotes.put(userId,finalVote);
        }
        return true;
    }

    public String getPostId() {
        return postId;
    }

    public void setPostId(String postId) {
        this.postId = postId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public int getUpvote() {
        return upvote;
    }

    public void setUpvote(int upvote) {
        this.upvote = upvote;
    }

    public int getDownvote() {
        return downvote;
    }

    public void setDownvote(int downvote) {
        this.downvote = downvote;
    }

    public int getCountComments() {
        return countComments;
    }

    public void setCountComments(int countComments) {
        this.countComments = countComments;
    }
}
