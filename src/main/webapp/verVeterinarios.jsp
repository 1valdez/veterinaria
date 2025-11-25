<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Veterinario" %>
<%
    List<Veterinario> listaVeterinarios
            = (List<Veterinario>) session.getAttribute("listaVeterinarios");

%>
<!DOCTYPE html>
<html>
    <head>
        <title>Veterinarios</title>
        <link href="css/veterinarios.css" rel="stylesheet" type="text/css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    </head>
    <body>

        <div class="container mt-5">

            <div class="d-flex justify-content-between align-items-center mb-3">
                <h2 class="titulo">Gestión de Veterinarios</h2>

                <a href="nuevoVeterinario.jsp" class="btn btn-primary">+ Añadir Veterinario</a>
            </div>
            <a href="dashboard.jsp" class="btn btn-secondary mb-3">← Volver</a>
            <div class="card shadow">
                <div class="card-body">

                    <table class="table table-hover text-center">
                        <thead class="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Especialidad</th>
                                <th>Matrícula</th>
                                <th>Teléfono</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>

                        <tbody>
                            <% if (listaVeterinarios != null) {
                                    for (Veterinario vet : listaVeterinarios) {%>
                            <tr>
                                <td><%= vet.getIdVeterinario()%></td>
                                <td><%= vet.getNombre()%></td>
                                <td><%= vet.getEspecialidad()%></td>
                                <td><%= vet.getMatricula()%></td>
                                <td><%= vet.getTelefono()%></td>

                                <td>
                                    <a href="SvAdminVeterinarios?action=editar&id=<%= vet.getIdVeterinario()%>" 
                                       class="btn btn-warning btn-sm me-1">
                                        Editar
                                    </a>


                                    <a href="SvAdminVeterinarios?action=eliminar&id=<%= vet.getIdVeterinario()%>" 
                                       class="btn btn-danger btn-sm"
                                       onclick="return confirm('¿Eliminar este veterinario?');">
                                        Eliminar
                                    </a>

                                </td>
                            </tr>
                            <% }
                                }%>
                        </tbody>
                    </table>

                </div>
            </div>

        </div>

    </body>
</html>
