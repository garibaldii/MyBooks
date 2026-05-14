package com.example.mybooks.ui.viewholder

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.mybooks.R
import com.example.mybooks.databinding.ItemBookBinding
import com.example.mybooks.entity.BookEntity

class BookViewHolder(private val item: ItemBookBinding): RecyclerView.ViewHolder(item.root) {

    fun bind(book: BookEntity){
        item.textviewTitle.text = book.title
        item.textviewGenre.text = book.genre
        item.textviewAuthor.text = book.author

        setGenreBackground(book.genre)
        updateFavoriteIcon(book.favorite)
    }

    private fun setGenreBackground(genre: String) {
        if(genre == "Terror"){
            item.textviewGenre.setBackgroundResource(R.drawable.rounded_label_red)
        }
        if(genre == "Fantasia"){
            item.textviewGenre.setBackgroundResource(R.drawable.rounded_label_fantasy)
        } else {
            item.textviewGenre.setBackgroundResource(R.drawable.rounded_label_teal)
        }
    }

    private fun updateFavoriteIcon(favorite: Boolean){

        if(favorite){
            item.imageviewFavorite.setImageResource(R.drawable.ic_favorite)
        } else {
            item.imageviewFavorite.setImageResource(R.drawable.ic_favorite_empty)
        }

    }


}