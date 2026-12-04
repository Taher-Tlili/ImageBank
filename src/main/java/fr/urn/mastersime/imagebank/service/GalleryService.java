package fr.urn.mastersime.imagebank.service;

import java.io.File;

import fr.urn.mastersime.imagebank.model.Image;
import fr.urn.mastersime.imagebank.model.ImageBank;
import fr.urn.mastersime.imagebank.model.ImageCategory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class GalleryService {

    @Inject
    private ImageBank imageBank;

    // Charge les images depuis le dossier images
    public void loadImages(String imagesPath) {

        File imagesDirectory = new File(imagesPath);

        if (!imagesDirectory.exists() || !imagesDirectory.isDirectory()) {
            return;
        }

        File[] categoryDirectories = imagesDirectory.listFiles(File::isDirectory);

        if (categoryDirectories == null) {
            return;
        }

        for (File categoryDirectory : categoryDirectories) {

            ImageCategory category = new ImageCategory(categoryDirectory.getName());

            File[] imageFiles = categoryDirectory.listFiles(File::isFile);

            if (imageFiles == null) {
                continue;
            }

            for (File imageFile : imageFiles) {

                String fileName = imageFile.getName().toLowerCase();

                if (fileName.endsWith(".png")) {

                    String imageUrl = "/images/"
                            + categoryDirectory.getName()
                            + "/"
                            + imageFile.getName();

                    Image image = new Image(imageFile.getName(), imageUrl);
                    category.addImage(image);
                }
            }

            imageBank.addCategory(category);
        }
    }
}
