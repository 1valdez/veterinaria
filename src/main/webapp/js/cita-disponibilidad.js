// cita-disponibilidad.js
// Asume que window.contexto ha sido definido previamente en generarCita.jsp

document.addEventListener('DOMContentLoaded', function () {
    // 🚨 Recuperamos el contexto de la ventana global 🚨
    const contexto = window.contexto || document.getElementById('contextPath')?.value || '';

    // Ruta final del Servlet, usando el contexto para que sea absoluta
    const RUTA_API = contexto + "/api/disponibilidad";

    const fechaInput = document.getElementById('fechaCita');
    const horaSelect = document.getElementById('horaCita');
    const btnReservar = document.getElementById('btn-reservar');
    const msgDisponibilidad = document.getElementById('disponibilidad-msg');

    // -------------------- CONSTANTES DE HORARIO --------------------
    const HORARIO_APERTURA = 9; // 9 AM
    const HORARIO_CIERRE = 18; // 6 PM
    const minDate = (function () { // Función auto-ejecutable para calcular la fecha mínima (Hoy)
        const today = new Date();
        const year = today.getFullYear();
        const month = String(today.getMonth() + 1).padStart(2, '0');
        const day = String(today.getDate()).padStart(2, '0');
        return `${year}-${month}-${day}`;
    })();

    fechaInput.setAttribute('min', minDate);

    // 1. FUNCIÓN GENERADORA DE RANGOS DE HORA
    function generarHorarios(horasOcupadas) {
        horaSelect.innerHTML = '<option value="" disabled selected>-- Elija la hora --</option>';
        let disponibleEnDia = false;

        for (let h = HORARIO_APERTURA; h < HORARIO_CIERRE; h++) {
            const startHour = String(h).padStart(2, '0');
            const endHour = String(h + 1).padStart(2, '0');
            const startTime = `${startHour}:00`;
            const displayTime = `${startHour}:00 - ${endHour}:00`;

            const isOccupied = horasOcupadas.includes(startTime);

            if (!isOccupied) {
                const option = document.createElement('option');
                option.value = startTime;
                option.textContent = displayTime;
                horaSelect.appendChild(option);
                disponibleEnDia = true;
            }
        }

        // Actualizar estado del selector y botón
        horaSelect.disabled = !disponibleEnDia;
        if (disponibleEnDia) {
            msgDisponibilidad.textContent = 'Horarios disponibles. Proceda con la reserva.';
            msgDisponibilidad.style.color = 'green';
        } else {
            msgDisponibilidad.textContent = 'No hay horas disponibles para este día.';
            msgDisponibilidad.style.color = 'red';
        }
        btnReservar.disabled = !disponibleEnDia;
    }

    // 2. FUNCIÓN PRINCIPAL: CONSULTAR DISPONIBILIDAD VÍA AJAX
    async function consultarDisponibilidad() {
        const fecha = fechaInput.value;

        if (!fecha || fecha < minDate) {
            horaSelect.innerHTML = '<option value="" disabled selected>-- Seleccione un día válido --</option>';
            horaSelect.disabled = true;
            btnReservar.disabled = true;
            msgDisponibilidad.textContent = '';
            return;
        }

        horaSelect.innerHTML = '<option value="" disabled selected>Cargando...</option>';
        btnReservar.disabled = true;
        msgDisponibilidad.textContent = 'Verificando horarios...';
        msgDisponibilidad.style.color = 'orange';

        try {
            // 🚨 LLAMADA AJAX CORREGIDA: Usa la RUTA_API absoluta
            const response = await fetch(`${RUTA_API}?fecha=${fecha}`);

            if (!response.ok) {
                // Leer el mensaje de error del servidor si es posible (ej: 500)
                // Es probable que si response.ok es falso, el servidor haya lanzado un error 500
                const errorDetail = response.status === 500 ? 'Error interno del servidor. Revise el log.' : `Error HTTP ${response.status}.`;
                throw new Error(errorDetail);
            }

            const horasOcupadas = await response.json();
            generarHorarios(horasOcupadas);

        } catch (error) {
            console.error("Error AJAX:", error);
            msgDisponibilidad.textContent = `❌ Error al cargar horarios. (${error.message})`;
            msgDisponibilidad.style.color = 'red';
            horaSelect.innerHTML = '<option value="">Error de carga</option>';
            horaSelect.disabled = true;
            btnReservar.disabled = true;
        }
    }

    // 3. Asignar Event Listener
    fechaInput.addEventListener('change', consultarDisponibilidad);
});