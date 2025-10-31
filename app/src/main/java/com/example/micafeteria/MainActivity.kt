package com.example.micafeteria

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.micafeteria.Contrato.MainContract
import com.example.micafeteria.Modelo.CafeVariedades
import com.example.micafeteria.Presentadores.MainPresenter

class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var presenter: MainContract.Presenter
    private lateinit var spinnerCafes: Spinner
    private lateinit var btnVerDetalles: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupPresenter()
        setupListeners()

        presenter.cargarCafes()
    }

    private fun initViews() {
        spinnerCafes = findViewById(R.id.spinnerCafes)
        btnVerDetalles = findViewById(R.id.btnVerDetalles)
    }

    private fun setupPresenter() {
        val repository = CafeVariedades()
        presenter = MainPresenter(this, repository)
    }

    private fun setupListeners() {
        spinnerCafes.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presenter.onCafeSeleccionado(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnVerDetalles.setOnClickListener {
            presenter.onVerDetallesClicked()
        }
    }

    override fun mostrarCafesEnSpinner(nombresCafes: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombresCafes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCafes.adapter = adapter
    }

    override fun navegarADetalles(idCafe: Int) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra("CAFE_ID", idCafe)
        }
        startActivity(intent)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }
}