class Bucles {
    fun ejemploFor() {
        for (i in 1..5) {
            println("For: $i")
        }
    }

    fun ejemploWhile() {
        var i = 1
        while (i <= 5) {
            println("While: $i")
            i++
        }
    }

    fun ejemploDoWhile() {
        var j = 1
        do {
            println("DoWhile: $j")
            j++
        } while (j <= 5)
    }
}
