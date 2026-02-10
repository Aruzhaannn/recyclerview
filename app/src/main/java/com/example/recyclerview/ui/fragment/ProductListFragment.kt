package com.example.recyclerview.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.recyclerview.R
import com.example.recyclerview.adapter.ProductAdapter
import com.example.recyclerview.viewmodel.ProductViewModel
import com.example.recyclerview.model.Product
import com.google.android.material.button.MaterialButton

/**
 * Fragment для отображения каталога гаджетов
 */
class ProductListFragment : Fragment() {

    private val viewModel: ProductViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ProductAdapter
    private lateinit var tvCount: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_product_list, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        tvCount = view.findViewById(R.id.tvCount)
        setupRecyclerView(view)
        setupFilters(view)
        observeViewModel()
    }

    private fun setupRecyclerView(view: View) {
        recyclerView = view.findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        
        adapter = ProductAdapter(emptyList()) { product ->
            showProductDetailsDialog(product)
        }
        recyclerView.adapter = adapter
    }

    private fun setupFilters(view: View) {
        view.findViewById<MaterialButton>(R.id.btnSortPrice).setOnClickListener {
            viewModel.filterByPrice()
        }
        view.findViewById<MaterialButton>(R.id.btnSortRating).setOnClickListener {
            viewModel.filterByRating()
        }
        view.findViewById<MaterialButton>(R.id.btnReset).setOnClickListener {
            viewModel.resetFilter()
        }
    }

    private fun observeViewModel() {
        viewModel.products.observe(viewLifecycleOwner) { products ->
            adapter.updateList(products)
            tvCount.text = "Devices found: ${products.size}"
        }
    }

    private fun showProductDetailsDialog(product: Product) {
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_product_details, null)

        dialogView.findViewById<TextView>(R.id.dialogHeader).text = "Product Details"
        dialogView.findViewById<TextView>(R.id.dialogTitle).text = product.title
        dialogView.findViewById<TextView>(R.id.dialogInstructor).text = "Brand: ${product.brand}"
        dialogView.findViewById<TextView>(R.id.dialogDuration).text = "Specs: ${product.specs}"
        dialogView.findViewById<TextView>(R.id.dialogPrice).text = "Price: $${String.format("%.2f", product.price)}"
        dialogView.findViewById<TextView>(R.id.dialogRating).text = "Rating: ${product.rating}/5.0"
        dialogView.findViewById<TextView>(R.id.dialogStudents).text = "In stock: ${product.stockCount}"
        dialogView.findViewById<TextView>(R.id.dialogDescription).text = product.description

        val dialog = AlertDialog.Builder(requireContext(), R.style.RoundedCornersDialog)
            .setView(dialogView)
            .create()

        dialogView.findViewById<MaterialButton>(R.id.btnCancel).text = "Close"
        dialogView.findViewById<MaterialButton>(R.id.btnCancel).setOnClickListener {
            dialog.dismiss()
        }

        dialogView.findViewById<MaterialButton>(R.id.btnEnroll).text = "Buy Now"
        dialogView.findViewById<MaterialButton>(R.id.btnEnroll).setOnClickListener {
            Toast.makeText(requireContext(), "Added to cart!", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}
