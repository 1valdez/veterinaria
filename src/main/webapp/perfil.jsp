<%@page import="modelo.Administrador"%>
<%@page import="modelo.Cliente"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="modelo.Mascota"%>
<%@page import="controlador.Controladora"%>
<!DOCTYPE html>
<html>
    <head>
        <title>🐾 Mi Perfil de Cliente - SOS Vet</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
        <script src="https://kit.fontawesome.com/73c70fe811.js" crossorigin="anonymous"></script>
        <link rel="stylesheet" href="perfiluser.css">
    </head>
    <body>

        <%
            // 1. Obtención de datos de la sesión
            String nombre = (String) session.getAttribute("nombre_cliente");
            String email = (String) session.getAttribute("email"); // Email de la sesión
            String userType = (String) session.getAttribute("user_type");
            Integer idCliente = (Integer) session.getAttribute("idClienteLogueado");
            Integer idAdmin = (Integer) session.getAttribute("idAdminLogueado"); // ID de Admin de la sesión

            // Variables de visualización
            String nombreCompleto = nombre;
            Object idUsuarioDisplay = null;

            // 2. Control de seguridad
            if (nombre == null || userType == null) {
                response.sendRedirect("login.jsp");
                return;
            }

            Controladora controladora = new Controladora();
            List<Mascota> misMascotas = null;

            // 3. Carga de datos extendidos según el ROL
            if ("USER".equalsIgnoreCase(userType)) {
                // --- FLUJO CLIENTE ---
                idUsuarioDisplay = idCliente;

                // Control: Si es cliente pero falta el ID, redirigir
                if (idUsuarioDisplay == null) {
                    response.sendRedirect("login.jsp");
                    return;
                }

                try {
                    // Cargar Cliente COMPLETO para obtener apellido y email fresco (si es necesario)
                    Cliente clienteCompleto = controladora.buscarCliente(idCliente);
                    if (clienteCompleto != null) {
                        nombreCompleto = clienteCompleto.getNombre() + " " + clienteCompleto.getApellido();
                        // Opcional: Refrescar el email de la sesión si la BD tiene prioridad
                        // email = clienteCompleto.getEmail(); 
                    }

                    // Carga de mascotas
                    misMascotas = controladora.traerMascotasPorCliente(idCliente);

                } catch (Exception e) {
                    // Manejar error de carga (ej: fallo de BD)
                }

            } else if ("admin".equalsIgnoreCase(userType)) {
                // --- FLUJO ADMINISTRADOR ---
                if (idAdmin != null) {
                    idUsuarioDisplay = idAdmin; // Asignamos la ID numérica del Admin

                    // 🚨 Cargar Admin completo para asegurar datos consistentes 🚨
                    try {
                        Administrador adminCompleto = controladora.buscarAdministrador(idAdmin);
                        if (adminCompleto != null) {
                            nombreCompleto = adminCompleto.getNombre();
                            // Opcional: Refrescar el email de la sesión si la BD tiene prioridad
                            // email = adminCompleto.getEmail(); 
                        }
                    } catch (Exception e) {
                        // Manejar error de BD
                    }
                } else {
                    // Si el rol es 'admin' pero la ID de sesión falta (idAdminLogueado), asignamos texto.
                    idUsuarioDisplay = "ADMIN";
                }
            }

            // Si la ID es null por alguna razón, se asigna texto (e.g., si idAdmin era null)
            if (idUsuarioDisplay == null) {
                idUsuarioDisplay = "N/A";
            }
        %>

        <div class="sticky-top">
            <nav class="navbar navbar-expand-lg bg-danger navbar-dark border-5 border-bottom border-primary">
                <div class="container-fluid">
                    <a href="#" class="navbar-brand ms-3"><img class="img-logo" src="imagenes/logo.PNG" width="100"></a>
                    <div id="MenuNavegacion" class="collapse navbar-collapse">
                        <ul class="navbar-nav ms-3">
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="index.jsp">Inicio</a></li>
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="SOBRE.jsp">Sobre Nosotros</a></li>
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="SERVICIOS.jsp">Servicios</a></li>
                            <li class="nav-item h5 ms-4"><a class="nav-link" href="productos.jsp">Productos</a></li>
                        </ul>
                    </div>

                    <ul class="navbar-nav ms-auto align-items-center">
                        <% if (nombre != null && !nombre.isEmpty()) {%>
                        <li class="nav-item dropdown d-flex align-items-center me-3">
                            <a class="nav-link dropdown-toggle text-white d-flex align-items-center" href="#" id="userDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                                <i class="fa-solid fa-user-circle me-2"></i>
                                Bienvenido, <span class="fw-bold ms-1"><%= nombre%></span>
                            </a>
                            <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="userDropdown">
                                <% if ("admin".equalsIgnoreCase(userType)) { %>
                                <li><a class="dropdown-item fw-bold text-danger" href="dashboard.jsp"><i class="fas fa-tachometer-alt me-2"></i> DASHBOARD ADMIN</a></li>
                                <li><hr class="dropdown-divider"></li>
                                    <% } %>
                                <li><a class="dropdown-item" href="perfil.jsp"><i class="fa-solid fa-user-circle me-2"></i> Mi Perfil</a></li>
                                <li><hr class="dropdown-divider"></li>
                                <li><a class="dropdown-item" href="SvCerrarSesion"><i class="fa-solid fa-sign-out-alt me-2"></i> Cerrar Sesion</a></li>
                            </ul>
                        </li>
                        <% } else { %>
                        <li class="nav-item me-3">
                            <a class="nav-link text-white" href="login.jsp"><i class="fa-solid fa-user-circle me-2"></i> Iniciar Sesión</a>
                        </li>
                        <% }%>
                    </ul>
                </div>
            </nav>
        </div>
        <div class="container profile-main-content">
            <div class="row justify-content-center">
                <div class="col-12"> 
                    <div class="profile-card">

                        <div class="header-vet d-flex align-items-center">
                            <i class="fas fa-paw fa-3x me-3"></i> 
                            <div>
                                <h1 class="mb-0 fs-3">Portal de <%= "admin".equalsIgnoreCase(userType) ? "Administración" : "Cliente"%></h1>
                                <p class="lead mb-0 fs-6">Bienvenido, <%= nombre%></p>
                            </div>
                        </div>

                        <div class="card-body p-4 p-md-5">
                            <div class="row">

                                <div class="col-lg-6 mb-4 mb-lg-0 <%= "admin".equalsIgnoreCase(userType) ? "col-12" : ""%>">

                                    <h3 class="mb-4 text-primary"><i class="fas fa-user-circle me-2"></i> Mi Información</h3>

                                    <div class="p-3 border rounded">
                                        <dl class="row mb-0">

                                            <dt class="col-sm-5 text-secondary">Nombre Completo:</dt>
                                            <dd class="col-sm-7 fw-bold"><%= nombreCompleto%></dd> 

                                            <dt class="col-sm-5 text-secondary">ID de Usuario:</dt>
                                            <dd class="col-sm-7 fw-bold text-danger">
                                                <%= idUsuarioDisplay.toString()%>
                                            </dd>

                                            <dt class="col-sm-5 text-secondary">Email:</dt>
                                            <dd class="col-sm-7"><%= email%></dd>

                                            <dt class="col-sm-5 text-secondary">Rol:</dt>
                                            <dd class="col-sm-7"><%= userType%></dd>
                                        </dl>
                                        <hr>
                                        <button class="btn btn-outline-secondary btn-sm" disabled><i class="fas fa-edit me-1"></i> Editar Datos</button>
                                    </div>

                                    <%-- BOTÓN DASHBOARD RÁPIDO PARA ADMIN --%>
                                    <% if ("admin".equalsIgnoreCase(userType)) { %>
                                    <div class="mt-4 d-grid">
                                        <a href="dashboard.jsp" class="btn btn-danger btn-lg">
                                            <i class="fas fa-tachometer-alt me-1"></i> IR AL DASHBOARD DE GESTIÓN
                                        </a>
                                    </div>
                                    <% } %>
                                </div>

                                <%-- 🚨 COLUMNA DERECHA: ACCIONES Y MASCOTAS (SOLO PARA CLIENTE) 🚨 --%>
                                <% if ("USER".equalsIgnoreCase(userType)) { %>
                                <div class="col-lg-6">

                                    <h3 class="mb-4 text-primary"><i class="fas fa-bolt me-2"></i> Acciones Rápidas</h3>
                                    <div class="action-btn-group">
                                        <form action="SvGenerarCita" method="GET" class="d-grid">
                                            <button type="submit" class="btn btn-lg btn-warning">
                                                <i class="fas fa-calendar-plus me-1"></i> PROGRAMAR NUEVA CITA
                                            </button>
                                        </form>
                                        <a href="SvMascota" class="btn btn-lg btn-outline-info d-block">
                                            <i class="fas fa-dog me-1"></i> REGISTRAR MASCOTA
                                        </a>
                                        <a href="SvHistorial" class="btn btn-lg btn-outline-secondary d-block">
                                            <i class="fas fa-history me-1"></i> VER MIS CITAS Y HISTORIAL
                                        </a>
                                    </div>

                                    <h3 class="mb-4 mt-5 text-primary"><i class="fas fa-list-alt me-2"></i> Mis Mascotas Registradas</h3>

                                    <% if (misMascotas != null && !misMascotas.isEmpty()) { %>
                                    <div class="list-group list-group-flush">
                                        <% for (Mascota m : misMascotas) {
                                                String fechaNacimientoFormat = (m.getFechaNacimiento() != null) ? new java.text.SimpleDateFormat("dd/MM/yyyy").format(m.getFechaNacimiento()) : "N/A";
                                        %>
                                        <div class="list-group-item pet-item d-flex justify-content-between align-items-center">
                                            <div>
                                                <h5 class="mb-1 fw-bold"><i class="fas fa-paw me-2 text-danger"></i> <%= m.getNombre()%></h5>
                                                <p class="mb-1 small">
                                                    Especie: **<%= m.getEspecie()%>** | Raza: <%= m.getRaza()%><br>
                                                    Fec. Nacimiento: <%= fechaNacimientoFormat%>
                                                </p>
                                            </div>
                                            <span class="badge bg-secondary rounded-pill">ID: <%= m.getIdMascota()%></span>
                                        </div>
                                        <% } %>
                                    </div>
                                    <% } else { %>
                                    <div class="alert alert-warning text-center" role="alert">
                                        <i class="fas fa-exclamation-circle me-2"></i>
                                        Aún no tienes mascotas registradas. 
                                        <a href="SvMascota" class="alert-link fw-bold">¡Regístra la primera!</a>
                                    </div>
                                    <% } %>

                                    <div class="mt-3">
                                        <a href="perfil.jsp" class="btn btn-sm btn-info w-100">
                                            <i class="fas fa-sync-alt me-1"></i> Recargar/Verificar Mascotas
                                        </a>
                                    </div>

                                </div>
                                <% }%>

                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="text-center mt-5">
                <a href="SvCerrarSesion" class="btn btn-outline-danger btn-sm">Cerrar Sesión Segura</a>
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

        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.0.2/dist/js/bootstrap.bundle.min.js" integrity="sha384-MrcW6ZMFYlzcLA8Nl+NtUVF0sA7MsXsP1UyJoMp4YLEuNSfAP+JcXn/tWtIaxVXM" crossorigin="anonymous"></script>
        <script src="https://code.jquery.com/jquery-3.2.1.slim.min.js" integrity="sha384-KJ3o2DKtIkvYIK3UENzmM7KCkRr/rE9/Qpg6aAZGJwFDMVNA/GpGFF93hXpG5KkN" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js" integrity="sha384-ApNbgh9B+Y1QKtv3Rn7W3mgPxhU9K/ScQsAP7hUibX39j7fakFPskvXusvfa0b4Q" crossorigin="anonymous"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/js/bootstrap.min.js" integrity="sha384-JZR6Spejh4U02d8jOt6vLEHfe/JQGiRRSQQxSfFWpi1MquVdAyjUar5+76PVCmYl" crossorigin="anonymous"></script>    
    </body>
</html>