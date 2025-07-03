package com.example.trade.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.trade.R
import com.example.trade.model.CartItem

class CartAdapter(
    private var items: List<CartItem>,
    private val onRemoveClick: (CartItem) -> Unit,
    private val onIncreaseClick: (CartItem) -> Unit,
    private val onDecreaseClick: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {
    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(item: CartItem) {
            val image = itemView.findViewById<ImageView>(R.id.image_cart_product)
            val name = itemView.findViewById<TextView>(R.id.text_cart_product_name)
            val price = itemView.findViewById<TextView>(R.id.text_cart_product_price)
            val quantity = itemView.findViewById<TextView>(R.id.text_cart_product_quantity)
            val total = itemView.findViewById<TextView>(R.id.text_cart_product_total)
            val removeButton = itemView.findViewById<ImageButton>(R.id.button_remove_cart_item)
            val buttonInc = itemView.findViewById<Button>(R.id.button_increment_cart)
            val buttonDec = itemView.findViewById<Button>(R.id.button_decrement_cart)
            Glide.with(itemView.context)
                .load(item.product.imageUrl)
                .placeholder(R.drawable.ic_launcher_foreground)
                .into(image)
            name.text = item.product.name
            price.text = "₺${String.format("%.2f", item.product.price)}"
            quantity.text = item.quantity.toString()
            total.text = "Toplam: ₺${String.format("%.2f", item.product.price * item.quantity)}"
            Log.d("CART_ADAPTER", "bind: ${item.product.name} - Adet: ${item.quantity}")
            removeButton.setOnClickListener {
                onRemoveClick(item)
            }
            buttonInc.setOnClickListener {
                onIncreaseClick(item)
            }
            buttonDec.setOnClickListener {
                onDecreaseClick(item)
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }
    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(items[position])
    }
    override fun getItemCount(): Int = items.size
    fun updateItems(newItems: List<CartItem>) {
        items = newItems
        Log.d("CART_ADAPTER", "updateItems çağrıldı. Yeni liste: " + items.joinToString { "${it.product.name}:${it.quantity}" })
        notifyDataSetChanged()
    }
} 