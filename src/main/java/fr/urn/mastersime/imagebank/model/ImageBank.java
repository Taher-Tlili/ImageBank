package fr.urn.mastersime.imagebank.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImageBank {

    private List<ImageCategory> categories;

    public ImageBank() {
        this.categories = new ArrayList<>();
    }

    // Gestion des catégories d'images
    public List<ImageCategory> getCategories() {
        return categories;
    }

    public void addCategory(ImageCategory category) {
        categories.add(category);
    }

    public ImageCategory getCategory(String categoryName) {
        for (ImageCategory category : categories) {
            if (category.getName().equals(categoryName)) {
                return category;
            }
        }

        return null;
    }

    // Sélection aléatoire des images
    public List<Image> getRandomImages(int number) {
        List<Image> allImages = new ArrayList<>();

        for (ImageCategory category : categories) {
            allImages.addAll(category.getImages());
        }

        return selectRandomImages(allImages, number);
    }

    public List<Image> getRandomImages(String categoryName, int number) {
        ImageCategory category = getCategory(categoryName);

        if (category == null) {
            return new ArrayList<>();
        }

        return selectRandomImages(category.getImages(), number);
    }

    private List<Image> selectRandomImages(List<Image> images, int number) {
        List<Image> shuffledImages = new ArrayList<>(images);

        Collections.shuffle(shuffledImages);

        int resultSize = Math.min(number, shuffledImages.size());

        if (resultSize <= 0) {
            return new ArrayList<>();
        }

        return new ArrayList<>(shuffledImages.subList(0, resultSize));
    }
}
