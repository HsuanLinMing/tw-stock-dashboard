package com.example.twstock.ui.main

import android.app.Dialog
import android.os.Bundle
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.FragmentManager
import com.example.twstock.R
import com.example.twstock.databinding.DialogStockInfoBinding
import com.example.twstock.util.UiTextFormatter
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class StockInfoDialogFragment : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val args = requireArguments()
        val code = args.getString(ARG_CODE).orEmpty()
        val name = args.getString(ARG_NAME).orEmpty()

        val binding = DialogStockInfoBinding.inflate(layoutInflater)
        binding.textPeRatio.text = args.getString(ARG_PE) ?: "--"
        binding.textDividendYield.text = args.getString(ARG_DY) ?: "--"
        binding.textPbRatio.text = args.getString(ARG_PB) ?: "--"

        return MaterialAlertDialogBuilder(requireContext())
            .setTitle(getString(R.string.dialog_title_stock_info, code, name))
            .setView(binding.root)
            .setPositiveButton(R.string.action_close, null)
            .create()
    }

    companion object {
        const val TAG = "StockInfoDialogFragment"
        private const val ARG_CODE = "code"
        private const val ARG_NAME = "name"
        private const val ARG_PE = "pe"
        private const val ARG_DY = "dy"
        private const val ARG_PB = "pb"

        fun show(
            fm: FragmentManager,
            code: String,
            name: String,
            peRatio: Double?,
            dividendYield: Double?,
            pbRatio: Double?,
        ) {
            StockInfoDialogFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_CODE, code)
                    putString(ARG_NAME, name)
                    putString(ARG_PE, UiTextFormatter.ratio(peRatio))
                    putString(ARG_DY, UiTextFormatter.percent(dividendYield))
                    putString(ARG_PB, UiTextFormatter.ratio(pbRatio))
                }
            }.show(fm, TAG)
        }
    }
}
