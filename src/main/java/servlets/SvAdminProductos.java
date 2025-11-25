package servlets;

import controlador.Controladora;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.math.BigDecimal;
import java.util.List;
import modelo.Producto;

/**
 *
 * @author IMANOL
 */
@WebServlet(name = "SvAdminProductos", urlPatterns = {"/SvAdminProductos"})
@MultipartConfig
public class SvAdminProductos extends HttpServlet {

    Controladora control = new Controladora();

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
        String action = request.getParameter("action");

        if (action == null) {
            action = "list";
        }

        switch (action) {

            // ➤ LISTA DE PRODUCTOS PARA EL ADMIN
            case "list":
                List<Producto> lista = control.traerProductos();
                request.setAttribute("listaProductos", lista);
                request.getRequestDispatcher("listaProductos.jsp").forward(request, response);
                break;

            // ➤ CARGAR FORMULARIO PARA EDITAR PRODUCTO
            case "edit":
                int id = Integer.parseInt(request.getParameter("id"));
                Producto producto = control.traerProducto(id);
                request.setAttribute("producto", producto);
                request.getRequestDispatcher("editarProducto.jsp").forward(request, response);
                break;

            case "new":
                request.getRequestDispatcher("nuevoProducto.jsp").forward(request, response);
                break;

        }

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("create".equals(action)) {

            // CREAR PRODUCTO NUEVO
            String nombre = request.getParameter("nombre");
            String descripcion = request.getParameter("descripcion");
            BigDecimal precio = new BigDecimal(request.getParameter("precio"));
            Integer stock = Integer.parseInt(request.getParameter("stock"));
            String estado = request.getParameter("estado");

            
             //============================
            // SUBIR IMAGEN
            //============================
            Part filePart = request.getPart("imagen");
            String fileName = filePart.getSubmittedFileName();

            String uploadPath = getServletContext().getRealPath("") + "uploads";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            // Guardar imagen dentro de /uploads/
            if (fileName != null && !fileName.isEmpty()) {
                filePart.write(uploadPath + File.separator + fileName);
            }
            
            
            Producto nuevo = new Producto();
            nuevo.setNombre(nombre);
            nuevo.setDescripcion(descripcion);
            nuevo.setPrecio(precio);
            nuevo.setStock(stock);
            nuevo.setEstado(estado);
            
            
             // Guardamos solo el nombre del archivo
            nuevo.setImagen(fileName);

            control.crearProducto(nuevo);

            response.sendRedirect("SvAdminProductos?action=list");
            return;
        }

        // EDITAR PRODUCTO (lo que ya tenías)
        int id = Integer.parseInt(request.getParameter("id"));
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        BigDecimal precio = new BigDecimal(request.getParameter("precio"));
        Integer stock = Integer.parseInt(request.getParameter("stock"));
        String estado = request.getParameter("estado");

        Producto p = control.traerProducto(id);

        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(precio);
        p.setStock(stock);
        p.setEstado(estado);

        
         // SUBIR NUEVA IMAGEN (si hubo)
        Part filePart = request.getPart("imagen");
        String fileName = filePart.getSubmittedFileName();

        if (fileName != null && !fileName.isEmpty()) {
            String uploadPath = getServletContext().getRealPath("") + "imagenes\\";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdir();

            filePart.write(uploadPath + fileName);

            p.setImagen(fileName);
        }
        
        
        control.editarProducto(p);

        response.sendRedirect("SvAdminProductos?action=list");

    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
