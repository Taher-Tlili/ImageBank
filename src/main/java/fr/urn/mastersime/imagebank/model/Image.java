package fr.urn.mastersime.imagebank.model;

public class Image {
    private final String name;
    private final String url;

    public Image(String name, String url) {
        this.name = name;
        this.url = url;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }
}
