## ImageBank
Application web de consultation d'une banque d'images, permettant d'afficher des images de manière aléatoire ou de sélectionner une catégorie et un nombre d'images.

Nom : TLILI - Prénom : Taher Master 2 Science des Données (SIME) - Université de Rouen Normandie


## Architecture
ImageBank est application suit une architecture MVC (Modèle-Vue-Contrôleur), en utilisant le patron Front Controller pour centraliser le traitement des requêtes et le patron Command pour séparer les différentes actions.
L'organisation du code repose sur plusieurs packages.
Le package model regroupe les classes Image, ImageCategory et ImageBank, qui représentent les données de la banque d'images.
Le package service contient la classe GalleryService, chargée d'accéder aux images et d'effectuer les opérations nécessaires à la création des galeries. 
Le package command regroupe l'interface et les différentes classes de commandes, notamment RandomGalleryCommand et CustomGalleryCommand.
La classe CommandProducer utilise CDI pour fournir la commande correspondant à la requête reçue.
Le package controller contient la servlet FrontController, qui joue le rôle de contrôleur principal : elle centralise les requêtes, exécute la commande adaptée et transmet les résultats à la vue.
Les pages JSP sont regroupées dans le dossier WEB-INF/views, qui contient gallery.jsp, custom.jsp et error.jsp.
Enfin, les images sont stockées dans le dossier webapp/images, avec une organisation en sous-dossiers correspondant aux différentes catégories.
