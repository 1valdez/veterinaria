/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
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
import java.util.logging.Level;
import java.util.logging.Logger;
import modelo.Cliente;
import modelo.Mascota;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author antho
 */
@WebServlet(name = "SvAdminClientes", urlPatterns = {"/SvAdminClientes"})
public class SvAdminClientes extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    Controladora controladora = new Controladora();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession miSesion = request.getSession();
        String userType = (String) miSesion.getAttribute("user_type");

        // 1. Seguridad: Solo Administrador
        if (!"admin".equalsIgnoreCase(userType)) {
            response.sendRedirect("index.jsp");
            return;
        }

        String action = request.getParameter("action");
        String idStr = request.getParameter("id");

        if (action != null && idStr != null) {
            try {
                int idCli = Integer.parseInt(idStr);

                if ("eliminar".equalsIgnoreCase(action)) {

                    controladora.eliminarCliente(idCli);

                    miSesion.setAttribute("mensajeAdmin", "Cliente #" + idCli + " eliminado correctamente.");

                } else if ("editar".equalsIgnoreCase(action)) {

                    Cliente cli = controladora.traerCliente(idCli);

                    miSesion.setAttribute("clienteEditar", cli);

                    response.sendRedirect("editarCliente.jsp");
                    return;
                }

            } catch (Exception e) {
                miSesion.setAttribute("errorAdmin", "Error: " + e.getMessage());
            }
        }

        // ---- Cargar lista de clientes ----
        try {
            List<Cliente> lista = controladora.listarTodosLosClientes();
            miSesion.setAttribute("listaClientes", lista);
            response.sendRedirect("verClientes.jsp");

        } catch (Exception e) {
            miSesion.setAttribute("errorAdmin", "Error al cargar clientes.");
            response.sendRedirect("dashboard.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession sesion = request.getSession();
        String action = request.getParameter("action");

        try {
            if ("crear".equalsIgnoreCase(action)) {

                Cliente cli = new Cliente();
                cli.setDni(request.getParameter("dni"));
                cli.setNombre(request.getParameter("nombre"));
                cli.setApellido(request.getParameter("apellido"));
                cli.setTelefono(request.getParameter("telefono"));
                cli.setDireccion(request.getParameter("direccion"));
                cli.setEmail(request.getParameter("email"));
                cli.setPassword(request.getParameter("password"));
                cli.setGenero(request.getParameter("genero"));
                cli.setUserType("cliente");

                controladora.crearCliente(cli);
                sesion.setAttribute("mensajeAdmin", "Cliente creado correctamente.");

            } else if ("editar".equalsIgnoreCase(action)) {

                int id = Integer.parseInt(request.getParameter("id"));

                Cliente cli = controladora.traerCliente(id);

                cli.setDni(request.getParameter("dni"));
                cli.setNombre(request.getParameter("nombre"));
                cli.setApellido(request.getParameter("apellido"));
                cli.setTelefono(request.getParameter("telefono"));
                cli.setDireccion(request.getParameter("direccion"));
                cli.setEmail(request.getParameter("email"));
                cli.setGenero(request.getParameter("genero"));

                controladora.editarCliente(cli);
                sesion.setAttribute("mensajeAdmin", "Cliente actualizado correctamente.");
            }

            response.sendRedirect("SvAdminClientes");

        } catch (Exception e) {
            sesion.setAttribute("errorAdmin", "Error: " + e.getMessage());
            response.sendRedirect("SvAdminClientes");
        }

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
