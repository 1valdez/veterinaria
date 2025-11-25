<%-- 
    Document   : productos
    Created on : 6 oct. 2025, 17:07:04
    Author     : antho
--%>

<%@page import="java.util.List"%>
<%@page import="java.util.ArrayList"%>
<%@page import="modelo.Producto"%>
<%@page import="java.math.BigDecimal"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Productos</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="icon" href="imagenes/logo.ico">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
        <script src="https://kit.fontawesome.com/c174601175.js" crossorigin="anonymous"></script>
        <style>
            @import url('https://fonts.googleapis.com/css2?family=Asap:wght@800&family=Lobster&display=swap');
            @import url('https://fonts.googleapis.com/css2?family=Kanit:wght@200&display=swap');
        </style>
        <link href="servicios.css" type="text/css" rel="stylesheet"/>
        <link href="productos.css" type="text/css" rel="stylesheet"/>
        <style>
            /* ESTILOS DE CATEGORÍA */
            .category-header {
                background-color: #007bff;
                color: white;
                padding: 10px 20px;
                margin-top: 30px;
                border-radius: 8px;
            }
        </style>

    </head>
    <body>
        <!-- --------------------------------------   BARRA DE NAVEGACION   ------------------------------------ -->
        <div class="sticky-top">
            <nav class="navbar navbar-expand-lg bg-danger navbar-dark border-5 border-bottom border-primary">
                <div class="container-fluid">
                    <a href="#" class="navbar-brand ms-3"><img class="img-logo" src="imagenes/logo.PNG" width="100"></a>
                    <button type="button" class="navbar-toggler" data-bs-toggle="collapse" data-bs-target="#MenuNavegacion">
                        <span class="navbar-toggler-icon"></span>
                    </button>

                    <div id="MenuNavegacion" class="collapse navbar-collapse">
                        <ul class="navbar-nav ms-3">
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="index.jsp">Inicio</a></li>
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="SOBRE.jsp">Sobre Nosotros</a></li>
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="SERVICIOS.jsp">Servicios</a></li>
                            <li class="nav-item h5 ms-4">
                                <a class="nav-link" href="<%= request.getContextPath()%>/SvProductos">Productos</a>
                            </li>



                        </ul>
                    </div>

                    <ul class="navbar-nav ms-auto align-items-center">
                        <%
                            // Obtenemos los atributos de sesión necesarios
                            String nombre = (String) request.getSession().getAttribute("nombre_cliente");
                            String rol = (String) session.getAttribute("user_type"); // 'USER' o 'admin'

                            if (nombre != null && !nombre.isEmpty()) {
                        %>
                        <li class="nav-item dropdown d-flex align-items-center me-3">
                            <a class="nav-link dropdown-toggle text-white d-flex align-items-center" 
                               href="#" 
                               id="userDropdown" 
                               role="button" 
                               data-bs-toggle="dropdown" 
                               aria-expanded="false">
                                <i class="fa-solid fa-user-circle me-2"></i>
                                Bienvenido, <span class="fw-bold ms-1"><%= nombre%></span>
                            </a>

                            <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="userDropdown">

                                <%-- 🚨 1. ENLACE AL DASHBOARD (Solo visible para el Administrador) 🚨 --%>
                                <% if ("admin".equalsIgnoreCase(rol)) { %>
                                <li>
                                    <a class="dropdown-item fw-bold text-danger" href="dashboard.jsp">
                                        <i class="fas fa-tachometer-alt me-2"></i> DASHBOARD ADMIN
                                    </a>
                                </li>
                                <li><hr class="dropdown-divider"></li>
                                    <% } %>

                                <li>
                                    <a class="dropdown-item" href="perfil.jsp">
                                        <i class="fa-solid fa-user-circle me-2"></i> Mi Perfil
                                    </a>
                                </li>

                                <li><hr class="dropdown-divider"></li>
                                <li>
                                    <a class="dropdown-item" href="SvCerrarSesion">
                                        <i class="fa-solid fa-sign-out-alt me-2"></i> Cerrar Sesion
                                    </a>
                                </li>
                            </ul>
                        </li>

                        <%
                        } else {
                        %>
                        <li class="nav-item me-3">
                            <a class="nav-link text-white" href="login.jsp">
                                <i class="fa-solid fa-user-circle me-2"></i> Iniciar Sesión
                            </a>
                        </li>
                        <%
                            }
                        %>

                    </ul>
                </div>
            </nav>
        </div>
        <!-- --------------------------------------------------------------------------------------------------- -->


    




<!-- ================================================ -->
<!-- ========== PRODUCTOS REGISTRADOS EN BD ========= -->
<!-- ================================================ -->

<div class="row row-cols-1 row-cols-md-3 g-4">
</div> <div class="category-header mb-4 mt-5">
    <h4 class="mb-0">Productos Premium Para Tus Mascotas</h4>
</div>

<%
    List<Producto> lista = (List<Producto>) request.getAttribute("listaProductos");
%>

<% if (lista == null || lista.isEmpty()) { %>

<div class="col-12 text-center mt-5">
    <p class="h4 text-muted">Aún no hay productos disponibles.</p>
</div>

<% } else { %>

<% for (Producto p : lista) {%>

<div class="col mb-4">
    <div class="card h-100 shadow-sm">

        <img src="uploads/<%= p.getImagen()%>" 
             class="card-img-top mx-auto mt-3"
             style="max-height:200px;width:auto;object-fit:contain;"
             alt="<%= p.getNombre()%>">


        <div class="card-body d-flex flex-column">
            <h5 class="card-title text-primary"><%= p.getNombre()%></h5>

            <p class="card-text small text-muted flex-grow-1">
                <%= p.getDescripcion()%>
            </p>

            <div class="mt-auto">
                <p class="fs-4 fw-bold mb-1" style="color:#007bff;">
                    $ <%= p.getPrecio()%>
                </p>

                <button class="btn btn-outline-dark btn-sm mt-2 w-100"
                        onclick="verDetalle(
                        '<%= p.getNombre()%>',
                        '<%= p.getDescripcion()%>',
                        '<%= p.getPrecio()%>',
                        '<%= p.getStock()%>',
                        '<%= p.getEstado()%>',
                        'uploads/<%= p.getImagen()%>'
                        )">
                    VER DETALLES
                </button>

            </div>
        </div>
    </div>
</div>

<% } %>

<% }%>

</div>


<!-- ---------------------------------------------------------------------------------------------------->
<!-- --------------------------------------   FOOTER   ----------------------------------------------- -->
<footer class="bg-dark text-center text-white mt-5">
    <!-- Grid container -->
    <div class="container p-5">

        <!-- Section: Links -->
        <section class="">
            <!--Grid row-->
            <div class="row">
                <!--Grid column-->

                <div class="col-lg-3 col-md-6 mb-4 mb-md-0">
                    <h5 class="text-uppercase">Horarios de Atención</h5>

                    <ul class="list-unstyled mb-0">
                        <li>
                            <a class="text-white text-decoration-none">Lunes a Sábados</a>
                        </li>
                        <li>
                            <a class="text-white text-decoration-none">08:00 - 14:00 hrs</a>
                        </li>
                        <li>
                            <font style="font-size:0px"><a display="none" href="#!" class="text-white">aa</a></font>
                        </li>
                        <li>
                            <a class="text-white text-decoration-none">Domingos</a>
                        </li>
                        <li>
                            <a class="text-white text-decoration-none">09:00 - 20:00 hrs</a>
                        </li>
                    </ul>
                </div>
                <!--Grid column-->

                <!--Grid column-->
                <div class="col-lg-3 col-md-6 mb-4 mb-md-0">
                    <h5 class="text-uppercase">Enlaces de sitio</h5>

                    <ul class="list-unstyled mb-0">
                        <li>
                            <a href="../../index.html" class="text-white text-decoration-none">Inicio</a>
                        </li>
                        <li>
                            <a href="SOBRE.html" class="text-white text-decoration-none">Sobre Nosotros</a>
                        </li>
                        <li>
                            <a href="SERVICIOS.HTML" class="text-white text-decoration-none">Servicios</a>
                        </li>
                    </ul>
                </div>
                <!--Grid column-->

                <!--Grid column-->
                <div class="col-lg-3 col-md-6 mb-4 mb-md-0">
                    <h5 class="text-uppercase">Servicios</h5>

                    <ul class="list-unstyled mb-0">
                        <li>
                            <a  class="text-white text-decoration-none">Baños y estetica</a>
                        </li>
                        <li>
                            <a  class="text-white text-decoration-none">Clinica y veterinaria</a>
                        </li>
                        <li>
                            <a  class="text-white text-decoration-none">Hospedaje de mascota</a>
                        </li>
                        <li>
                            <a  class="text-white text-decoration-none">Tramite de viajes para mascotas</a>
                        </li>
                        <li>
                            <a  class="text-white text-decoration-none">Cremacion de mascotas</a>
                        </li>
                        <li>
                            <a  class="text-white text-decoration-none">Comidas premiun</a>
                        </li>
                    </ul>
                </div>
                <!--Grid column-->

                <!--Grid column-->
                <div class="col-lg-3 col-md-6 mb-4 mb-md-0">
                    <h5 class="text-uppercase">Contacto</h5>

                    <ul class="list-unstyled mb-0">
                        <li>
                            <a href="#!" class="text-white text-decoration-none"><i class="fa-solid fa-envelope"></i> sosvet@gmail.com</a>
                        </li>
                        <li>
                            <a href="#!" class="text-white text-decoration-none"><i class="fa-solid fa-phone"></i> 254 7898 / 919 435 055</a>
                        </li>
                        <li>
                            <a href="#!" class="text-white text-decoration-none"><i class="fa-solid fa-location-dot"></i> Av. Alameda Los Cedros Nº 185 - Of. 205 y 206 - Chorrillos</a>
                        </li>
                    </ul>
                </div>
                <!--Grid column-->
            </div>
            <!--Grid row-->
        </section>
        <!-- Section: Links -->
        <!-- Section: Social media -->
        <section class="mb-4">
            <!-- Facebook -->
            <a class="btn btn-outline-light btn-floating m-1" href="#!" role="button"
               ><i class="fab fa-facebook-f fa-xl"></i
                ></a>

            <!-- Twitter -->
            <a class="btn btn-outline-light btn-floating m-1" href="#!" role="button"
               ><i class="fab fa-twitter fa-xl"></i
                ></a>

            <!-- Google -->
            <a class="btn btn-outline-light btn-floating m-1" href="#!" role="button"
               ><i class="fab fa-google fa-xl"></i
                ></a>

            <!-- Instagram -->
            <a class="btn btn-outline-light btn-floating m-1" href="#!" role="button"
               ><i class="fab fa-instagram fa-xl"></i
                ></a>

            <!-- Linkedin -->
            <a class="btn btn-outline-light btn-floating m-1" href="#!" role="button"
               ><i class="fab fa-linkedin-in fa-xl"></i
                ></a>

            <!-- Github -->
            <a class="btn btn-outline-light btn-floating m-1" href="#!" role="button"
               ><i class="fab fa-tiktok"></i
                ></a>
        </section>
        <!-- Section: Social media -->
    </div>
    <!-- Grid container -->

    <!-- Copyright -->
    <div class="text-center p-3" style="background-color: rgba(0, 0, 0, 0.2);">
        © 2025 Copyright:
        <a class="text-white text-decoration-none">SOS Veterinaria - Todos los derechos reservados.</a>
    </div>
    <!-- Copyright -->
</footer>
<!-- ---------------------------------------------------------------------------------------------------->

<script src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>





<!-- MODAL DETALLE PRODUCTO -->
<div class="modal fade" id="modalDetalle" tabindex="-1">
    <div class="modal-dialog modal-dialog-centered">
        <div class="modal-content">

            <div class="modal-header bg-primary text-white">
                <h5 class="modal-title" id="tituloProducto"></h5>
                <button type="button" class="close text-white" data-dismiss="modal">&times;</button>
            </div>

            <div class="modal-body text-center">
                <img id="imagenProducto" class="img-fluid mb-3" style="max-height: 200px;">
                <p id="descripcionProducto"></p>
                <p><strong>Precio:</strong> <span id="precioProducto"></span></p>
                <p><strong>Stock:</strong> <span id="stockProducto"></span></p>
                <p><strong>Estado:</strong> <span id="estadoProducto"></span></p>
            </div>

            <div class="modal-footer">
                <button class="btn btn-secondary" data-dismiss="modal">Cerrar</button>
            </div>

        </div>
    </div>
</div>


<script>
function verDetalle(nombre, descripcion, precio, stock, estado, imagen) {
    document.getElementById("tituloProducto").innerText = nombre;
    document.getElementById("imagenProducto").src = imagen;
    document.getElementById("descripcionProducto").innerText = descripcion;
    document.getElementById("precioProducto").innerText = "$ " + precio;
    document.getElementById("stockProducto").innerText = stock;
    document.getElementById("estadoProducto").innerText = estado;

    // Mostrar modal
    $('#modalDetalle').modal('show');
}
</script>
<script src="https://code.jquery.com/jquery-3.3.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/js/bootstrap.bundle.min.js"></script>


</body>
</html>
