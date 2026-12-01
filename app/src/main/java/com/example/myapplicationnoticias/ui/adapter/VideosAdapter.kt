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
import com.example.myapplicationnoticias.data.model.VideoYoutube

class VideosAdapter(
    private val context: Context,
    private var items: List<VideoYoutube> = emptyList()
) : BaseAdapter() {

    fun updateItems(newItems: List<VideoYoutube>) {
        this.items = newItems
        notifyDataSetChanged()
    }

    override fun getCount(): Int = items.size

    override fun getItem(position: Int): VideoYoutube = items[position]

    override fun getItemId(position: Int): Long = items[position].displayId.takeIf { it != 0L } ?: position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val holder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_video, parent, false)
            holder = ViewHolder(
                imgPortada = view.findViewById(R.id.imgPortadaVideo),
                imgPlayOverlay = view.findViewById(R.id.imgPlayOverlay),
                txtTitulo = view.findViewById(R.id.txtTituloVideo),
                txtFecha = view.findViewById(R.id.txtFechaVideo),
                btnEnlace = view.findViewById(R.id.btnEnlaceVideo)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        val video = getItem(position)

        holder.txtTitulo.text = video.displayTitulo

        val fechaStr = video.displayFecha
        if (fechaStr.startsWith("Publicada el:")) {
            holder.txtFecha.text = fechaStr
        } else {
            holder.txtFecha.text = context.getString(R.string.fecha_publicada_format, fechaStr)
        }

        holder.btnEnlace.text = video.displayUrl

        Glide.with(context)
            .load(video.displayImagen)
            .placeholder(R.drawable.ic_placeholder)
            .error(R.drawable.ic_placeholder)
            .centerCrop()
            .into(holder.imgPortada)

        val openLinkAction = View.OnClickListener {
            val url = video.displayUrl
            if (url.isNotEmpty()) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                context.startActivity(intent)
            }
        }

        holder.btnEnlace.setOnClickListener(openLinkAction)
        holder.imgPortada.setOnClickListener(openLinkAction)
        holder.imgPlayOverlay.setOnClickListener(openLinkAction)
        view.setOnClickListener(openLinkAction)

        return view
    }

    private class ViewHolder(
        val imgPortada: ImageView,
        val imgPlayOverlay: ImageView,
        val txtTitulo: TextView,
        val txtFecha: TextView,
        val btnEnlace: TextView
    )
}