package com.example.midleterm

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProductDetailFragment : Fragment(R.layout.product_detail){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val name = arguments?.getString("name")
        val price = arguments?.getString("price")
        val description = arguments?.getString("description")

        view.findViewById<TextView>(R.id.DetailTitle).text = name
        view.findViewById<TextView>(R.id.DetailPrice).text = price
        view.findViewById<TextView>(R.id.DetailDescription).text = description

        var backButton = view.findViewById<Button>(R.id.DetailBack)
        backButton.setOnClickListener{
            findNavController().navigateUp()
        }
    }
}