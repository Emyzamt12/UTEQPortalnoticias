package com.example.myapplicationnoticias.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.myapplicationnoticias.ui.fragment.NoticiasFragment
import com.example.myapplicationnoticias.ui.fragment.RevistasFragment
import com.example.myapplicationnoticias.ui.fragment.VideosFragment

class MainPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> NoticiasFragment()
            1 -> VideosFragment()
            2 -> RevistasFragment()
            else -> NoticiasFragment()
        }
    }
}