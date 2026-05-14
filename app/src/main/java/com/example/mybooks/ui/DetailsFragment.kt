package com.example.mybooks.ui

import android.content.DialogInterface
import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import com.example.mybooks.R
import com.example.mybooks.viewmodel.DetailsViewModel
import com.example.mybooks.databinding.FragmentDetailsBinding
import com.example.mybooks.helper.BookConstants

class DetailsFragment : Fragment() {

    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!
    var bookId: Int = 0

    private val viewModel: DetailsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)

        setListeners()
        setObservers()

        bookId = arguments?.getInt(BookConstants.KEY.BOOK_ID) ?: 0
        viewModel.getBookById(bookId)

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setGenreBackground(genre: String) {
        if(genre == "Terror"){
            binding.textviewGenre.setBackgroundResource(R.drawable.rounded_label_red)
        }
        if(genre == "Fantasia"){
            binding.textviewGenre.setBackgroundResource(R.drawable.rounded_label_fantasy)
        } else {
            binding.textviewGenre.setBackgroundResource(R.drawable.rounded_label_teal)
        }
    }

    private fun setObservers() {
        viewModel.book.observe(viewLifecycleOwner) {
            binding.textviewTitle.text = it.title
            binding.textviewGenre.text = it.genre
            binding.textviewAuthor.text = it.author
            binding.checkboxFavorite.isChecked = it.favorite

            setGenreBackground(it.genre)
        }

        viewModel.bookRemoval.observe(viewLifecycleOwner) {
            if(it) {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.msg_removed_successfully),
                    Toast.LENGTH_SHORT
                ).show()

                requireActivity().supportFragmentManager.popBackStack()
            }
        }
    }

    private fun setListeners() {
        binding.imageviewBack.setOnClickListener {
            requireActivity().supportFragmentManager.popBackStack()
        }

        binding.buttonRemove.setOnClickListener { handleRemove() }

        binding.checkboxFavorite.setOnClickListener { handleFavorite() }
    }

    private fun handleRemove() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setMessage(getString(R.string.dialog_message_delete_item))
            .setPositiveButton(getString(R.string.dialog_positive_button_yes))
            { dialog, which ->
                viewModel.deleteBook(bookId)

                viewModel.bookRemoval
            }

            .setNegativeButton(getString(R.string.dialog_negative_button_no))
            {dialog, which ->

                dialog.dismiss()
            }

        builder.create().show()
    }

    private fun handleFavorite() {
        viewModel.favorite(bookId)
    }
}