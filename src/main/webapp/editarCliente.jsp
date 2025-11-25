<%@page import="modelo.Cliente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Cliente cli = (Cliente) session.getAttribute("clienteEditar");
%>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Editar Cliente</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="bg-light">

<div class="container mt-4">
    <h3>Editar Cliente</h3>

    <form action="SvAdminClientes" method="POST">

        <input type="hidden" name="action" value="editar">
        <input type="hidden" name="id" value="<%= cli.getIdCliente() %>">

        <div class="mb-3">
            <label>DNI</label>
            <input type="text" name="dni" value="<%= cli.getDni() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Nombre</label>
            <input type="text" name="nombre" value="<%= cli.getNombre() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Apellido</label>
            <input type="text" name="apellido" value="<%= cli.getApellido() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Teléfono</label>
            <input type="text" name="telefono" value="<%= cli.getTelefono() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Dirección</label>
            <input type="text" name="direccion" value="<%= cli.getDireccion() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Email</label>
            <input type="email" name="email" value="<%= cli.getEmail() %>" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Género</label>
            <input type="text" name="genero" value="<%= cli.getGenero() %>" class="form-control">
        </div>

        <button type="submit" class="btn btn-primary">Actualizar</button>
        <a href="SvAdminClientes" class="btn btn-secondary">Cancelar</a>

    </form>
</div>

</body>
</html>
