package com.studentanger.movies.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class VideoResponse {
    @SerializedName("id")
    private int id;

    @SerializedName("results")
    private List<Video> results;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Video> getResults() {
        return results;
    }

    public void setResults(List<Video> results) {
        this.results = results;
    }

    public static class Video {
        @SerializedName("id")
        private String id;

        @SerializedName("key")
        private String key;

        @SerializedName("name")
        private String name;

        @SerializedName("site")
        private String site;

        @SerializedName("type")
        private String type;

        @SerializedName("official")
        private boolean official;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSite() {
            return site;
        }

        public void setSite(String site) {
            this.site = site;
        }

        public String getType() {
            return type;
        }

        public void setType(String type) {
            this.type = type;
        }

        public boolean isOfficial() {
            return official;
        }

        public void setOfficial(boolean official) {
            this.official = official;
        }

        // Get YouTube video URL
        public String getYoutubeUrl() {
            if ("YouTube".equalsIgnoreCase(site) && key != null && !key.isEmpty()) {
                return "https://www.youtube.com/watch?v=" + key;
            }
            return null;
        }

        // Check if this is a trailer
        public boolean isTrailer() {
            return "Trailer".equalsIgnoreCase(type);
        }
    }
}

