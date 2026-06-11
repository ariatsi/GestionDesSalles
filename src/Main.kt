fun afficherSalles(titre: String, salles: List<Salle>) {
    println(titre)

    if (salles.isEmpty()) {
        println("Aucune salle enregistrée.")
    } else {
        for (salle in salles) {
            println(" - $salle")
        }
    }

    println()
}

fun main() {
    val salleService = SalleService()

    // Création de plusieurs salles
    salleService.create(Salle("A101", "Salle de cours 1"))
    salleService.create(Salle("B202", "Salle informatique"))
    salleService.create(Salle("C303", "Salle de réunion"))
    salleService.create(Salle("D404", "Amphithéâtre"))

    afficherSalles("Liste initiale des salles :", salleService.findAll())

    // Suppression de la salle ayant l'id 1
    val salleASupprimer = salleService.findById(1)
    if (salleASupprimer != null) {
        salleService.delete(salleASupprimer)
        println("La salle avec l'id 1 a été supprimée.\n")
    } else {
        println("Aucune salle trouvée avec l'id 1.\n")
    }

    // Modification de la salle ayant l'id 2
    val salleModifiee = Salle(2, "B205", "Salle Kotlin")
    val modificationReussie = salleService.update(salleModifiee)

    if (modificationReussie) {
        println("La salle avec l'id 2 a été modifiée.\n")
    } else {
        println("Aucune salle trouvée avec l'id 2.\n")
    }

    afficherSalles("Liste des salles après suppression et modification :", salleService.findAll())
}
