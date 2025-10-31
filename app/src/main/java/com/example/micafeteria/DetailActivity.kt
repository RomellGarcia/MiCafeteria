package com.example.micafeteria

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.micafeteria.Contrato.DetailContract
import com.example.micafeteria.Modelo.CafeVariedades
import com.example.micafeteria.Modelo.VariedadCafe
import com.example.micafeteria.Presentadores.DetailPresenter

class DetailActivity : AppCompatActivity(), DetailContract.View {

    private lateinit var presenter: DetailContract.Presenter
    private lateinit var tvNombre: TextView
    private lateinit var tvDescripcion: TextView
    private lateinit var tvPrecio: TextView
    private lateinit var tvStock: TextView
    private lateinit var etCantidad: EditText
    private lateinit var tvError: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        initViews()
        setupPresenter()
        setupListeners()

        val cafeId = intent.getIntExtra("CAFE_ID", -1)
        if (cafeId != -1) {
            presenter.cargarDetallesCafe(cafeId)
        }
    }

    private fun initViews() {
        tvNombre = findViewById(R.id.tvNombre)
        tvDescripcion = findViewById(R.id.tvDescripcion)
        tvPrecio = findViewById(R.id.tvPrecio)
        tvStock = findViewById(R.id.tvStock)
        etCantidad = findViewById(R.id.etCantidad)
        tvError = findViewById(R.id.tvError)
        tvTotal = findViewById(R.id.tvTotal)
        btnVolver = findViewById(R.id.btnVolver)
    }

    private fun setupPresenter() {
        val repository = CafeVariedades()
        presenter = DetailPresenter(this, repository)
    }

    private fun setupListeners() {
        etCantidad.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presenter.onCantidadCambiada(cantidad)
            }
        })
        btnVolver.setOnClickListener {
            presenter.onVolverClicked()
        }
    }

    override fun mostrarDetallesCafe(cafe: VariedadCafe) {
        tvNombre.text = cafe.nombre
        tvDescripcion.text = cafe.descripcion
        tvPrecio.text = "Precio: $${String.format("%.2f", cafe.precio)}"
        tvStock.text = "Stock disponible: ${cafe.stock}"
    }

    override fun mostrarTotalAPagar(total: Float) {
        tvTotal.text = "$${String.format("%.2f", total)}"
        tvTotal.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
    }

    override fun mostrarErrorStock(mensaje: String) {
        tvError.text = mensaje
        tvError.visibility = View.VISIBLE
        tvTotal.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
    }

    override fun ocultarErrorStock() {
        tvError.visibility = View.GONE
    }

    override fun limpiarTotal() {
        tvTotal.text = "$0.00"
        tvTotal.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
    }

    override fun volverAPantallaPrincipal() {
        finish()
    }
}