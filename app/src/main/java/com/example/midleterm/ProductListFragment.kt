package com.example.midleterm

import ProductAdapter
import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView

class ProductListFragment : Fragment(R.layout.product_list){
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var recyclerView : RecyclerView = view.findViewById(R.id.ProductList)

        var items = listOf(
            Product("Item 1", "$10", "description"),
            Product("Item 2", "$2220", "description"),
            Product("item 3", "$30020", "description"),
        )

        val adapter = ProductAdapter(items) { product ->
            val bundle = Bundle().apply {
                putString("name", product.name)
                putString("price", product.price)
                putString("description",product.description)
            }
            findNavController().navigate(R.id.action_ProductListFragment_nav_to_ProductDetailFragment_nav, bundle)
        }

        recyclerView.adapter = adapter
    }
}