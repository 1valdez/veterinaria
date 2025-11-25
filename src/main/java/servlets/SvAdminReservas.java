package servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import controlador.Controladora;
import java.util.List;
import modelo.Reserva;

@WebServlet(name = "SvAdminReservas", urlPatterns = {"/SvAdminReservas"})
public class SvAdminReservas extends HttpServlet {

    Controladora controladora = new Controladora();

    // GET: Carga el listado de reservas (Implementado en la respuesta anterior)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession miSesion = request.getSession();

        String userType = (String) miSesion.getAttribute("user_type");

        // 🔥 DEBUG: SABER SI LA SESIÓN LLEGA VACÍA O NO
        System.out.println("DEBUG-SvAdminReservas => USER TYPE = " + userType);

        // 🚨 Seguridad: Solo admins
        if (!"admin".equalsIgnoreCase(userType)) {
            System.out.println("DEBUG-SvAdminReservas => NO ES ADMIN. REDIRIGIENDO...");
            response.sendRedirect("index.jsp");
            return;
        }

        // ---------------- Acciones: aprobar / eliminar ----------------
        String action = request.getParameter("action");
        String idReservaStr = request.getParameter("id");
        int idReserva = -1;

        if (idReservaStr != null && !idReservaStr.isEmpty()) {
            try {
                idReserva = Integer.parseInt(idReservaStr);

                if ("eliminar".equalsIgnoreCase(action)) {
                    controladora.eliminarReserva(idReserva);
                    miSesion.setAttribute("mensajeAdmin", "Reserva N° " + idReserva + " ha sido ELIMINADA.");

                } else if ("aprobar".equalsIgnoreCase(action)) {
                    controladora.confirmarReserva(idReserva);
                    miSesion.setAttribute("mensajeAdmin", "Reserva N° " + idReserva + " ha sido APROBADA.");
                }

            } catch (Exception e) {
                miSesion.setAttribute("errorAdmin", "Error al procesar la acción: " + e.getMessage());
            }
        }

        // -------- Cargar lista de reservas --------
        try {
            List<Reserva> listaReservas = controladora.listarTodasLasReservas();

            miSesion.setAttribute("listaReservasAdmin", listaReservas);

            response.sendRedirect("verReservas.jsp");

        } catch (Exception e) {
            miSesion.setAttribute("errorAdmin", "Error al cargar las reservas: " + e.getMessage());
            response.sendRedirect("dashboard.jsp");
        }
    }

    // POST: Confirma y gestiona la Reserva
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        /*
        HttpSession miSesion = request.getSession();
        String userType = (String) miSesion.getAttribute("user_type");

        // Seguridad: Solo Administrador
        if (!"admin".equalsIgnoreCase(userType)) {
            response.sendRedirect("index.jsp");
            return;
        }

        String idReservaStr = request.getParameter("idReserva");

        if (idReservaStr == null) {
            miSesion.setAttribute("errorAdmin", "ID de reserva faltante.");
            response.sendRedirect("SvAdminReservas");
            return;
        }

        try {
            int idReserva = Integer.parseInt(idReservaStr);

            // 1. Ejecutar Lógica de Confirmación (Actualiza el estado a "Confirmada")
            controladora.confirmarReserva(idReserva);

            // 2. Éxito: Guardar mensaje y forzar recarga del listado
            miSesion.setAttribute("mensajeAdmin", "Reserva N° " + idReserva + " ha sido APROBADA con éxito.");

            // Redirige al doGet de este mismo Servlet para que cargue la lista actualizada
            response.sendRedirect("SvAdminReservas");

        } catch (NumberFormatException e) {
            miSesion.setAttribute("errorAdmin", "ID de reserva inválida.");
            response.sendRedirect("SvAdminReservas");
        } catch (Exception e) {
            miSesion.setAttribute("errorAdmin", "Error al procesar la confirmación: " + e.getMessage());
            response.sendRedirect("SvAdminReservas");
        }*/
    }
}
