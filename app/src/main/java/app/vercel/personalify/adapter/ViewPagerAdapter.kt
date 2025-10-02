package app.vercel.personalify.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import app.vercel.personalify.ui.ListFragment

class ViewPagerAdapter(fragmentActivity: FragmentActivity) :
    FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ListFragment.newInstance(ListFragment.TYPE_ARTISTS)
            1 -> ListFragment.newInstance(ListFragment.TYPE_TRACKS)
            2 -> ListFragment.newInstance(ListFragment.TYPE_GENRES)
            else -> ListFragment.newInstance(ListFragment.TYPE_ARTISTS)
        }
    }
}