package com.example.youtube_search_app;

public class Snippet {
    public String publishedAt;
    public String channelId;
    public String title;
    public String description;
    public Thumbnails thumbnails;
    public String channelTitle;
    public String liveBroadcastContent;

    public static class Thumbnails {
        public Thumbnail defaultThumbnail;
        public Thumbnail medium;
        public Thumbnail high;
    }

    public static class Thumbnail {
        public String url;
        public int width;
        public int height;
    }
}
