<%@page import="modelo.Veterinario"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Veterinario vet = (Veterinario) session.getAttribute("vetEditar");
%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Editar Veterinario</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="bg-light">

<div class="container mt-4">
    <h3>Editar Veterinario</h3>

    <form action="SvAdminVeterinarios" method="POST">

        <input type="hidden" name="action" value="editar">
        <input type="hidden" name="id" value="<%= vet.getIdVeterinario() %>">

        <div class="mb-3">
            <label>Nombre</label>
            <input type="text" name="nombre" value="<%= vet.getNombre() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Especialidad</label>
            <input type="text" name="especialidad" value="<%= vet.getEspecialidad() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Matrícula</label>
            <input type="text" name="matricula" value="<%= vet.getMatricula() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Teléfono</label>
            <input type="text" name="telefono" value="<%= vet.getTelefono() %>" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-primary">Actualizar</button>
        <a href="SvAdminVeterinarios" class="btn btn-secondary">Cancelar</a>

    </form>
</div>

</body>
</html>
