package com.example.instagram.POJO;

import java.util.List;

public class ExploreResponse {

    private Data data;

    public Data getData() {
        return data;
    }

    public static class Data {
        private List<ExploreItem> items;

        public List<ExploreItem> getItems() {
            return items;
        }
    }

    public static class ExploreItem {
        private String id;
        private ImageVersions image_versions2;

        public String getId() {
            return id;
        }

        public ImageVersions getImage_versions2() {
            return image_versions2;
        }
    }

    public static class ImageVersions {
        private List<Candidate> candidates;

        public List<Candidate> getCandidates() {
            return candidates;
        }
    }

    public static class Candidate {
        private String url;
        private int width;
        private int height;

        public String getUrl() {
            return url;
        }

        public int getWidth() {
            return width;
        }

        public int getHeight() {
            return height;
        }
    }
}
