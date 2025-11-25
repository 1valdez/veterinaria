
package servlets;

import controlador.Controladora;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Reserva;


@WebServlet(name = "SvHistorial", urlPatterns = {"/SvHistorial"})
public class SvHistorial extends HttpServlet {

    Controladora controladora = new Controladora();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession miSesion = request.getSession();
        Integer idCliente = (Integer) miSesion.getAttribute("idClienteLogueado"); 

        if (idCliente == null) {
            response.sendRedirect("login.jsp"); 
            return;
        }

        try {
            // 1. Lógica para obtener todas las reservas del cliente
            // Nota: Este método debe ser implementado en Controladora y Persistencia.
            List<Reserva> listaReservas = controladora.traerReservasPorCliente(idCliente);
            
            // 2. Guardar la lista en la sesión para que la vista JSP la use
            // Usamos la sesión porque las listas suelen ser pesadas y se acceden en varias vistas.
            miSesion.setAttribute("citasCliente", listaReservas);
            
            // 3. Redirigir a la vista que mostrará los datos
            response.sendRedirect("verHistorial.jsp");

        } catch (Exception e) {
            // Manejo de error (ej: fallo de BD)
            miSesion.setAttribute("errorGrave", "Error al cargar el historial: " + e.getMessage());
            response.sendRedirect("perfil.jsp"); 
        }
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
