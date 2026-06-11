class Salle {
    val id: Int
    var code: String
        private set
    var libelle: String
        private set

    companion object {
        private var compteur = 0
    }

    constructor(code: String, libelle: String) {
        this.id = ++compteur
        this.code = code
        this.libelle = libelle
    }

    constructor(id: Int, code: String, libelle: String) {
        this.id = id
        this.code = code
        this.libelle = libelle

        if (id > compteur) {
            compteur = id
        }
    }

    fun setCode(nouveauCode: String) {
        if (nouveauCode.isNotBlank()) {
            code = nouveauCode
        }
    }

    fun setLibelle(nouveauLibelle: String) {
        if (nouveauLibelle.isNotBlank()) {
            libelle = nouveauLibelle
        }
    }

    override fun toString(): String {
        return "Salle(id=$id, code='$code', libelle='$libelle')"
    }
}
