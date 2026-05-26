package com.example.twstock.ui.compose

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.twstock.R
import com.example.twstock.domain.model.StockDisplayItem.Trend

// Trend pill shown at the right edge of each stock card.
// Colours pull from the same resource set as the XML text colours so dark mode stays in sync.
@Composable
fun StockTrendBadge(trend: Trend) {
    val label: String
    val fg: Color
    val bg: Color
    when (trend) {
        Trend.ABOVE -> {
            label = stringResource(R.string.trend_above)
            fg = colorResource(R.color.stock_up)
            bg = colorResource(R.color.stock_up_bg)
        }
        Trend.BELOW -> {
            label = stringResource(R.string.trend_below)
            fg = colorResource(R.color.stock_down)
            bg = colorResource(R.color.stock_down_bg)
        }
        Trend.EQUAL -> {
            label = stringResource(R.string.trend_equal)
            fg = MaterialTheme.colorScheme.onSurfaceVariant
            bg = MaterialTheme.colorScheme.surfaceVariant
        }
        Trend.UNKNOWN -> {
            label = stringResource(R.string.trend_unknown)
            fg = MaterialTheme.colorScheme.onSurfaceVariant
            bg = MaterialTheme.colorScheme.surfaceVariant
        }
    }

    Text(
        text = label,
        color = fg,
        fontSize = 11.sp,
        modifier = Modifier
            .background(bg, RoundedCornerShape(50))
            .padding(horizontal = 10.dp, vertical = 4.dp),
    )
}

@Preview
@Composable
private fun PreviewAbove() {
    MaterialTheme { StockTrendBadge(Trend.ABOVE) }
}
