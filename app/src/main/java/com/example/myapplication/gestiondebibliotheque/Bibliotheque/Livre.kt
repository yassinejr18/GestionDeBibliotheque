package Livre

data class Livre(var titre:String,var auteur:String,var status: Status) {
    var id:Int=0
    companion object{
        var increment=0
    }
    init {
        increment++
        id=increment
    }
}


