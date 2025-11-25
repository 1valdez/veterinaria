<%-- 
    Document   : listaProductos
    Created on : 16 nov 2025, 20:21:27
    Author     : IMANOL
--%>
<%@ page import="java.util.List" %>
<%@ page import="modelo.Producto" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Listado de Productos</title>
        <link rel="stylesheet" href="listaProductos.css">

    </head>
    <body>
        <h2 class="text-center">Gestión de Productos</h2>

        <a href="SvAdminProductos?action=new" class="btn btn-success mb-3">
            + Añadir Producto
        </a><br>
        
        <br><a href="dashboard.jsp" class="btn btn-secondary mb-3">← Volver</a>

        <table class="table table-striped">
            <thead>
                <tr>
                    <th>Nombre</th>
                    <th>Precio</th>
                    <th>Stock</th>
                    <th>Estado</th>
                    <th>Acción</th>
                </tr>
            </thead>

            <tbody>
                <%
                    List<Producto> productos = (List<Producto>) request.getAttribute("listaProductos");
                    for (Producto p : productos) {
                %>

                <tr>
                    <td><%= p.getNombre()%></td>
                    <td>$ <%= p.getPrecio()%></td>
                    <td><%= p.getStock()%></td>
                    <td><%= p.getEstado()%></td>

                    <td>
                        <a href="SvAdminProductos?action=edit&id=<%= p.getIdProducto()%>"
                           class="btn btn-warning btn-sm">Editar</a>
                    </td>
                </tr>

                <% }%>
            </tbody>
        </table>

    </body>
</html>
