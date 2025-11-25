<%-- 
    Document   : SERVICIOS
    Created on : 5 oct. 2025, 21:31:48
    Author     : antho
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Servicios</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="icon" href="imagenes/logo.ico" type="image/x-icon">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.3.1/dist/css/bootstrap.min.css" integrity="sha384-ggOyR0iXCbMQv3Xipma34MD+dH/1fQ784/j6cY/iJTQUOhcWr7x9JvoRxT2MZw1T" crossorigin="anonymous">
        <script src="https://kit.fontawesome.com/c174601175.js" crossorigin="anonymous"></script>
        <style>
            @import url('https://fonts.googleapis.com/css2?family=Asap:wght@800&family=Lobster&display=swap');
            @import url('https://fonts.googleapis.com/css2?family=Kanit:wght@200&display=swap');
        </style>
        <link href="servicios.css" type="text/css" rel="stylesheet"/>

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
        <!-- --------------------------------------------------------------------------------------------------- -->

        <!-- -------------------------------------   CONTENEDORES GRID   ------------------------------------ -->
        <div class="titutlo-a"><h5 ">SERVICIOS<br><i>Mejores cuidados, mejores mascotas</i></h1></div>
        <div class="d-grid gap-2 col-12 mx-auto text-center btn-cita">
            <form action="SvGenerarCita" method="GET">
                <button class="btn btn-lg btn-info" type="submit">GENERAR CITA</button>
            </form>
        </div>
        <div class="container">
            <div class="puede-contactarnos">
                <h6 class=""><b>TAMBIEN PUEDES CONTACTARNOS:</b></h6>
                <p class="titutlo-p">
                    Para citas de baño y estética, puedes escribirnos a whastapp al 977687815.<br>Paracitas de clínica y hospitalización puedes llamar al 4228024 o 2228967
                </p>
            </div>

            <div class="row row row-cols-6">
                <div class="col-4">
                    <img src="imagenes/bañoEstetica.png" class="d-block w-100 img-prod">
                    <br>
                    <p><b>BAÑOS Y ESTETICA</b></p>
                    <p class="parrafo-p">Baños normal y medicado.<br>Amplia variedad de cortes de pelo, segun la raza y/o gusto del cliente.<br>Limpieza de oidos, cortes de uñas, cepillado y perfumado.<br>Limpieza de gladulas perinales.<br>Lavado de clientes.<br>Servicio de recojo y entrega a domicilio.</p>
                </div>
                <div class="col-4">
                    <img src="imagenes/clinicaVeterinaria.png" class="d-block w-100 img-prod">
                    <br>
                    <p><b>CLINICA VETERINARIA</b></p>
                    <p class="parrafo-p">Atencion de emergencias las 24 horas, domingos y feriados.<br>Laboratorio clinico.<br>Radiografias, ecografias, resonancia magneetica.<br>Endoscopia, nebulizacion.<br>Cirujias, cirujias laparoscopica.<br>Oncologia, dermatologia, traumatologia, cardiologia, etc.<br>Cuidados post operatorios, hospitalizacion.</p>
                </div>
                <div class="col-4">
                    <img src="imagenes/hospedaje.png" class="d-block w-100 img-prod">
                    <br>
                    <p><b>HOSPEDAJE DE MASCOTA</b></p>
                    <P class="parrafo-p">Amplias instalaciones.<br>Espacio de juegos y esparcimiento.<br>Ubicado en Lurin, rodeado de tranquilidad y relax.<br>Cuidado las 24 horas.<br>Servicio de recojo y entrega a domicilio.</P>
                </div>
            </div>
            <div class="row row row-cols-6">
                <div class="col-4">
                    <img src="imagenes/viajesMascota.png" class="d-block w-100 img-prod">
                    <br>
                    <p><b>TRAMITE DE VIAJES PARA MASCOTAS</b></p>
                    <P class="parrafo-p">Certificacion de vacunacion.<br>Implantacion de microchip.<br>Analisis test serologico antirrabico.<br>Documentos sanitarios de exportacion.<br>Venta de jaulas para viaje.</P>
                </div>
                <div class="col-4">
                    <img src="imagenes/cremacion.png" class="d-block w-100 img-prod">
                    <br>
                    <p><b>CREMACION DE MASCOTAS</b></p>
                    <P>Presencia virtual.<br>Servicio sin presencia.<br>Ventas de urnas.<br>Certificado de cremacion.<br>Servicio de recojo y entrega a domicilio.</P>
                </div>
                <div class="col-4">
                    <img src="imagenes/comidas.png" class="d-block w-100 img-prod">
                    <br>
                    <p><b>COMIDAS PREMIUN</b></p>
                    <P>Pro Plan, BRIT, Nutram, Hills, Virbac,<br>Nutranuggets, Vet Life, Taste of the<br>Wild, etc.</P>

                </div>
            </div>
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
    </body>

</html>
