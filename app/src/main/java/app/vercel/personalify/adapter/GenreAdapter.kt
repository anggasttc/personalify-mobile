package app.vercel.personalify.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.vercel.personalify.R
import app.vercel.personalify.data.Genre

class GenreAdapter(private val genres: List<Genre>) :
    RecyclerView.Adapter<GenreAdapter.GenreViewHolder>() {

    private val colors = listOf(
        "#1DB954", "#F28E2B", "#E15759", "#76B7B2", "#9AA067",
        "#EDC948", "#B07AA1", "#FF9DA7", "#9C755F", "#BAB0AC"
    )

    class GenreViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRank: TextView = view.findViewById(R.id.tvRank)
        val viewColorIndicator: View = view.findViewById(R.id.viewColorIndicator)
        val tvGenreName: TextView = view.findViewById(R.id.tvGenreName)
        val tvGenreInfo: TextView = view.findViewById(R.id.tvGenreInfo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GenreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_genre, parent, false)
        return GenreViewHolder(view)
    }

    override fun onBindViewHolder(holder: GenreViewHolder, position: Int) {
        val genre = genres[position]

        holder.tvRank.text = (position + 1).toString()
        holder.tvGenreName.text = genre.name.capitalize()

        val artistsText = if (genre.artists.isNotEmpty()) {
            ": ${genre.artists.joinToString(", ")}"
        } else {
            ""
        }
        holder.tvGenreInfo.text = "Mentioned ${genre.count} times$artistsText"

        // Set color indicator
        val color = colors[position % colors.size]
        holder.viewColorIndicator.setBackgroundColor(Color.parseColor(color))
    }

    override fun getItemCount() = genres.size
}