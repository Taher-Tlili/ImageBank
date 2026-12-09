# ImageBank – TP4

Nom et prénom : Taher Tlili

## Architecture du projet

Le projet ImageBank suit une architecture MVC (Modèle-Vue-Contrôleur).

- Model : contient les classes `Image`, `ImageCategory` et `ImageBank`, qui gèrent les données des images et leurs catégories.
- Service : contient `GalleryService`, qui fournit les opérations de gestion des galeries.
- Command : contient les commandes qui gèrent les différentes actions de l'application, notamment l'affichage aléatoire et la galerie personnalisée.
- Controller : contient `FrontController`, qui reçoit les requêtes et dirige leur traitement.
- Views : contient les pages JSP qui assurent l'affichage des galeries et des messages à l'utilisateur.
## Organisation des branches Git
main : branche principale du projet.
develop : branche de développement et d'intégration des fonctionnalités.
## Générer le fichier WAR

Depuis la racine du projet, exécuter :

mvn clean package
Le fichier WAR est généré dans :
target/imagebank.war
Une copie prête au déploiement est fournie dans :
dist/imagebank.war