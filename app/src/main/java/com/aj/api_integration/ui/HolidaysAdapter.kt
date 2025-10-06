package com.aj.api_integration.ui


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.aj.api_integration.R
import com.aj.api_integration.model.Holiday

class HolidaysAdapter(
    private val items: MutableList<Holiday> = mutableListOf()
) : RecyclerView.Adapter<HolidaysAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val name: TextView = v.findViewById(R.id.tvName)
        val date: TextView = v.findViewById(R.id.tvDate)
        val desc: TextView = v.findViewById(R.id.tvDesc)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_holiday, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(h: VH, pos: Int) {
        val item = items[pos]
        h.name.text = item.name ?: "(Unnamed)"
        h.date.text = item.date?.iso ?: ""
        h.desc.text = item.description ?: ""
    }

    override fun getItemCount() = items.size

    fun setData(newItems: List<Holiday>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }
}