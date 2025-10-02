package app.vercel.personalify.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import app.vercel.personalify.R
import app.vercel.personalify.adapter.ArtistAdapter
import app.vercel.personalify.adapter.TrackAdapter
import app.vercel.personalify.adapter.GenreAdapter
import app.vercel.personalify.data.DummyData

class ListFragment : Fragment() {

    private var categoryType: String = TYPE_ARTISTS

    companion object {
        const val TYPE_ARTISTS = "artists"
        const val TYPE_TRACKS = "tracks"
        const val TYPE_GENRES = "genres"
        private const val ARG_CATEGORY = "category"

        fun newInstance(category: String): ListFragment {
            val fragment = ListFragment()
            val args = Bundle()
            args.putString(ARG_CATEGORY, category)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            categoryType = it.getString(ARG_CATEGORY, TYPE_ARTISTS)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(context)

        when (categoryType) {
            TYPE_ARTISTS -> {
                val artists = DummyData.getTopArtists()
                recyclerView.adapter = ArtistAdapter(artists)
            }
            TYPE_TRACKS -> {
                val tracks = DummyData.getTopTracks()
                recyclerView.adapter = TrackAdapter(tracks)
            }
            TYPE_GENRES -> {
                val genres = DummyData.getTopGenres()
                recyclerView.adapter = GenreAdapter(genres)
            }
        }
    }
}