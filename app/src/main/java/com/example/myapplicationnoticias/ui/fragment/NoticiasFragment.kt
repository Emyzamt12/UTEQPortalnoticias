package com.example.myapplicationnoticias.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.myapplicationnoticias.R
import com.example.myapplicationnoticias.data.remote.UteqRepository
import com.example.myapplicationnoticias.ui.adapter.NoticiasAdapter
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class NoticiasFragment : Fragment() {

    private val repository = UteqRepository()
    private lateinit var adapter: NoticiasAdapter
    private lateinit var listView: ListView
    private lateinit var swipeRefresh: SwipeRefreshLayout
    private lateinit var layoutLoading: View
    private lateinit var layoutError: View
    private lateinit var txtErrorMessage: TextView
    private lateinit var btnRetry: MaterialButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        listView = view.findViewById(R.id.listView)
        swipeRefresh = view.findViewById(R.id.swipeRefresh)
        layoutLoading = view.findViewById(R.id.layoutLoading)
        layoutError = view.findViewById(R.id.layoutError)
        txtErrorMessage = view.findViewById(R.id.txtErrorMessage)
        btnRetry = view.findViewById(R.id.btnRetry)

        adapter = NoticiasAdapter(requireContext())
        listView.adapter = adapter

        swipeRefresh.setColorSchemeResources(R.color.uteq_green)
        swipeRefresh.setOnRefreshListener {
            loadData(isRefresh = true)
        }

        btnRetry.setOnClickListener {
            loadData(isRefresh = false)
        }

        loadData(isRefresh = false)
    }

    private fun loadData(isRefresh: Boolean) {
        if (!isRefresh) {
            layoutLoading.visibility = View.VISIBLE
            layoutError.visibility = View.GONE
        }

        lifecycleScope.launch {
            val result = repository.getNoticias()
            layoutLoading.visibility = View.GONE
            swipeRefresh.isRefreshing = false

            result.onSuccess { noticias ->
                if (noticias.isNotEmpty()) {
                    adapter.updateItems(noticias)
                    layoutError.visibility = View.GONE
                    listView.visibility = View.VISIBLE
                } else {
                    layoutError.visibility = View.VISIBLE
                    txtErrorMessage.text = getString(R.string.no_data)
                }
            }.onFailure { error ->
                layoutError.visibility = View.VISIBLE
                txtErrorMessage.text = error.localizedMessage ?: getString(R.string.error_loading)
            }
        }
    }
}