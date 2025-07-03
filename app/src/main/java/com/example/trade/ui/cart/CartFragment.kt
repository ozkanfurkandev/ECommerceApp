package com.example.trade.ui.cart

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.trade.R
import com.example.trade.adapter.CartAdapter
import com.example.trade.viewmodel.CartViewModel
import com.example.trade.model.CartItem

class CartFragment : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CartAdapter
    private lateinit var totalText: TextView
    private val cartViewModel: CartViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)
        recyclerView = view.findViewById(R.id.recycler_cart)
        totalText = view.findViewById(R.id.text_cart_total)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        adapter = CartAdapter(emptyList(),
            onRemoveClick = { cartItem ->
                cartViewModel.removeFromCart(cartItem.product)
            },
            onIncreaseClick = { cartItem ->
                cartViewModel.increaseQuantity(cartItem.product)
            },
            onDecreaseClick = { cartItem ->
                cartViewModel.decreaseQuantity(cartItem.product)
            }
        )
        recyclerView.adapter = adapter
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        cartViewModel.cartItems.observe(viewLifecycleOwner, Observer { items ->
            adapter.updateItems(items)
        })
        cartViewModel.getTotalPrice().observe(viewLifecycleOwner, Observer { total ->
            totalText.text = "Toplam: ₺${String.format("%.2f", total)}"
        })
    }
} 