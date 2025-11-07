package Livre

sealed class RoleUtilisateur {
     class Lecteur:RoleUtilisateur()
     class Adminastrateur:RoleUtilisateur()
}

object Bibliothequee{
    var livres=mutableListOf<Livre>()
    var utilisateurs=mutableListOf<Utilisateur>()
    fun ajouterLivre(livre:Livre){
        livres.add(livre)
    }
    fun supprimerLivre(livre:Livre){

        if(livres.contains(livre)){
            livres.remove(livre)
        }else{
            throw Exception("Book not found!")
        }
    }
    fun afficherLivres(){
        livres.forEach {
            println(it)
        }
    }

}

fun main() {
    var livre= Livre("jetCopose","jetBrain",Status.EMPRINTE)
    var livre2= Livre("jetBrain","jetBrain2",Status.EMPRINTE)
    Bibliothequee.ajouterLivre(livre)
    Bibliothequee.supprimerLivre(livre2)
    Bibliothequee.afficherLivres()

}