package com.example.micafeteria.Contrato

interface MainContract {
    interface View {
        fun mostrarCafesEnSpinner(nombresCafes: List<String>)
        fun navegarADetalles(idCafe: Int)
        fun mostrarError(mensaje: String)
    }

    interface Presenter {
        fun cargarCafes()
        fun onCafeSeleccionado(posicion: Int)
        fun onVerDetallesClicked()
    }
}