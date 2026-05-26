package com.example.twstock.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.FragmentManager
import com.example.twstock.databinding.BottomSheetSortBinding
import com.example.twstock.domain.model.SortOption
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class SortBottomSheetDialogFragment : BottomSheetDialogFragment() {

    private var _binding: BottomSheetSortBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?,
    ): View {
        _binding = BottomSheetSortBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val current = requireArguments().getString(ARG_CURRENT)?.let { SortOption.valueOf(it) }
            ?: SortOption.CODE_DESC

        renderChecks(current)

        binding.optionDesc.setOnClickListener { send(SortOption.CODE_DESC) }
        binding.optionAsc.setOnClickListener { send(SortOption.CODE_ASC) }
    }

    private fun renderChecks(current: SortOption) {
        binding.checkDesc.visibility = if (current == SortOption.CODE_DESC) View.VISIBLE else View.INVISIBLE
        binding.checkAsc.visibility = if (current == SortOption.CODE_ASC) View.VISIBLE else View.INVISIBLE
    }

    private fun send(option: SortOption) {
        parentFragmentManager.setFragmentResult(
            RESULT_KEY,
            Bundle().apply { putString(KEY_SORT, option.name) },
        )
        dismiss()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "SortBottomSheetDialogFragment"
        const val RESULT_KEY = "sort_result"
        const val KEY_SORT = "sort_option"
        private const val ARG_CURRENT = "arg_current"

        fun show(fm: FragmentManager, current: SortOption) {
            SortBottomSheetDialogFragment().apply {
                arguments = Bundle().apply { putString(ARG_CURRENT, current.name) }
            }.show(fm, TAG)
        }
    }
}
