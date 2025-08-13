package com.example.youtube_search_app;

public class Item {
    public String kind;
    public Id id;
    public Snippet snippet;

    public static class Id {
        public String kind;
        public String videoId;
    }
}
