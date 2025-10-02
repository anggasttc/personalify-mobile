package app.vercel.personalify.data

data class Track(
    val id: String,
    val name: String,
    val artists: List<String>,
    val album: String,
    val imageUrl: String,
    val popularity: Int
)