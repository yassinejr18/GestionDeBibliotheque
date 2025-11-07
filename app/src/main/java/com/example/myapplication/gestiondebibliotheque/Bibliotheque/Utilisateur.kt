package Livre

data class Utilisateur(var nom: String,var prenom:String,var role: RoleUtilisateur){
    var livresEmprinte=mutableListOf<Livre>()
    var id:Int=0
    companion object{
        var increment=0
    }
    init {
        increment++
        id=increment
    }


}


