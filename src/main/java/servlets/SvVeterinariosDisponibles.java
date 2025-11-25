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
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import modelo.Veterinario;
import com.google.gson.Gson;

/**
 *
 * @author IMANOL
 */

@WebServlet(name = "SvVeterinariosDisponibles", urlPatterns = {"/SvVeterinariosDisponibles"})
public class SvVeterinariosDisponibles extends HttpServlet {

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
        response.setContentType("text/html;charset=UTF-8");
        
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
        String fechaStr = request.getParameter("fecha");
        String hora = request.getParameter("hora");

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (fechaStr == null || fechaStr.isEmpty() || hora == null || hora.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"error\": \"Debe proporcionar fecha y hora\"}");
            return;
        }

        try {
            Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);

            // Consultar veterinarios disponibles
            List<Veterinario> disponibles = controladora.listarVeterinariosDisponibles(fecha, hora);

            // Construcción manual del JSON
            StringBuilder json = new StringBuilder("[");
            for (int i = 0; i < disponibles.size(); i++) {
                Veterinario v = disponibles.get(i);

                json.append("{")
                    .append("\"idVeterinario\": ").append(v.getIdVeterinario()).append(",")
                    .append("\"nombre\": \"").append(v.getNombre()).append("\"")
                    .append("}");

                if (i < disponibles.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");

            response.getWriter().print(json.toString());

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter()
                    .write("{\"error\": \"Error al consultar veterinarios: " + e.getMessage() + "\"}");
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
