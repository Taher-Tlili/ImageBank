package fr.urn.mastersime.imagebank.service;

import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import fr.urn.mastersime.imagebank.model.Image;
import fr.urn.mastersime.imagebank.model.ImageBank;
import fr.urn.mastersime.imagebank.model.ImageCategory;

@ApplicationScoped
public class GalleryService {

    @Inject
    private ImageBank imageBank;

    public List<ImageCategory> getCategories() {
        return imageBank.getCategories();
    }

    public List<Image> getRandomImages(int number) {
        return imageBank.getRandomImages(number);
    }

    public List<Image> getRandomImages(String categoryName, int number) {
        return imageBank.getRandomImages(categoryName, number);
    }
}
