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
import com.example.myapplicationnoticias.data.model.Noticia

class NoticiasAdapter(
    private val context: Context,
    private var items: List<Noticia> = emptyList()
) : BaseAdapter() {

    fun updateItems(newItems: List<Noticia>) {
        this.items = newItems
        notifyDataSetChanged()
    }

    override fun getCount(): Int = items.size

    override fun getItem(position: Int): Noticia = items[position]

    override fun getItemId(position: Int): Long = items[position].displayId.takeIf { it != 0L } ?: position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_noticia, parent, false)
            holder = ViewHolder(
                imgPortada = view.findViewById(R.id.imgPortadaNoticia),
                txtCategoria = view.findViewById(R.id.txtCategoriaNoticia),
                txtTitulo = view.findViewById(R.id.txtTituloNoticia),
                txtFecha = view.findViewById(R.id.txtFechaNoticia),
                btnEnlace = view.findViewById(R.id.btnEnlaceNoticia)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val noticia = getItem(position)

        holder.txtCategoria.text = noticia.displayCategoria
        holder.txtTitulo.text = noticia.displayTitulo

        val fechaStr = noticia.displayFecha
        if (fechaStr.startsWith("Publicada el:")) {
            holder.txtFecha.text = fechaStr
        } else {
            holder.txtFecha.text = context.getString(R.string.fecha_publicada_format, fechaStr)
        }

        holder.btnEnlace.text = noticia.displayUrl

        Glide.with(context)
            .load(noticia.displayImagen)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_placeholder)
            .centerCrop()
            .into(holder.imgPortada)

        val openLinkAction = View.OnClickListener {
            val url = noticia.displayUrl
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
        val txtCategoria: TextView,
        val txtTitulo: TextView,
        val txtFecha: TextView,
        val btnEnlace: TextView
    )
}