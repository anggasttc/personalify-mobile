package app.vercel.personalify.data

data class Genre(
    val name: String,
    val count: Int,
    val artists: List<String>
)