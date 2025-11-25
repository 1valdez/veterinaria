/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import controlador.Controladora;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import modelo.Mascota;
import modelo.Veterinario;

/**
 *
 * @author IMANOL
 */
@WebServlet(name = "MostrarFormularioCita", urlPatterns = {"/SvMostrarFormularioCita"})
public class SvMostrarFormularioCita extends HttpServlet {

    Controladora control= new Controladora();
    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession sesion = request.getSession();
        Integer idCliente = (Integer) sesion.getAttribute("idClienteLogueado");

        if (idCliente == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // 🐶 1. Traer mascotas del cliente
            List<Mascota> mascotas = control.obtenerMascotasCliente(idCliente);
            request.setAttribute("mascotas", mascotas);

            // ⏰ 2. Definir lista básica de horarios (puedes cambiar o traer de BD)
            List<String> horasDisponibles = Arrays.asList(
                    "09:00", "10:00", "11:00", "15:00", "16:00", "17:00"
            );
            request.setAttribute("horasDisponibles", horasDisponibles);

            // 👩‍⚕️ 3. Obtener veterinarios disponibles
            String fechaStr = request.getParameter("fechaCita");
            String hora = request.getParameter("horaCita");

            if (fechaStr != null && hora != null && !fechaStr.isEmpty() && !hora.isEmpty()) {
                Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);
                List<Veterinario> veterinarios = control.listarVeterinariosDisponibles(fecha, hora);
                request.setAttribute("veterinarios", veterinarios);
            } else {
                // Si aún no eligió fecha y hora, se muestran todos
                request.setAttribute("veterinarios", control.listarVeterinarios());
            }

            // 🧭 4. Redirigir al JSP
            request.getRequestDispatcher("generarCita.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            sesion.setAttribute("errorGrave", "Error al cargar el formulario de cita: " + e.getMessage());
            response.sendRedirect("index.jsp");
        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
