package com.example.twstock.ui.main

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ViewCompositionStrategy
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.twstock.R
import com.example.twstock.databinding.ItemStockCardBinding
import com.example.twstock.domain.model.StockDisplayItem
import com.example.twstock.domain.model.StockDisplayItem.Trend
import com.example.twstock.ui.compose.StockTrendBadge
import com.example.twstock.util.UiTextFormatter

class StockCardViewHolder(
    private val binding: ItemStockCardBinding,
    private val onClick: (StockDisplayItem) -> Unit,
) : RecyclerView.ViewHolder(binding.root) {

    init {
        // Dispose ComposeView when the holder is detached or recycled.
        binding.trendBadge.setViewCompositionStrategy(
            ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool
        )
    }

    fun bind(item: StockDisplayItem) {
        val ctx = binding.root.context
        binding.root.setOnClickListener { onClick(item) }

        binding.textCode.text = item.code
        binding.textName.text = item.name

        binding.textOpening.text = UiTextFormatter.price(item.openingPrice)
        binding.textHighest.text = UiTextFormatter.price(item.highestPrice)
        binding.textLowest.text = UiTextFormatter.price(item.lowestPrice)
        binding.textClosing.text = UiTextFormatter.price(item.closingPrice)
        binding.textMonthlyAvg.text = UiTextFormatter.price(item.monthlyAveragePrice)
        binding.textChange.text = UiTextFormatter.signedPrice(item.change)
        binding.textTransaction.text = UiTextFormatter.count(item.transaction)
        binding.textTradeVolume.text = UiTextFormatter.count(item.tradeVolume)
        binding.textTradeValue.text = UiTextFormatter.count(item.tradeValue)

        val defaultColor = themedTextColor()
        val upColor = ContextCompat.getColor(ctx, R.color.stock_up)
        val downColor = ContextCompat.getColor(ctx, R.color.stock_down)

        binding.textClosing.setTextColor(
            when (item.trendVsMonthly) {
                Trend.ABOVE -> upColor
                Trend.BELOW -> downColor
                Trend.EQUAL, Trend.UNKNOWN -> defaultColor
            }
        )

        binding.textChange.setTextColor(
            when {
                item.change == null -> defaultColor
                item.change > 0 -> upColor
                item.change < 0 -> downColor
                else -> defaultColor
            }
        )

        binding.trendBadge.setContent {
            MaterialTheme {
                StockTrendBadge(item.trendVsMonthly)
            }
        }
    }

    private fun themedTextColor(): Int {
        val attrs = intArrayOf(com.google.android.material.R.attr.colorOnSurface)
        val ta = binding.root.context.obtainStyledAttributes(attrs)
        val color = ta.getColor(0, 0)
        ta.recycle()
        return color
    }
}
