package com.example.lab1

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class TipsAdapter(private val tipsList: List<Tip>, private val context: Context) :
    RecyclerView.Adapter<TipsAdapter.TipViewHolder>() {

    class TipViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: MaterialCardView = itemView.findViewById(R.id.cardView)
        val ivTipImage: ImageView = itemView.findViewById(R.id.iv_tip_image)
        val tvDay: TextView = itemView.findViewById(R.id.tv_day)
        val tvTitle: TextView = itemView.findViewById(R.id.tv_title)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_description)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TipViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tip, parent, false)
        return TipViewHolder(view)
    }

    override fun onBindViewHolder(holder: TipViewHolder, position: Int) {
        val tip = tipsList[position]

        holder.tvDay.text = "Day ${tip.day}"
        holder.tvTitle.text = tip.title
        holder.tvDescription.text = tip.shortDescription
        holder.ivTipImage.setImageResource(tip.imageResId)

        holder.cardView.setOnClickListener {
            val intent = Intent(context, DetailActivity::class.java).apply {
                putExtra("day", tip.day)
                putExtra("title", tip.title)
                putExtra("full_description", tip.fullDescription)
                putExtra("image_res", tip.imageResId)
            }
            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = tipsList.size
}