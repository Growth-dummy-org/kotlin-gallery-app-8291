// Kotlin gallery application (build variant 1)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Gallery(val id: Int, val name: String, val notes: String? = null)

fun main() {
    val items = mutableListOf<Gallery>()
    items.add(Gallery(1, "first"))

    val first: Gallery? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
