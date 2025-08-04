package com.sabiha.bsse51f23s018.uni_track

import android.view.View
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ItemAdapter(private  val itemlist:ArrayList<Item>) :RecyclerView.Adapter<ItemAdapter.ItemViewHolder>(){

    class  ItemViewHolder(itemView:View):RecyclerView.ViewHolder(itemView){
        val titleTextView=itemView.findViewById<TextView>(R.id.titleTextView)
        val DescTextView=itemView.findViewById<TextView>(R.id.descTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view=LayoutInflater.from(parent.context).inflate(R.layout.item_layout,parent,false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val currentItem=itemlist[position]
        holder.titleTextView.text=currentItem.title
        holder.DescTextView.text=currentItem.description
    }

    override fun getItemCount(): Int {
        return itemlist.size
    }
}