package news;

public class Article {
    private String title;
    private String author;
    private String category;

    private Article(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.category = builder.category;
    }

    public String getTitle() {
        return title;
    }

    // Builder Inner Class
    public static class Builder {
        private String title;
        private String author;
        private String category;

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setAuthor(String author) {
            this.author = author;
            return this;
        }

        public Builder setCategory(String category) {
            this.category = category;
            return this;
        }

        public Article build() {
            return new Article(this);
        }
    }
}
