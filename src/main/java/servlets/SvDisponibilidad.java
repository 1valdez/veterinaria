package servlets;

import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import controlador.Controladora;

// IMPORTANTE: Este Servlet NO usa doGet/doPost; actúa como una API RESTful
@WebServlet(name = "SvDisponibilidad", urlPatterns = {"/api/disponibilidad"})
public class SvDisponibilidad extends HttpServlet {

    Controladora controladora = new Controladora();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fechaStr = request.getParameter("fecha");

        // Configurar la respuesta como JSON
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (fechaStr == null || fechaStr.isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            response.getWriter().write("{\"error\": \"Debe proporcionar una fecha.\"}");
            return;
        }

        try {
            // 1. Lógica para obtener las horas OCUPADAS de la base de datos
            // Necesitas añadir un método en Controladora que use un JPQL para buscar por fecha
            List<String> horasOcupadas = controladora.obtenerHorasOcupadas(fechaStr);

            // 2. Formatear la respuesta JSON
            // (Ejemplo simple: Convertir la lista de Strings a un array JSON)
            String jsonResponse = "[";
            for (int i = 0; i < horasOcupadas.size(); i++) {
                jsonResponse += "\"" + horasOcupadas.get(i) + "\"";
                if (i < horasOcupadas.size() - 1) {
                    jsonResponse += ",";
                }
            }
            jsonResponse += "]";

            response.getWriter().write(jsonResponse);

        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            response.getWriter().write("{\"error\": \"Error interno al consultar disponibilidad.\"}");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
