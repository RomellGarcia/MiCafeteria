package com.example.micafeteria.Contrato

import com.example.micafeteria.Modelo.VariedadCafe

interface DetailContract {
    interface View {
        fun mostrarDetallesCafe(cafe: VariedadCafe)
        fun mostrarTotalAPagar(total: Float)
        fun mostrarErrorStock(mensaje: String)
        fun ocultarErrorStock()
        fun limpiarTotal()
        fun volverAPantallaPrincipal()
    }

    interface Presenter {
        fun cargarDetallesCafe(id: Int)
        fun onCantidadCambiada(cantidad: Int)
        fun onVolverClicked()
    }
}