class SalleService : IDao<Salle> {
    private val salles = mutableListOf<Salle>()

    override fun create(o: Salle): Boolean {
        return salles.add(o)
    }

    override fun update(o: Salle): Boolean {
        val salle = findById(o.id)

        if (salle != null) {
            salle.setCode(o.code)
            salle.setLibelle(o.libelle)
            return true
        }

        return false
    }

    override fun delete(o: Salle): Boolean {
        return salles.remove(o)
    }

    override fun findById(id: Int): Salle? {
        return salles.find { it.id == id }
    }

    override fun findAll(): List<Salle> {
        return salles.toList()
    }
}
