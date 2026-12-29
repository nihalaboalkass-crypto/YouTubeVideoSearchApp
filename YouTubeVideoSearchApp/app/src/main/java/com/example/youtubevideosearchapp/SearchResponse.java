
package com.example.youtubevideosearchapp;

import java.util.List;

public class SearchResponse {

    public List<Item> items;

    public static class Item {

        public VideoId id;
        public Snippet snippet;
    }

    public static class VideoId {

        public String videoId;
    }

    public static class Snippet {

        public String title;
        public String description;
        public String publishedAt;
        public String channelTitle;
        public Thumbnails thumbnails;
    }

    public static class Thumbnails {

        public Thumbnail medium;
    }

    public static class Thumbnail {

        public String url;
    }
}
