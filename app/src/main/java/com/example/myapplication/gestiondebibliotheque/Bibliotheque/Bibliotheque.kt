package Livre

class Bibliotheque{
    var livres=mutableListOf<Livre>()
    var utilisateurs=mutableListOf<Utilisateur>()
    fun ajouter(livre:Livre){
        if(livres.find{it.id==livre.id}==null){
            livres.add(livre)
        }else{
            throw Exception("Book already exists")
        }
    }
    fun enregistrerUtilisateur(utilisateur:Utilisateur){

        if(utilisateurs.any{it.id==utilisateur.id}){
            throw Exception("User already exists")
        }else{
            utilisateurs.add(utilisateur)
        }
    }

    fun EmprunterLivre(idUser:Int,livreId:Int){
        var user=utilisateurs.find{it.id==idUser}
        var book=livres.find{it.id==livreId}

        book?.let{
            if(it.status==Status.DISPONIBLE){
                user?.livresEmprinte?.add(it)
                it.status=Status.EMPRINTE
                println("Borrow successfully")
            }


        }



    }
    fun afficherLivres(){
        println("Available books :")
        livres.forEach {
            println("- ${it.titre} by ${it.auteur}(${if(it.status==Status.DISPONIBLE)"Disponible" else "Emprunté"})")
        }
    }
    fun afficherUtilisateur(){
        println("Users : ")
        utilisateurs.forEach {
            println("${it.nom} ${it.prenom}(${it.id})\n BorrowedBooks : ${it.livresEmprinte}")
        }
    }
    fun RetournerLivre(idLivre:Int,idUser:Int){
        var user=utilisateurs.find{it.id==idUser}
        var bookEmprinter=user?.livresEmprinte?.find{it.id==idLivre}
        bookEmprinter?.let{
            it.status=Status.DISPONIBLE
            user?.livresEmprinte?.remove(it)
            println("${it.titre} book returned successfully by ${user?.nom}(${it.id})")
        }

    }

}




