package com.example.pizzaapp3352

import MenuModel
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AdapterMenu (private val listMenu: List<MenuModel>): RecyclerView.Adapter<AdapterMenu.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AdapterMenu.ViewHolder {
        val LayoutInflater = LayoutInflater.from(parent?.context)
        val cellForRow = LayoutInflater.inflate(R.layout.card_layoutmenu,parent,false)

        return ViewHolder(view = cellForRow)
    }

    class ViewHolder (view: View): RecyclerView.ViewHolder(view){
        //koneksi card_layout_menu
        val imgGambar: ImageView
        val txtNamaMenu : TextView
        val txtHarga : TextView
        val context = view.context
        init {
            imgGambar = view.findViewById(R.id.imageViewMenu)
            txtNamaMenu = view.findViewById(R.id.textViewNamaMenu)
            txtHarga = view.findViewById(R.id.textViewHargaMenu)
        }
    }

    override fun onBindViewHolder(holder: AdapterMenu.ViewHolder, position: Int) {
        val model = listMenu[position]
        holder.imgGambar.setImageResource(model.gambar)
        holder.txtNamaMenu.text = model.nama
        holder.txtHarga.text = model.harga
    }

    override fun getItemCount(): Int {
        return listMenu.size
    }
}