package Livre

fun main() {
    var livre1= Livre("kotlin","google",Status.DISPONIBLE)
    var livre2= Livre("jetCopose","jetBrain",Status.EMPRINTE)
    var utilisateur= Utilisateur("yassine","boullouz", RoleUtilisateur.Adminastrateur())
    var utilisateur2= Utilisateur("Beny","Jr", RoleUtilisateur.Lecteur())
    var bibliotheque= Bibliotheque()
    bibliotheque.ajouter(livre1)
    bibliotheque.ajouter(livre2)
    bibliotheque.enregistrerUtilisateur(utilisateur)
    bibliotheque.enregistrerUtilisateur(utilisateur)
    bibliotheque.EmprunterLivre(1,1)

    println(utilisateur.livresEmprinte)
    bibliotheque.RetournerLivre(1,1)
    println(utilisateur.livresEmprinte)


}