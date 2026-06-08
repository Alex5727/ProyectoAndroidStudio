package com.example.miproyectojpmr
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.adapter.FragmentViewHolder

class ViewPageAdapter (fragmentActivity: FragmentActivity):
FragmentStateAdapter(fragmentActivity){
    //Numero de pestañas
    override fun getItemCount(): Int = 3

    //Ddependiendo de la posición regresa un valor
    override fun createFragment(position: Int): Fragment {
        return when(position){
            0-> fragmento1()
            1-> fragmento2()
            2-> Fragment3()
            else -> fragmento1()
        }
    }
}

