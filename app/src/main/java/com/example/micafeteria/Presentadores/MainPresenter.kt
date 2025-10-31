package com.example.micafeteria.Presentadores

import com.example.micafeteria.Contrato.MainContract
import com.example.micafeteria.Modelo.CafeVariedades
import com.example.micafeteria.Modelo.VariedadCafe

class MainPresenter(private val view: MainContract.View, private val repository: CafeVariedades) : MainContract.Presenter {

    private var cafes: List<VariedadCafe> = emptyList()
    private var cafeSeleccionado: VariedadCafe? = null

    override fun cargarCafes() {
        cafes = repository.obtenerVariedadesDeCafe()
        val nombresCafes = cafes.map { it.nombre }
        view.mostrarCafesEnSpinner(nombresCafes)
    }

    override fun onCafeSeleccionado(posicion: Int) {
        if (posicion in cafes.indices) {
            cafeSeleccionado = cafes[posicion]
        }
    }

    override fun onVerDetallesClicked() {
        cafeSeleccionado?.let {
            view.navegarADetalles(it.id)
        } ?: run {
            view.mostrarError("Por favor selecciona un café")
        }
    }
}