package com.sabiha.bsse51f23s018.uni_track

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError


import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class HomeFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var itemAdapter: ItemAdapter
    private var itemlist = ArrayList<Item>()
//    private lateinit var databaseRef: DatabaseReference

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        recyclerView = view.findViewById(R.id.recyclerView)
        val addButton: Button = view.findViewById(R.id.addButton)
        val titleInput: EditText = view.findViewById(R.id.titleInput)
        val descInput: EditText = view.findViewById(R.id.descInput)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        itemlist.add(Item("Pizza", "Delicious chheze pizza"))
        itemlist.add(Item("Burger", "Juicy beef burger"))
        itemlist.add(Item("Fries", "Crispy golden fries"))
        itemlist.add(Item("Pasta", "Italian white sauce pasta"))

        itemAdapter = ItemAdapter(itemlist)
        recyclerView.adapter = itemAdapter
//        databaseRef = FirebaseDatabase.getInstance().getReference("items")

        addButton.setOnClickListener {
            val title = titleInput.text.toString().trim()
            val desc = descInput.text.toString().trim()
            if (title.isNotEmpty() && desc.isNotEmpty()) {
                itemlist.add(Item(title, desc))
                itemAdapter.notifyItemInserted(itemlist.size - 1)
                titleInput.text.clear()
                descInput.text.clear()
            }
        }
//        databaseRef.addValueEventListener(object : ValueEventListener {
//            override fun onDataChange(snapshot: DataSnapshot) {
//                itemlist.clear()
//                for (itemSnapshot in snapshot.children) {
//                    val item = itemSnapshot.getValue(Item::class.java)
//                    if (item != null) {
//                        itemlist.add(item)
//                    }
//                }
//                itemAdapter.notifyDataSetChanged()
//            }
//
//            override fun onCancelled(error: DatabaseError) {
//                Toast.makeText(context, "Failed to load data.", Toast.LENGTH_SHORT).show()
//            }
//        })
        return view
    }
}
