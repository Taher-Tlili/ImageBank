
package fr.urn.mastersime.imagebank.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImageBank {

    private List<ImageCategory> categories;

    public ImageBank() {
        this.categories = new ArrayList<>();
    }

    // Ajoute une catégorie à la banque d'images
    public void addCategory(ImageCategory category) {
        categories.add(category);
    }

    // Recherche une catégorie à partir de son nom
    public ImageCategory getCategory(String name) {
        for (ImageCategory category : categories) {
            if (category.getName().equalsIgnoreCase(name)) {
                return category;
            }
        }
        return null;
    }

    // Récupère 50 images aléatoires parmi toutes les catégories
    public List<Image> getRandomImages() {

        List<Image> allImages = new ArrayList<>();
        for (ImageCategory category : categories) {
            allImages.addAll(category.getImages());
        }
        Collections.shuffle(allImages);
        int number = Math.min(50, allImages.size());

        return new ArrayList<>(allImages.subList(0, number));
    }

    // Récupère n images aléatoires dans une catégorie précise
    public List<Image> getRandomImages(String categoryName, int number) {

        ImageCategory selectedCategory = null;
        for (ImageCategory category : categories) {
            if (category.getName().equalsIgnoreCase(categoryName)) {
                selectedCategory = category;
                break;
            }
        }

        if (selectedCategory == null || number <= 0) {
            return new ArrayList<>();
        }

        List<Image> images = new ArrayList<>(selectedCategory.getImages());
        Collections.shuffle(images);
        int limit = Math.min(number, images.size());

        return new ArrayList<>(images.subList(0, limit));
    }
}
