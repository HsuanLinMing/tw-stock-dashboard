package com.example.twstock.ui.main

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.SimpleItemAnimator
import com.example.twstock.R
import com.example.twstock.databinding.ActivityMainBinding
import com.example.twstock.domain.model.SortOption
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: StockListViewModel by viewModels { StockListViewModel.Factory() }
    private lateinit var adapter: StockListAdapter

    // One-shot: scroll list back to the top after the next sort-driven submitList.
    // Pull-to-refresh keeps the user's scroll position; sort changes don't.
    private var pendingScrollToTopAfterSort = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        adapter = StockListAdapter { item ->
            StockInfoDialogFragment.show(
                supportFragmentManager,
                code = item.code,
                name = item.name,
                peRatio = item.peRatio,
                dividendYield = item.dividendYield,
                pbRatio = item.pbRatio,
            )
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
        (binding.recyclerView.itemAnimator as? SimpleItemAnimator)?.supportsChangeAnimations = false

        binding.swipeRefresh.setOnRefreshListener { viewModel.refresh() }
        binding.btnRetry.setOnClickListener { viewModel.refresh() }

        supportFragmentManager.setFragmentResultListener(
            SortBottomSheetDialogFragment.RESULT_KEY, this
        ) { _, bundle ->
            val name = bundle.getString(SortBottomSheetDialogFragment.KEY_SORT) ?: return@setFragmentResultListener
            val newSort = SortOption.valueOf(name)
            if (newSort != viewModel.state.value.sort) {
                pendingScrollToTopAfterSort = true
                viewModel.setSort(newSort)
            }
        }

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { render(it) }
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return if (item.itemId == R.id.action_filter) {
            SortBottomSheetDialogFragment.show(supportFragmentManager, viewModel.state.value.sort)
            true
        } else {
            super.onOptionsItemSelected(item)
        }
    }

    private fun render(state: StockListUiState) {
        binding.progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE
        binding.swipeRefresh.isRefreshing = state.isRefreshing && state.hasData
        binding.errorState.visibility = if (state.showFullError) View.VISIBLE else View.GONE
        binding.recyclerView.visibility = if (state.hasData) View.VISIBLE else View.GONE

        if (state.hasData) {
            adapter.submitList(state.items) {
                if (pendingScrollToTopAfterSort) {
                    pendingScrollToTopAfterSort = false
                    binding.recyclerView.scrollToPosition(0)
                }
            }
        }
    }
}
