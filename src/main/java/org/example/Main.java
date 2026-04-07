package org.example;


public class Main {
    public static void main(String[] args) {
        SocialNetworkNewsFeed sn = new SocialNetworkNewsFeed();

        // Sign up users
        System.out.println(sn.signUp("x"));
        System.out.println(sn.signUp("y"));

        // Invalid post (user does not exist)
        System.out.println(sn.post("p20", "missing", "should fail", 1));

        // Valid post
        System.out.println(sn.post("p20", "x", "valid post", 100));

        // Duplicate postId
        System.out.println(sn.post("p20", "x", "duplicate postId", 200));

        // Comments
        System.out.println(sn.replyToPost("c200", "y", "p20", "first comment", 150));
        System.out.println(sn.replyToPost("c200", "y", "p20", "duplicate commentId", 160));
        System.out.println(sn.replyToPost("c201", "y", "missingPost", "should fail", 170));

        // Voting
        System.out.println(sn.votePost("x", "p20", +2)); // invalid voteType
        System.out.println(sn.votePost("x", "p20", +1)); // +1
        System.out.println(sn.votePost("x", "p20", +1)); // invalid (would become +2)
        System.out.println(sn.votePost("x", "p20", -1)); // 0
        System.out.println(sn.votePost("x", "p20", -1)); // -1
        System.out.println(sn.votePost("x", "p20", -1)); // invalid (would become -2)

        // News Feed checks
        System.out.println("\n--- Feed (missing user) ---");
        System.out.println(sn.showNewsFeed("missing", 10));

        System.out.println("\n--- Feed (limit 0) ---");
        System.out.println(sn.showNewsFeed("x", 0));

        System.out.println("\n--- Feed (valid viewer y) ---");
        for (String post : sn.showNewsFeed("y", 10)) {
            System.out.println(post);
        }
    }
}