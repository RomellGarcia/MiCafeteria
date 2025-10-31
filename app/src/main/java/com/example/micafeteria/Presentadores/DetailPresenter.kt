package com.example.micafeteria.Presentadores

import com.example.micafeteria.Contrato.DetailContract
import com.example.micafeteria.Modelo.CafeVariedades
import com.example.micafeteria.Modelo.VariedadCafe

class DetailPresenter(private val view: DetailContract.View, private val repository: CafeVariedades) : DetailContract.Presenter {

    private var cafe: VariedadCafe? = null

    override fun cargarDetallesCafe(id: Int) {
        cafe = repository.obtenerCafePorId(id)
        cafe?.let {
            view.mostrarDetallesCafe(it)
        } ?: run {
        }
    }

    override fun onCantidadCambiada(cantidad: Int) {
        val cafeActual = cafe ?: return

        if (cantidad <= 0) {
            view.limpiarTotal()
            view.ocultarErrorStock()
            return
        }

        if (cantidad > cafeActual.stock) {
            view.mostrarErrorStock("Stock insuficiente. Máximo: ${cafeActual.stock}")
            view.mostrarTotalAPagar(0.0f)
        } else {
            view.ocultarErrorStock()
            val total = cantidad * cafeActual.precio
            view.mostrarTotalAPagar(total)
        }
    }

    override fun onVolverClicked() {
        view.volverAPantallaPrincipal()
    }
}