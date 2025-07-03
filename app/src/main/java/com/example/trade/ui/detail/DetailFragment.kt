package com.example.trade.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import android.widget.ImageButton
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.bumptech.glide.Glide
import com.example.trade.R
import com.example.trade.model.Product
import com.example.trade.viewmodel.CartViewModel
import androidx.navigation.fragment.findNavController

class DetailFragment : Fragment() {
    private var product: Product? = null
    private var quantity = 1
    private val cartViewModel: CartViewModel by activityViewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        product = arguments?.getParcelable("product")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_detail, container, false)
        val image = view.findViewById<ImageView>(R.id.image_detail_product)
        val name = view.findViewById<TextView>(R.id.text_detail_product_name)
        val price = view.findViewById<TextView>(R.id.text_detail_product_price)
        val desc = view.findViewById<TextView>(R.id.text_detail_product_desc)
        val quantityText = view.findViewById<TextView>(R.id.text_quantity)
        val buttonDecrement = view.findViewById<Button>(R.id.button_decrement)
        val buttonIncrement = view.findViewById<Button>(R.id.button_increment)
        val buttonAddToCart = view.findViewById<Button>(R.id.button_add_to_cart)
        val buttonClose = view.findViewById<ImageButton>(R.id.button_close)

        product?.let {
            Glide.with(requireContext())
                .load(it.imageUrl)
                .placeholder(R.drawable.ic_launcher_foreground)
                .into(image)
            name.text = it.name
            price.text = "₺${String.format("%.2f", it.price)}"
            desc.text = if (!it.brand.isNullOrEmpty()) "Marka: ${it.brand}" else "Marka bilgisi yok."
        }
        quantityText.text = quantity.toString()

        buttonDecrement.setOnClickListener {
            if (quantity > 1) {
                quantity--
                quantityText.text = quantity.toString()
            }
        }
        buttonIncrement.setOnClickListener {
            quantity++
            quantityText.text = quantity.toString()
        }
        buttonAddToCart.setOnClickListener {
            product?.let {
                cartViewModel.addToCart(it, quantity)
                Toast.makeText(requireContext(), "Sepete eklendi!", Toast.LENGTH_SHORT).show()
            }
        }
        buttonClose.setOnClickListener {
            findNavController().navigateUp()
        }
        return view
    }
} 