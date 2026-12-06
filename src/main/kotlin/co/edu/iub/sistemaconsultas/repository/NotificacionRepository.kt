package co.edu.iub.sistemaconsultas.repository

import co.edu.iub.sistemaconsultas.model.Notificacion
import co.edu.iub.sistemaconsultas.model.Usuario
import org.springframework.data.jpa.repository.JpaRepository

interface NotificacionRepository: JpaRepository<Notificacion, Long> {
    fun findAllByDestinatarioOrderByFechaCreacionDesc(
        destinatario: Usuario
    ): List<Notificacion>

    fun countByDestinatarioAndLeidaFalse(
        destinatario: Usuario
    ): Long
}
