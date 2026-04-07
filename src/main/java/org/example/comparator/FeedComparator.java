package org.example.comparator;

import org.example.entities.Post;
import org.example.entities.User;

import java.util.Comparator;

public class FeedComparator implements Comparator<Post> {

    private final User viewer;

    public FeedComparator(User viewer){
        this.viewer=viewer;
    }

    @Override
    public int compare(Post a, Post b) {
       boolean aFollowed= viewer.getFollowing().contains(a.getUserId());
       boolean bFollowed= viewer.getFollowing().contains(b.getUserId());

      if(aFollowed != bFollowed){
          return aFollowed? -1: 1;
      }

      int scoreA= a.getUpvote()-a.getDownvote();
      int scoreB= b.getUpvote()-b.getDownvote();
      if(scoreA!=scoreB){
          return (scoreA>scoreB)?-1:1;
      }

      int commentCntA=a.getCountComments();
      int commentCntB=b.getCountComments();

      if(commentCntA != commentCntB){
          return (commentCntA>commentCntB)?-1:1;
      }

      long timestampA=a.getTimestamp();
      long timestampB=b.getTimestamp();

      if(timestampA!=timestampB){
          return (timestampA>timestampB)?-1:1;
      }

      return a.getPostId().compareTo(b.getPostId());
    }
}
