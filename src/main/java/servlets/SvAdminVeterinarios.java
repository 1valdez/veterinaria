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
import java.util.List;
import modelo.Veterinario;

/**
 *
 * @author IMANOL
 */
@WebServlet(name = "SvAdminVeterinarios", urlPatterns = {"/SvAdminVeterinarios"})
public class SvAdminVeterinarios extends HttpServlet {

    Controladora controladora = new Controladora();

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
        HttpSession miSesion = request.getSession();

        // Seguridad: Solo admin
        String userType = (String) miSesion.getAttribute("user_type");
        if (!"admin".equalsIgnoreCase(userType)) {
            response.sendRedirect("index.jsp");
            return;
        }

        // Acciones (eliminar por ahora)
        String action = request.getParameter("action");
        String idVetStr = request.getParameter("id");

        if (action != null && idVetStr != null) {
            //Eliminar
            try {
                int idVet = Integer.parseInt(idVetStr);

                if ("eliminar".equalsIgnoreCase(action)) {
                    controladora.eliminarVeterinario(idVet);
                    miSesion.setAttribute("mensajeAdmin", "Veterinario N° " + idVet + " eliminado.");
                }

                if ("editar".equalsIgnoreCase(action)) {
                    Veterinario vet = controladora.buscarVeterinario(idVet);

                    miSesion.setAttribute("vetEditar", vet);
                    response.sendRedirect("editarVeterinario.jsp");
                    return;
                }

            } catch (Exception e) {
                miSesion.setAttribute("errorAdmin", "Error: " + e.getMessage());
            }
        }

        // Cargar veterinarios
        try {
            List<Veterinario> listaVets = controladora.listarVeterinarios();
            miSesion.setAttribute("listaVeterinarios", listaVets);
            response.sendRedirect("verVeterinarios.jsp");
        } catch (Exception e) {
            miSesion.setAttribute("errorAdmin", "Error al cargar veterinarios.");
            response.sendRedirect("dashboard.jsp");
        }

    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession();
        String action = request.getParameter("action");

        try {
            if ("crear".equalsIgnoreCase(action)) {

                Veterinario v = new Veterinario();
                v.setNombre(request.getParameter("nombre"));
                v.setEspecialidad(request.getParameter("especialidad"));
                v.setMatricula(request.getParameter("matricula"));
                v.setTelefono(request.getParameter("telefono"));

                controladora.crearVeterinario(v);
                sesion.setAttribute("mensajeAdmin", "Veterinario creado correctamente");

            } else if ("editar".equalsIgnoreCase(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                Veterinario v = controladora.buscarVeterinario(id);
                v.setNombre(request.getParameter("nombre"));
                v.setEspecialidad(request.getParameter("especialidad"));
                v.setMatricula(request.getParameter("matricula"));
                v.setTelefono(request.getParameter("telefono"));

                controladora.editarVeterinario(v);
                sesion.setAttribute("mensajeAdmin", "Veterinario actualizado.");

            }

            response.sendRedirect("SvAdminVeterinarios");

        } catch (Exception e) {
            sesion.setAttribute("errorAdmin", "Error: " + e.getMessage());
            response.sendRedirect("SvAdminVeterinarios");
        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
