<%@page import="java.util.List"%>
<%@page import="modelo.Cliente"%>
<%@page import="modelo.Mascota"%>
<%@page import="controlador.Controladora"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Gestión de Clientes y Mascotas - Admin</title>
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
        </style>
    </head>
    <body>

        <%
            // 1. Seguridad y obtención de datos
            String userType = (String) session.getAttribute("user_type");
            if (!"admin".equalsIgnoreCase(userType)) {
                response.sendRedirect("../index.jsp");
                return;
            }

            // 🚨 LECTURA CORREGIDA: Obtenemos la lista del REQUEST 🚨
            List<Cliente> clientes = (List<Cliente>) session.getAttribute("listaClientes");


            // Instancia de la Controladora (necesaria para el bucle de mascotas)
            Controladora controladora = new Controladora();
        %>

        <div class="container mt-5">
            <h1 class="mb-4 text-danger">👥 Gestión de Clientes y Mascotas</h1>
            <p class="lead">Listado de todos los clientes registrados y sus mascotas.</p>
            <hr>

            <% if (clientes == null || clientes.isEmpty()) { %>
            <div class="alert alert-info text-center mt-4">
                <i class="fas fa-info-circle me-2"></i> No hay clientes registrados.
            </div>
            <% } else { %>

            <table class="table table-striped table-hover shadow-sm">
                <thead class="table-dark">
                    <tr>
                        <th>ID Cliente</th>
                        <th>Nombre Completo</th>
                        <th>Email</th>
                        <th>Teléfono</th>
                        <th>Mascotas</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (Cliente cli : clientes) {%>
                    <tr>
                        <td><%= cli.getIdCliente()%></td>
                        <td><%= cli.getNombre()%> <%= cli.getApellido() != null ? cli.getApellido() : ""%></td>
                        <td><%= cli.getEmail()%></td>
                        <td><%= cli.getTelefono() != null ? cli.getTelefono() : "N/A"%></td>

                        <td>
                            <%
                                // LÓGICA CORREGIDA: Obtenemos la lista de mascotas desde el objeto Cliente (llenado en Controladora)
                                List<Mascota> mascotasDelCliente = cli.getListaMascotas();

                                if (mascotasDelCliente != null && !mascotasDelCliente.isEmpty()) {
                                    for (Mascota m : mascotasDelCliente) {
                                        out.println("<span class='badge bg-info text-dark me-1'>" + m.getNombre() + " (" + m.getEspecie() + ")</span>");
                                    }
                                } else {
                                    out.println("<span class='badge bg-secondary'>Sin Mascotas</span>");
                                }
                            %>
                        </td>
                        <td>
                            <a href="SvAdminClientes?action=editar&id=<%= cli.getIdCliente()%>"
                               class="btn btn-warning btn-sm">
                                Editar
                            </a>

                            <a href="SvAdminClientes?action=eliminar&id=<%= cli.getIdCliente()%>"
                               class="btn btn-danger btn-sm"
                               onclick="return confirm('¿Seguro que desea eliminar este cliente junto con sus mascotas?');">
                                Eliminar
                            </a>
                        </td>


                    </tr>
                    <% } %>
                </tbody>
            </table>

            <% }%>

            <div class="mt-4">
                <a href="dashboard.jsp" class="btn btn-secondary"><i class="fas fa-arrow-left me-1"></i> Volver al Dashboard</a>
            </div>

        </div>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>
</html>