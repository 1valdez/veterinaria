package servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import controlador.Controladora;
import modelo.Mascota;
import modelo.Reserva;
import modelo.Veterinario;

@WebServlet(name = "SvGenerarCita", urlPatterns = {"/SvGenerarCita"})
public class SvGenerarCita extends HttpServlet {

    // Instancia de la capa de Lógica de Negocio
    Controladora controladora = new Controladora();

    // Método que maneja la carga del formulario (GET)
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
            // 1. Intentar cargar la lista de mascotas
            List<Mascota> listaMascotas = controladora.obtenerMascotasCliente(idCliente);

            if (listaMascotas == null || listaMascotas.isEmpty()) {
                // 2. Flujo si NO hay mascotas: Redirigir al registro auxiliar
                miSesion.setAttribute("alertaRegistro", "Debes registrar una mascota antes de generar una cita.");
                response.sendRedirect("SvMascota");
                return;
            }

            //----------------------NUEVO--------------------------
            // ✅ Si el usuario ya seleccionó fecha y hora
            String fechaStr = request.getParameter("fechaCita");
            String hora = request.getParameter("horaCita");
            if (fechaStr != null && hora != null && !fechaStr.isEmpty() && !hora.isEmpty()) {
                Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);

                // 🔍 Obtenemos veterinarios disponibles desde la lógica
                //List<Veterinario> veterinariosDisponibles = controladora.listarVeterinariosDisponibles(fecha, hora);
                List<Veterinario> lista = controladora.listarVeterinariosDisponibles(fecha, hora);

                // Los mandamos al JSP
                request.setAttribute("veterinarios", lista);
                request.setAttribute("fechaCita", fechaStr);
                request.setAttribute("horaCita", hora);
            }
//----------------------------------------------------------------------

            // 3. Flujo si SÍ hay mascotas: Cargar el formulario
            request.setAttribute("mascotas", listaMascotas);

            // ------------------------NUEVO--------------------------
            List<String> horasDisponibles = controladora.obtenerHorasDisponibles();
            request.setAttribute("horasDisponibles", horasDisponibles);
            //--------------------------------------------------------

            request.getRequestDispatcher("generarCita.jsp").forward(request, response);

            // En SvGenerarCita.java (dentro del doGet, temporalmente)
            List<Veterinario> todos = controladora.listarVeterinarios();
            System.out.println("Total de Veterinarios registrados: " + todos.size());
// Si esto imprime 0, NUNCA tendrás disponibilidad.
        } catch (Exception e) {
            // 4. Manejo de error grave (ej: fallo de BD)
            miSesion.setAttribute("errorGrave", "Error al cargar datos de la cita: " + e.getMessage());
            response.sendRedirect("index.jsp");
        }
        
    }

    // Método que maneja el procesamiento de la cita (POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession miSesion = request.getSession();
        Integer idCliente = (Integer) miSesion.getAttribute("idClienteLogueado");

        if (idCliente == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            // 1. Recoger y Parsear datos
            String fechaStr = request.getParameter("fechaCita");
            String hora = request.getParameter("horaCita");
            String idVeterinarioStr = request.getParameter("idVeterinario");

            // 2. LÓGICA DE FLUJO: Si NO hay veterinario seleccionado, calculamos la lista.
            if (idVeterinarioStr == null || idVeterinarioStr.isEmpty() || idVeterinarioStr.equals("0")) {

                // Si el select de veterinario está vacío, significa que es la primera vez que envían fecha/hora.
                Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);
                List<Veterinario> disponibles = controladora.listarVeterinariosDisponibles(fecha, hora);

                // Recargamos todos los datos del formulario para el reenvío
                List<Mascota> listaMascotas = controladora.obtenerMascotasCliente(idCliente);
                List<String> horasDisponibles = controladora.obtenerHorasDisponibles();

                // Devolvemos los atributos de vuelta al JSP
                request.setAttribute("mascotas", listaMascotas);
                request.setAttribute("horasDisponibles", horasDisponibles);

                // Seteamos los valores que el usuario seleccionó para que queden pre-seleccionados
                request.setAttribute("fechaSeleccionada", fechaStr);
                request.setAttribute("horaSeleccionada", hora);

                if (disponibles.isEmpty()) {
                    request.setAttribute("error", "No hay veterinarios disponibles para ese horario.");
                } else {
                    request.setAttribute("veterinarios", disponibles);
                    request.setAttribute("error", "¡Disponibilidad encontrada! Ahora complete la información y presione 'Confirmar Reserva' de nuevo.");
                }

                // Reenviamos el control al JSP para mostrar la lista de veterinarios
                request.getRequestDispatcher("generarCita.jsp").forward(request, response);
                return; // Detener aquí

            }

            // 3. FLUJO DE RESERVA FINAL: Si el veterinario SI está seleccionado, procedemos a guardar.
            // --- (AQUÍ VA LA LÓGICA DEL POST CORREGIDO ANTERIORMENTE) ---
            int clienteId = idCliente.intValue();
            int idVeterinario = Integer.parseInt(idVeterinarioStr);
            int idMascota = Integer.parseInt(request.getParameter("idMascota"));
            String tipoCita = request.getParameter("tipoCita");
            String comentarios = request.getParameter("comentarios");

            Date fecha = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);

            controladora.generarCita(clienteId, idMascota, fecha, hora, tipoCita, comentarios, idVeterinario);

            // 4. Éxito
            miSesion.setAttribute("mensajeExito", "Solicitud de Cita enviada. Está PENDIENTE de confirmación por el administrador.");
            response.sendRedirect("reservaExitosa.jsp");

        } catch (Exception e) {
            // 4. Fallo: Volver al formulario de cita con el mensaje de error de negocio
            request.setAttribute("error", e.getMessage());

            // 🚨 MEJORA: Debemos recargar la lista de mascotas ANTES de reenviar al doGet 🚨
            List<Mascota> listaMascotas = controladora.obtenerMascotasCliente(idCliente);
            request.setAttribute("mascotas", listaMascotas);

            // Cargar las horas disponibles también, ya que el JSP las necesita.
            List<String> horasDisponibles = controladora.obtenerHorasDisponibles();
            request.setAttribute("horasDisponibles", horasDisponibles);

            // Volvemos a generar la vista, pasando el control al JSP. ESTO ES SUFICIENTE.
            request.getRequestDispatcher("generarCita.jsp").forward(request, response);
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
