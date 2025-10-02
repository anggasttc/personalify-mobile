package app.vercel.personalify.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import app.vercel.personalify.R
import app.vercel.personalify.data.Track
import com.bumptech.glide.Glide

class TrackAdapter(private val tracks: List<Track>) :
    RecyclerView.Adapter<TrackAdapter.TrackViewHolder>() {

    class TrackViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRank: TextView = view.findViewById(R.id.tvRank)
        val ivTrackImage: ImageView = view.findViewById(R.id.ivTrackImage)
        val tvTrackName: TextView = view.findViewById(R.id.tvTrackName)
        val tvArtists: TextView = view.findViewById(R.id.tvArtists)
        val tvAlbum: TextView = view.findViewById(R.id.tvAlbum)
        val tvPopularity: TextView = view.findViewById(R.id.tvPopularity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrackViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_track, parent, false)
        return TrackViewHolder(view)
    }

    override fun onBindViewHolder(holder: TrackViewHolder, position: Int) {
        val track = tracks[position]

        holder.tvRank.text = (position + 1).toString()
        holder.tvTrackName.text = track.name
        holder.tvArtists.text = track.artists.joinToString(", ")
        holder.tvAlbum.text = "Album: ${track.album}"
        holder.tvPopularity.text = "Popularity: ${track.popularity}"

        // Load image using Glide
        Glide.with(holder.itemView.context)
            .load(track.imageUrl)
            .placeholder(R.drawable.image_placeholder)
            .into(holder.ivTrackImage)
    }

    override fun getItemCount() = tracks.size
}