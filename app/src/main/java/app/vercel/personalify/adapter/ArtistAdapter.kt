package app.vercel.personalify.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.vercel.personalify.R
import app.vercel.personalify.data.Artist
import com.bumptech.glide.Glide

class ArtistAdapter(private val artists: List<Artist>) :
    RecyclerView.Adapter<ArtistAdapter.ArtistViewHolder>() {

    class ArtistViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRank: TextView = view.findViewById(R.id.tvRank)
        val ivArtistImage: ImageView = view.findViewById(R.id.ivArtistImage)
        val tvArtistName: TextView = view.findViewById(R.id.tvArtistName)
        val tvGenres: TextView = view.findViewById(R.id.tvGenres)
        val tvPopularity: TextView = view.findViewById(R.id.tvPopularity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtistViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_artist, parent, false)
        return ArtistViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArtistViewHolder, position: Int) {
        val artist = artists[position]

        holder.tvRank.text = (position + 1).toString()
        holder.tvArtistName.text = artist.name
        holder.tvGenres.text = artist.genres.take(3).joinToString(", ")
        holder.tvPopularity.text = "Popularity: ${artist.popularity}"

        // Load image using Glide
        Glide.with(holder.itemView.context)
            .load(artist.imageUrl)
            .placeholder(R.drawable.image_placeholder)
            .into(holder.ivArtistImage)
    }

    override fun getItemCount() = artists.size
}