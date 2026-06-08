package com.example.miproyectojpmr

import androidx.fragment.app.Fragment
import  androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(fragmentActivity: FragmentActivity):
FragmentStateAdapter(fragmentActivity){

    //numero de pestañas
    override fun getItemCount(): Int = 3

    //navegacion en los fragmentos
    override fun createFragment(position: Int): Fragment {
        return when (position){
            0-> fragmento1()
            1-> fragmento2()
            3-> Fragment3()
            else -> fragmento1()
        }
    }



}