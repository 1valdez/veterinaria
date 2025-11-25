<%@page import="java.util.List"%>
<%@page import="modelo.Reserva"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Gestión de Reservas - Admin</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://kit.fontawesome.com/73c70fe811.js" crossorigin="anonymous"></script>
        <style>
            body {
                padding-top: 20px;
                background-color: #f4f6f9;
            }
            .table-dark th {
                background-color: #dc3545 !important;
                border-color: #dc3545;
            }
            .badge.bg-warning {
                color: #212529 !important;
            }
        </style>
    </head>
    <body>
        <%
            // 1. Seguridad: Verificar que el usuario sea administrador
            String userType = (String) session.getAttribute("user_type");
            if (!"admin".equalsIgnoreCase(userType)) {
                response.sendRedirect("index.jsp");
                return;
            }

            // 2. Obtener la lista de reservas y mensajes de sesión
            // El SvAdminReservas.java (doGet) debe guardar la listaReservasAdmin en la sesión
            List<Reserva> reservas = (List<Reserva>) session.getAttribute("listaReservasAdmin");
            String mensajeAdmin = (String) session.getAttribute("mensajeAdmin");
            String errorAdmin = (String) session.getAttribute("errorAdmin");

            // Limpiar mensajes después de mostrarlos
            session.removeAttribute("listaReservasAdmin");
            session.removeAttribute("mensajeAdmin");
            session.removeAttribute("errorAdmin");
        %>

        <div class="container mt-5">
            <h1 class="mb-4 text-danger">📋 Citas Registradas</h1>
            <p class="lead">Listado de todas las solicitudes de reserva. Confirme las citas pendientes.</p>
            <hr>

            <% if (mensajeAdmin != null) {%>
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle me-2"></i> <%= mensajeAdmin%>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <% } else if (errorAdmin != null) {%>
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-triangle me-2"></i> Error: <%= errorAdmin%>
                <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
            </div>
            <% } %>


            <% if (reservas == null || reservas.isEmpty()) { %>
            <div class="alert alert-info text-center mt-4">
                <i class="fas fa-info-circle me-2"></i> No hay reservas pendientes de gestión.
            </div>
            <% } else { %>

            <table class="table table-striped table-hover shadow-sm">
                <thead class="table-dark">
                    <tr>
                        <th>ID Cita</th>
                        <th>Cliente</th>
                        <th>Mascota</th>
                        <th>Fecha y Hora</th>
                        <th>Tipo</th>
                        <th>Comentarios</th>
                        <th>Veterinario</th> <%-- ¡NUEVA COLUMNA! --%>
                        <th>Estado</th>
                        <th>Acción</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Reserva r : reservas) {
                            String statusValue = r.getEstado() != null ? r.getEstado() : "Pendiente";
                            String statusClass = "Confirmada".equals(statusValue) ? "success" : "warning";
                    %>
                    <tr>
                        <td><%= r.getIdReserva()%></td>
                        <td><%= r.getCliente() != null ? r.getCliente().getNombre() : "N/A"%></td>
                        <td><%= r.getMascota() != null ? r.getMascota().getNombre() : "N/A"%></td>
                        <td><%= new java.text.SimpleDateFormat("dd/MM/yyyy").format(r.getFecha())%> a las <%= r.getHora()%></td>
                        <td><%= r.getTipoCita()%></td>
                        <td><%= r.getComentarios() != null ? r.getComentarios() : ""%></td>
                        <td><%= r.getVeterinario() != null ? r.getVeterinario().getNombre() : "No asignado"%></td>


                        <td>
                            <span class="badge bg-<%= statusClass%>"><%= statusValue%></span>
                        </td>
                        <td>
                            <div class="d-flex flex-column gap-1">
                                <% if ("Pendiente".equals(statusValue)) {%>
                                <%-- Botón Aprobar (ahora usa GET con 'action=aprobar') --%>
                                <a href="SvAdminReservas?action=aprobar&id=<%= r.getIdReserva()%>"
                                   class="btn btn-sm btn-success">
                                    <i class="fas fa-check"></i> Aprobar
                                </a>
                                <% } else { %>
                                <button type="button" class="btn btn-sm btn-outline-success" disabled>Aprobada</button>
                                <% }%>

                                <%-- Botón Eliminar (ahora usa GET con 'action=eliminar') --%>
                                <a href="SvAdminReservas?action=eliminar&id=<%= r.getIdReserva()%>"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('¿Confirma eliminar la reserva N° <%= r.getIdReserva()%>?');">
                                    <i class="fas fa-trash-alt"></i> Eliminar
                                </a>
                            </div>
                        </td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
        </div>

        <% }%>

        <div class="mt-4">
            <a href="dashboard.jsp" class="btn btn-secondary"><i class="fas fa-arrow-left me-1"></i> Volver al Dashboard</a>
        </div>

    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
</body>
</html>