package com.example.youtube_search_app;

import java.util.List;

public class YouTubeSearchResponse {
    public String nextPageToken;
    public PageInfo pageInfo;
    public List<Item> items;

    public static class PageInfo {
        public int totalResults;
        public int resultsPerPage;
    }
}
