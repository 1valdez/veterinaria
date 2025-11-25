<%-- 
    Document   : editarProducto
    Created on : 16 nov 2025, 20:22:20
    Author     : IMANOL
--%>

<%@page import="modelo.Producto"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Producto p = (Producto) request.getAttribute("producto");
%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edición Producto</title>
        <link rel="stylesheet" href="editarProducto.css"/>
    </head>
    <body>
        <h2 class="text-center">Editar Producto</h2>

        <form action="SvAdminProductos" method="post" enctype="multipart/form-data">


            <input type="hidden" name="id" value="<%= p.getIdProducto()%>" class="form-control">

            <label>Nombre:</label>
            <input type="text" name="nombre" class="form-control" value="<%= p.getNombre()%>">

            <label>Descripción:</label>
            <textarea name="descripcion" class="form-control"><%= p.getDescripcion()%></textarea>

            <label>Precio:</label>
            <input type="text" name="precio" class="form-control" value="<%= p.getPrecio()%>">

            <label>Stock:</label>
            <input type="number" name="stock" class="form-control" value="<%= p.getStock()%>">

           
                <label>Estado:</label>
                <select name="estado" class="form-control">
                    <option ${producto.estado.equals("EN STOCK") ? "selected" : ""}>EN STOCK</option>
                    <option ${producto.estado.equals("AGOTADO") ? "selected" : ""}>AGOTADO</option>
                    <option ${producto.estado.equals("POCO STOCK") ? "selected" : ""}>POCO STOCK</option>
                </select>
            


            <!-- 🔥 CAMPO PARA SUBIR NUEVA IMAGEN -->
            
                <label>Subir nueva imagen (opcional):</label>
                <input type="file" name="imagen" class="form-control" accept="image/*">
            

            <!-- Mostrar la actual -->
                <p>Imagen actual:</p>
                <img src="imagenes/<%= p.getImagen() %>" width="150">

            <button type="submit" class="btn btn-primary mt-3">Guardar Cambios</button>
        </form>
    </body>
</html>
