<%-- 
    Document   : register
    Created on : 8 nov. 2025, 18:25:41
    Author     : antho
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Registro de Usuario</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="login_usuario.css"> 
        <script src="https://kit.fontawesome.com/73c70fe811.js" crossorigin="anonymous"></script>
    </head>
    <body>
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
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="productos.jsp">Productos</a></li>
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

        <div class="contenedor">

            <div class="form-container">
                <h3 class="titulo-Formulario">REGISTRO DE NUEVO CLIENTE</h3>

                <%-- Muestra el mensaje de error del Servlet (SvUsuarios) --%>
                <% String error = (String) request.getAttribute("error");
                    if (error != null) {%>
                <div class="error-msg"><i class="fas fa-exclamation-triangle"></i> <%= error%></div>
                <% }%>

                <div style="text-align: center; margin-bottom: 20px;">
                    <p class="mb-0" style="font-weight: 600; color: #495057;">
                        Tipo de Usuario Asignado: <span style="color: #007bff;">CLIENTE (USER)</span>
                    </p>
                </div>

                <form action="SvUsuarios" method="POST" class="formulario" id="formulario">

                    <div class="formulario__grupo" id="grupo__dni_cliente">
                        <div class="formulario__grupo-input">
                            <input type="text" class="formulario__input" name="dni_cliente" id="dni_cliente" placeholder=" " required>
                            <label for="dni_cliente" class="formulario__label">DNI</label>
                            <i class="formulario__validacion-estado fas fa-times-circle"></i>
                        </div>
                        <p class="formulario__input-error">El DNI es requerido.</p>
                    </div>

                    <div class="formulario__grupo" id="grupo__nombre_cliente">
                        <div class="formulario__grupo-input">
                            <input type="text" class="formulario__input" name="nombre_cliente" id="nombre_cliente" placeholder=" " required>
                            <label for="nombre_cliente" class="formulario__label">Nombre</label>
                            <i class="formulario__validacion-estado fas fa-times-circle"></i>
                        </div>
                        <p class="formulario__input-error">El Nombre es requerido.</p>
                    </div>

                    <div class="formulario__grupo" id="grupo__apellido_cliente">
                        <div class="formulario__grupo-input">
                            <input type="text" class="formulario__input" name="apellido_cliente" id="apellido_cliente" placeholder=" " required>
                            <label for="apellido_cliente" class="formulario__label">Apellido</label>
                            <i class="formulario__validacion-estado fas fa-times-circle"></i>
                        </div>
                        <p class="formulario__input-error">El Apellido es requerido.</p>
                    </div>

                    <div class="formulario__grupo" id="grupo__genero_cliente">
                        <label for="genero_cliente" class="label_select">Género</label>
                        <select class="formulario__input" name="genero_cliente" id="genero_cliente" required>
                            <option value="" disabled selected>Seleccione</option>
                            <option value="M">Masculino</option>
                            <option value="F">Femenino</option>
                        </select>
                    </div>

                    <div class="formulario__grupo" id="grupo__direccion_cliente">
                        <div class="formulario__grupo-input">
                            <input type="text" class="formulario__input" name="direccion_cliente" id="direccion_cliente" placeholder=" " required>
                            <label for="direccion_cliente" class="formulario__label">Dirección</label>
                            <i class="formulario__validacion-estado fas fa-times-circle"></i>
                        </div>
                        <p class="formulario__input-error">La Dirección es requerida.</p>
                    </div>

                    <div class="formulario__grupo" id="grupo__telefono_cliente">
                        <div class="formulario__grupo-input">
                            <input type="text" class="formulario__input" name="telefono_cliente" id="telefono_cliente" placeholder=" " required>
                            <label for="telefono_cliente" class="formulario__label">Teléfono</label>
                            <i class="formulario__validacion-estado fas fa-times-circle"></i>
                        </div>
                        <p class="formulario__input-error">El Teléfono es requerido.</p>
                    </div>

                    <div class="formulario__grupo" id="grupo__email">
                        <div class="formulario__grupo-input">
                            <input type="email" class="formulario__input" name="email" id="email" placeholder=" " required>
                            <label for="email" class="formulario__label">Correo Electrónico</label>
                            <i class="formulario__validacion-estado fas fa-times-circle"></i>
                        </div>
                        <p class="formulario__input-error">El formato del correo es inválido.</p>
                    </div>

                    <div class="formulario__grupo" id="grupo__password">
                        <div class="formulario__grupo-input">
                            <input type="password" class="formulario__input" name="password" id="password" placeholder=" " required>
                            <label for="password" class="formulario__label">Contraseña</label>
                            <i class="formulario__validacion-estado fas fa-times-circle"></i>
                        </div>
                        <p class="formulario__input-error">La contraseña debe ser segura.</p>
                    </div>

                    <div class="formulario__grupo formulario__grupo-btn-enviar">
                        <button type="submit" class="formulario__btn" name="submit" id="enviar">Registrar</button>
                    </div>

                    <input type="hidden" name="user_type" value="USER">
                </form>

                <div class="tienes-cuenta">
                    <p>¿Ya tienes una cuenta? <a href="login.jsp">Iniciar Sesión</a></p>
                </div>
            </div>      
        </div>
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

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
        <script src="https://code.jquery.com/jquery-3.2.1.slim.min.js" integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/js/bootstrap.min.js" integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl" crossorigin="anonymous"></script>


        <script src="../js/validar_registro.js"></script> 
    </body>
</html>
