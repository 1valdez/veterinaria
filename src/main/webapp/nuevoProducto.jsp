<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Nuevo Producto</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="nuevoProducto.css">
    </head>
    <body class="p-4">

        <div class="container">
            <h2 class="mb-4">Añadir Nuevo Producto</h2>

            <form action="SvAdminProductos" method="post" enctype="multipart/form-data">


                <input type="hidden" name="action" value="create">


                <div class="mb-3">
                    <label>Nombre:</label>
                    <input type="text" class="form-control" name="nombre" required>
                </div>

                <div class="mb-3">
                    <label>Descripción:</label>
                    <textarea class="form-control" name="descripcion" rows="3"></textarea>
                </div>

                <div class="mb-3">
                    <label>Precio:</label>
                    <input type="number" class="form-control" name="precio" step="0.01" required>
                </div>

                <div class="mb-3">
                    <label>Stock:</label>
                    <input type="number" class="form-control" name="stock" required>
                </div>

                <div class="mb-3">
                    <label>Estado:</label>
                    <select name="estado" class="form-control">
                        <option value="EN STOCK">EN STOCK</option>
                        <option value="AGOTADO">AGOTADO</option>
                        <option value="POCO STOCK">POCO STOCK</option>
                    </select>
                </div>

                <!-- NUEVO -->
                <div class="mb-3">
                    <label>Imagen del Producto:</label>
                    <input type="file" name="imagen" class="form-control" accept="image/*">
                </div>

                <button class="btn btn-primary">Guardar Producto</button>
                <a href="SvAdminProductos?action=list" class="btn btn-secondary">Cancelar</a>
            </form>
        </div>

    </body>
</html>
