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

## Notions utilisées

Ce projet utilise plusieurs notions importantes de Kotlin :

- classes et objets ;
- constructeurs ;
- propriétés `val` et `var` ;
- encapsulation avec des setters privés ;
- `companion object` pour gérer un compteur d’identifiants ;
- interface générique `IDao<T>` ;
- collection `MutableList` ;
- recherche avec `find`;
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

Ce fichier contient la classe `Salle`.

Une salle possède :

- un `id` auto-incrémenté ;
- un `code` ;
- un `libelle`.

La classe contient également des méthodes permettant de modifier le code et le libellé d’une salle.

### `IDao.kt`

Ce fichier contient l’interface générique `IDao<T>`.

Elle définit les méthodes classiques d’un CRUD :

```kotlin
fun create(o: T): Boolean
fun update(o: T): Boolean
fun delete(o: T): Boolean
fun findById(id: Int): T?
fun findAll(): List<T>
```

### `SalleService.kt`

Ce fichier contient la classe `SalleService`.

Elle implémente l’interface `IDao<Salle>` et utilise une collection `MutableList<Salle>` pour stocker les salles.

Elle permet de :

- ajouter une salle ;
- modifier une salle ;
- supprimer une salle ;
- rechercher une salle par son identifiant ;
- afficher toutes les salles.

### `Main.kt`

Ce fichier contient la fonction `main()`.

Il permet de tester le fonctionnement du programme :

- création de plusieurs salles ;
- affichage de la liste initiale ;
- suppression d’une salle ;
- modification d’une salle ;
- affichage de la liste mise à jour.

## Améliorations de la version corrigée

Cette branche `version-corrigee-2026-06-11` apporte plusieurs corrections par rapport à la version initiale.

### Suppression de l’opérateur `!!`

Dans l’ancienne version, une salle était supprimée avec une instruction de ce type :

```kotlin
ss.delete(ss.findById(1)!!)
```

Cette écriture peut provoquer une erreur si aucune salle n’est trouvée avec l’identifiant demandé.

La version corrigée utilise une vérification plus sûre :

```kotlin
val salleASupprimer = salleService.findById(1)

if (salleASupprimer != null) {
    salleService.delete(salleASupprimer)
}
```

Cette approche respecte mieux le principe de null safety en Kotlin.

### Meilleure gestion de la modification

La modification d’une salle est maintenant réalisée de manière plus claire, en vérifiant d’abord que la salle existe.

```kotlin
val salleAModifier = salleService.findById(2)

if (salleAModifier != null) {
    salleAModifier.setCode("B205")
    salleAModifier.setLibelle("Salle Kotlin")
    salleService.update(salleAModifier)
}
```

### Protection de la liste interne

La méthode `findAll()` retourne une copie de la liste grâce à `toList()`.

```kotlin
override fun findAll(): List<Salle> {
    return salles.toList()
}
```

Cela évite de donner un accès direct à la collection interne utilisée par `SalleService`.

## Exemple d’utilisation

Exemple de création d’une salle :

```kotlin
salleService.create(Salle("A101", "Salle de cours 1"))
```

Cette instruction crée une nouvelle salle avec le code `A101` et le libellé `Salle de cours 1`, puis l’ajoute à la collection gérée par `SalleService`.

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

## Branche actuelle

Nom de la branche corrigée :

```text
version-corrigee-2026-06-11
```

Cette branche conserve le fonctionnement de base du projet initial, tout en améliorant la qualité du code, la sécurité liée aux valeurs nulles et la lisibilité générale.
