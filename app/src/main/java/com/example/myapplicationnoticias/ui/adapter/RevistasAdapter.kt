package com.example.myapplicationnoticias.ui.adapter

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.example.myapplicationnoticias.R
import com.example.myapplicationnoticias.data.model.Revista

class RevistasAdapter(
    private val context: Context,
    private var items: List<Revista> = emptyList()
) : BaseAdapter() {

    fun updateItems(newItems: List<Revista>) {
        this.items = newItems
        notifyDataSetChanged()
    }

    override fun getCount(): Int = items.size

    override fun getItem(position: Int): Revista = items[position]

    override fun getItemId(position: Int): Long = items[position].displayId.takeIf { it != 0L } ?: position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_revista, parent, false)
            holder = ViewHolder(
                imgPortada = view.findViewById(R.id.imgPortadaRevista),
                txtTitulo = view.findViewById(R.id.txtTituloRevista),
                txtAnio = view.findViewById(R.id.txtAnioRevista),
                txtMes = view.findViewById(R.id.txtMesRevista),
                btnEnlace = view.findViewById(R.id.btnEnlaceRevista)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val revista = getItem(position)

        holder.txtTitulo.text = revista.displayTitulo
        holder.txtAnio.text = context.getString(R.string.anio_format, revista.displayAnio)
        holder.txtMes.text = context.getString(R.string.mes_format, revista.displayMes)
        holder.btnEnlace.text = revista.displayUrl

        Glide.with(context)
            .load(revista.displayImagen)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_placeholder)
            .centerCrop()
            .into(holder.imgPortada)

        val openLinkAction = View.OnClickListener {
            val url = revista.displayUrl
            if (url.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                context.startActivity(intent)
            }
        }

        holder.btnEnlace.setOnClickListener(openLinkAction)
        holder.imgPortada.setOnClickListener(openLinkAction)
        view.setOnClickListener(openLinkAction)

        return view
    }

    private class ViewHolder(
        val imgPortada: ImageView,
        val txtTitulo: TextView,
        val txtAnio: TextView,
        val txtMes: TextView,
        val btnEnlace: TextView
    )
}