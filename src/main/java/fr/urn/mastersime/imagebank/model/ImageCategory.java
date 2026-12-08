package fr.urn.mastersime.imagebank.model;

import java.util.ArrayList;
import java.util.List;

public class ImageCategory {

    private String name;
    private List<Image> images;

    public ImageCategory(String name) {
        this.name = name;
        this.images = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public List<Image> getImages() {
        return images;
    }

    public void addImage(Image image) {
        images.add(image);
    }
}
