package com.example.recyclerviewexample

import androidx.recyclerview.widget.DiffUtil

class MyDiffUtil(
    private val oldList: List<MenuItem>,
    private val newList: List<MenuItem>
) : DiffUtil.Callback() {
    override fun getOldListSize(): Int {
        return oldList.size
    }

    override fun getNewListSize(): Int {
        return newList.size
    }

    override fun areItemsTheSame(
        oldItemPosition: Int,
        newItemPosition: Int
    ): Boolean {
        return oldList[oldItemPosition].title==newList[newItemPosition].title
    }

    override fun areContentsTheSame(
        oldItemPosition: Int,
        newItemPosition: Int
    ): Boolean {
        return when {
            oldList[oldItemPosition].title != newList[newItemPosition].title -> {
                false
            }
            oldList[oldItemPosition].subtitle1 != newList[newItemPosition].subtitle1 -> {
                false
            }
            oldList[oldItemPosition].subtitle2 != newList[newItemPosition].subtitle2 -> {
                false
            }
            else -> {
                true
            }
        }
    }

}