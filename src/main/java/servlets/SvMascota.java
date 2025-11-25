/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package servlets;

import controlador.Controladora;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Mascota;

/**
 *
 * @author antho
 */
@WebServlet(name = "SvMascota", urlPatterns = {"/SvMascota"})
public class SvMascota extends HttpServlet {

    Controladora controladora = new Controladora();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Simplemente redirige a la página de formulario (para GET)
        response.sendRedirect("registrarMascota.jsp");
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession miSesion = request.getSession();
        Integer idCliente = (Integer) miSesion.getAttribute("idClienteLogueado");

        // Seguridad: Si no hay ID de cliente, redirigir al login
        if (idCliente == null) { 
            response.sendRedirect("login.jsp"); 
            return;
        }

        try {
            // 1. Recoger y Parsear datos del formulario
            String nombre = request.getParameter("nombreMascota");
            String tipo = request.getParameter("tipo"); 
            String raza = request.getParameter("raza");
            String color = request.getParameter("color");
            String fechaNacimientoStr = request.getParameter("fechaNacimiento");
            
            Date fechaNacimiento = new SimpleDateFormat("yyyy-MM-dd").parse(fechaNacimientoStr);

            // 2. Crear objeto Mascota y asignar atributos
            Mascota mascota = new Mascota();
            mascota.setNombre(nombre);
            mascota.setEspecie(tipo); 
            mascota.setRaza(raza);
            mascota.setColor(color);
            mascota.setFechaNacimiento(fechaNacimiento);
            
            // 3. Persistir (La Controladora asigna el dueño y guarda)
            controladora.crearMascota(mascota, idCliente.intValue());

            // 4. Éxito: Redirigir al perfil.jsp con mensaje
            // La recarga del perfil.jsp forzará a la Controladora a ejecutar el JPQL y traer la nueva lista.
            miSesion.setAttribute("mensajeExito", "¡Mascota registrada con éxito!");
            response.sendRedirect("perfil.jsp"); 

        } catch (Exception e) {
            // 5. Fallo: Volver al formulario con mensaje de error
            // IMPORTANTE: Si el error es de persistencia (JPA), debes reiniciar el servidor.
            request.setAttribute("error", "Error al registrar la mascota: " + e.getMessage());
            request.getRequestDispatcher("registrarMascota.jsp").forward(request, response);
        }
    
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
