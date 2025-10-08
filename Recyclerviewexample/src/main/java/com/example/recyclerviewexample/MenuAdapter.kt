package com.example.recyclerviewexample

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView

class MenuAdapter(
    private var items: ArrayList<MenuItem>,
    private val listener: OnClickListener
) : RecyclerView.Adapter<MenuAdapter.MenuViewHolder>() {

    private var oldMenuItemList = emptyList<MenuItem>()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MenuViewHolder {
        // for inflating the layout
        val view= LayoutInflater.from(parent.context)
            .inflate(R.layout.recycler_view_row,parent,false)

        return MenuViewHolder(view)
    }

    //for the values of list items, relate them to views
    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        //assign values to the views created in the recycler_view_row layout file
        //based on the position of the recycler view
        val item=items[position]

        holder.textView1.text=item.title
        holder.textView2.text=item.subtitle1
        holder.textView3.text=item.subtitle2
        holder.imageView.setImageResource(item.image)
    }

    override fun getItemCount(): Int {
        //number of items to be displayed
        return items.size
    }

    inner class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView), View.OnClickListener {
        //store views of the row in variables
        val imageView: ImageView=itemView.findViewById(R.id.imageView)
        val textView1: TextView=itemView.findViewById(R.id.textView1)
        val textView2: TextView=itemView.findViewById(R.id.textView2)
        val textView3: TextView=itemView.findViewById(R.id.textView3)

        init {
            //onclick listener for the whole view
            itemView.setOnClickListener(this)
        }

        override fun onClick(v: View?) {
            val position=bindingAdapterPosition
            if(position!= RecyclerView.NO_POSITION){
                //make sure the position is valid
                listener.onItemClick(position)
            }
        }
    }

    interface OnClickListener{
        fun onItemClick(position: Int)
    }


    //diffutil
    fun setData(newMenuItemList : List<MenuItem>){
        val diffUtil = MyDiffUtil(oldList=items, newList = newMenuItemList)
        val diffResults = DiffUtil.calculateDiff(diffUtil)
        items= ArrayList(newMenuItemList)//new instance
        diffResults.dispatchUpdatesTo(this)//sends update instructions

    }

}