<%-- 
    Document   : altaVeterinario
    Created on : 15 nov 2025, 22:38:49
    Author     : IMANOL
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Nuevo Veterinario</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
</head>
<body class="bg-light">

<div class="container mt-4">
    <h3>Registrar Veterinario</h3>
    <form action="SvAdminVeterinarios" method="POST">

        <input type="hidden" name="action" value="crear">

        <div class="mb-3">
            <label>Nombre</label>
            <input type="text" name="nombre" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Especialidad</label>
            <input type="text" name="especialidad" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Matrícula</label>
            <input type="text" name="matricula" class="form-control" required>
        </div>

        <div class="mb-3">
            <label>Teléfono</label>
            <input type="text" name="telefono" class="form-control" required>
        </div>

        <button type="submit" class="btn btn-primary">Guardar</button>
        <a href="SvAdminVeterinarios" class="btn btn-secondary">Cancelar</a>
    </form>
</div>

</body>
</html>
