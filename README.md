# Gestion des Salles en Kotlin

Ce projet est une application console développée en Kotlin.  
Il permet de gérer une liste de salles à l’aide des notions de programmation orientée objet, d’interfaces, de collections et de null safety.

## Objectif du projet

L’objectif est de mettre en pratique les bases de Kotlin à travers un exemple simple de gestion de données.

Le projet permet de réaliser les opérations CRUD suivantes :

- créer une salle ;
- afficher la liste des salles ;
- rechercher une salle par son identifiant ;
- modifier une salle ;
- supprimer une salle.

## Branches du projet

Ce dépôt contient deux versions du projet :

- **`version-de-base`** : version réalisée au plus proche de l’énoncé du TP ;
- **`master`** : version légèrement corrigée et améliorée.

La branche **`master`** conserve le fonctionnement attendu du TP, tout en améliorant certains points de qualité du code, notamment la gestion des valeurs nulles et la protection de la collection interne.

## Notions utilisées

Ce projet utilise plusieurs notions importantes de Kotlin :

- classes et objets ;
- constructeurs ;
- propriétés `val` et `var` ;
- encapsulation avec des setters privés ;
- `companion object` pour gérer un compteur d’identifiants ;
- interface générique `IDao<T>` ;
- collection `MutableList` ;
- recherche avec `find` ;
- null safety avec le type nullable `Salle?` ;
- conditions `if` pour éviter l’utilisation dangereuse de `!!`.

## Structure du projet

```text
GestionDesSalles/
├── README.md
└── src/
    ├── IDao.kt
    ├── Salle.kt
    ├── SalleService.kt
    └── Main.kt
```

## Description des fichiers

### `Salle.kt`

Contient la classe `Salle`.

Une salle possède :

- un `id` auto-incrémenté ;
- un `code` ;
- un `libelle`.

La classe contient aussi des méthodes permettant de modifier le code et le libellé d’une salle.

### `IDao.kt`

Contient l’interface générique `IDao<T>`.

Elle définit les méthodes classiques d’un CRUD : création, modification, suppression, recherche par identifiant et affichage de tous les éléments.

### `SalleService.kt`

Contient la classe `SalleService`.

Elle implémente l’interface `IDao<Salle>` et utilise une collection `MutableList<Salle>` pour stocker les salles.

### `Main.kt`

Contient la fonction `main()`.

Elle permet de tester le programme avec :

- la création de plusieurs salles ;
- l’affichage de la liste initiale ;
- la suppression d’une salle ;
- la modification d’une salle ;
- l’affichage de la liste mise à jour.

## Améliorations de la version `master`

La branche **`master`** apporte plusieurs corrections par rapport à la version de base :

- suppression de l’utilisation dangereuse de l’opérateur `!!` ;
- meilleure vérification de l’existence d’une salle avant suppression ou modification ;
- utilisation plus claire de la null safety ;
- retour d’une copie de la liste dans `findAll()` grâce à `toList()` ;
- amélioration de la lisibilité générale du code.

## Exécution du projet

Pour exécuter le projet :

1. ouvrir le projet dans IntelliJ IDEA ;
2. vérifier que le SDK Kotlin est bien configuré ;
3. ouvrir le fichier `Main.kt` ;
4. lancer la fonction `main()`.

## Résultat attendu

Le programme doit afficher :

- la liste initiale des salles ;
- un message confirmant la suppression d’une salle ;
- un message confirmant la modification d’une salle ;
- la liste finale des salles après les mises à jour.

## Remarque pédagogique

La branche **`version-de-base`** permet de retrouver une réalisation plus proche de l’énoncé initial.  
La branche **`master`** présente une version légèrement améliorée, notamment sur la null safety, la lisibilité et l’encapsulation des données.
