package servlets;

import controlador.Controladora;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import controlador.Controladora;
import jakarta.servlet.http.HttpSession;
import modelo.Cliente;
import modelo.Administrador;

@WebServlet(name = "SvIniciarSesion", urlPatterns = {"/SvIniciarSesion"})
public class SvIniciarSesion extends HttpServlet {

    Controladora controladora = new Controladora();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 1. INTENTAR VALIDAR COMO CLIENTE
        Cliente cliente = controladora.validarCliente(email, password);
        
        if (cliente != null) {
            HttpSession mysession = request.getSession(true);

            // 🚨 Asegúrate de que esta línea esté presente:
            mysession.setAttribute("email", cliente.getEmail());

            // Y estas líneas también para los demás datos:
            mysession.setAttribute("idClienteLogueado", cliente.getIdCliente());
            mysession.setAttribute("nombre_cliente", cliente.getNombre());
            mysession.setAttribute("user_type", "USER");

            response.sendRedirect("index.jsp");
            return;
        }

        // 2. INTENTAR VALIDAR COMO ADMINISTRADOR
        Administrador admin = controladora.validarAdministrador(email, password);

        if (admin != null) {
            HttpSession mysession = request.getSession(true);

            // Guardamos las IDs y el email
            mysession.setAttribute("idAdminLogueado", admin.getIdAdministrador());
            mysession.setAttribute("email", admin.getEmail());

            // Guardamos las variables de navegación/perfil
            mysession.setAttribute("nombre_cliente", admin.getNombre());
            mysession.setAttribute("user_type", admin.getUserType()); // <-- Usa el valor "admin" de la BD

            response.sendRedirect("index.jsp");
            return;
        }

        // 3. FALLO TOTAL: Redirigir al login con error
        request.setAttribute("error", "Credenciales incorrectas. Verifique Email y Contraseña.");
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    // El doGet se deja vacío o llama al doPost si se usa para login
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Redirigir al login si se accede directamente por GET
        response.sendRedirect("login.jsp");
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
