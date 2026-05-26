package com.example.twstock.ui.main

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.example.twstock.databinding.ItemStockCardBinding
import com.example.twstock.domain.model.StockDisplayItem

class StockListAdapter(
    private val onClick: (StockDisplayItem) -> Unit,
) : ListAdapter<StockDisplayItem, StockCardViewHolder>(Diff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StockCardViewHolder {
        val binding = ItemStockCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return StockCardViewHolder(binding, onClick)
    }

    override fun onBindViewHolder(holder: StockCardViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private object Diff : DiffUtil.ItemCallback<StockDisplayItem>() {
        override fun areItemsTheSame(oldItem: StockDisplayItem, newItem: StockDisplayItem): Boolean =
            oldItem.code == newItem.code

        override fun areContentsTheSame(oldItem: StockDisplayItem, newItem: StockDisplayItem): Boolean =
            oldItem == newItem
    }
}
