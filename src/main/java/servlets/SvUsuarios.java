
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
import modelo.Cliente;


@WebServlet(name = "SvUsuarios", urlPatterns = {"/SvUsuarios"})
public class SvUsuarios extends HttpServlet {

    Controladora controladora = new Controladora();
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // ADMIN FLOW: Visualizar lista de todos los usuarios
        try {
            List<Cliente> listaUsuarios = controladora.listarTodosLosClientes();
            
            HttpSession mysession = request.getSession();
            mysession.setAttribute("listaUsers", listaUsuarios);
            
            // Redirige a la página de administración para ver la lista
            response.sendRedirect("admin/verUsuarios.jsp");
            
        } catch (Exception e) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al cargar la lista de usuarios.");
        }
    
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 1. Recoger datos del formulario (Registro de Cliente)
        String dni = request.getParameter("dni_cliente");
        String nombre = request.getParameter("nombre_cliente");
        String apellido = request.getParameter("apellido_cliente");
        String genero = request.getParameter("genero_cliente");
        String direccion = request.getParameter("direccion_cliente");
        String telefono = request.getParameter("telefono_cliente");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        // Captura el valor fijo "USER" del campo oculto/código
        String tipo = request.getParameter("user_type"); 

        // 2. Crear el objeto Cliente y asignar atributos
        Cliente cliente = new Cliente();
        cliente.setDni(dni);
        cliente.setNombre(nombre); 
        cliente.setApellido(apellido);
        cliente.setGenero(genero);
        cliente.setDireccion(direccion);
        cliente.setTelefono(telefono);
        cliente.setEmail(email);
        cliente.setPassword(password);
        cliente.setUserType(tipo); 

        try {
            // 3. Llamar a la lógica para crear el cliente
            controladora.crearCliente(cliente);

            // 4. Éxito: Redirigir al login con un mensaje de éxito
            request.setAttribute("mensaje_exito", "¡Registro completado! Por favor, inicie sesión.");
            request.getRequestDispatcher("login.jsp").forward(request, response);

        } catch (Exception e) {
            // 5. Fallo: Redirigir al registro con el error (ej: Email ya existe)
            request.setAttribute("error", "Error al registrar: " + e.getMessage());
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }

    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
