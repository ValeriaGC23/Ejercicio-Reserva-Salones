import Exceptions.*;

public class SistemaReservas {
    private static final int HORA_MIN = 7;
    private static final int HORA_MAX = 20;
    private static final int DURACION_MAX_HORAS = 3;

    private Salon[] salones;
    private int nSalones;
    private Profesor[] profesores;
    private int nProfesores;
    private Reserva[] reservas;
    private int nReservas;
    private int consecutivoReserva;

    public SistemaReservas() {
        this.salones = new Salon[10];
        this.nSalones = 0;
        this.profesores = new Profesor[10];
        this.nProfesores = 0;
        this.reservas = new Reserva[50];
        this.nReservas = 0;
        this.consecutivoReserva = 1;
    }

    public void registrarSalon(String codigo, int capacidad, String ubicacion) throws SalonDuplicadoException {
        if (buscarSalonPorCodigo(codigo) != null) {
            throw new SalonDuplicadoException("Ya existe un salón con código: " + codigo);
        } else{
            Salon salon = new Salon(codigo, capacidad, ubicacion);
            salones[nSalones] = salon;
            nSalones++;
        }
    }

    public void registrarProfesor(String id, String nombre, String correo) throws ProfesorDuplicadoException {
        if (buscarProfesorPorId(id) != null) {
            throw new ProfesorDuplicadoException("Ya existe un profesor con id: " + id);
        } else{
            Profesor profesor = new Profesor(id, nombre, correo);
            profesores[nProfesores] = profesor;
            nProfesores++;
        }
    }

    public int crearReserva(String fecha, int horaInicio, int horaFin, int asistentes, String codigoSalon, String idProfesor) throws FechaInvalidaException, HorarioInvalidoException, CapacidadInvalidaException, CupoMaximoException, SalonNoExisteException, ProfesorNoExisteException, ReservaSolapadaException {
        
        if (!fechaValida(fecha)) {
            throw new FechaInvalidaException("Fecha inválida. Use formato YYYY-MM-DD: " + fecha);
        }
        if (horaInicio < HORA_MIN || horaInicio > HORA_MAX || horaFin < HORA_MIN || horaFin > HORA_MAX) {
            throw new HorarioInvalidoException("Las horas deben estar entre " + HORA_MIN + " y " + HORA_MAX);
        }
        if (horaInicio >= horaFin) {
            throw new HorarioInvalidoException("La hora de inicio debe ser menor que la hora de fin");
        }
        if ((horaFin - horaInicio) > DURACION_MAX_HORAS) {
            throw new HorarioInvalidoException("La duración máxima de una reserva es de " + DURACION_MAX_HORAS + " horas");
        }
        if (asistentes <= 0) {
            throw new CapacidadInvalidaException("El número de asistentes debe ser mayor que 0");
        }
        if (buscarSalonPorCodigo(codigoSalon) == null) {
            throw new SalonNoExisteException("No existe el salón con código: " + codigoSalon);
        }
        if (asistentes > buscarSalonPorCodigo(codigoSalon).getCapacidad()) {
            throw new CupoMaximoException("Los asistentes (" + asistentes + ") superan la capacidad del salón (" + buscarSalonPorCodigo(codigoSalon).getCapacidad() + ")");
        }
        if (buscarProfesorPorId(idProfesor) == null) {
            throw new ProfesorNoExisteException("No existe el profesor con id: " + idProfesor);
        }
        Reserva nueva = new Reserva(consecutivoReserva, fecha, horaInicio, horaFin, asistentes, buscarSalonPorCodigo(codigoSalon), buscarProfesorPorId(idProfesor));
        if (existeReservaSolapada(nueva)) {
            throw new ReservaSolapadaException("Ya existe una reserva que se cruza en fecha y horario para este salón");
        }
        reservas[nReservas] = nueva;
        nReservas++;
        return consecutivoReserva++;
    }

    public void cancelarReserva(int id) throws ReservaNoExisteException {
        boolean existeReserva = false;
        for (int i = 0; i < nReservas; i++) {
            if (reservas[i].getIdReserva() == id) {
                // Desplazar hacia la izquierda
                for (int j = i; j < nReservas - 1; j++) {
                    reservas[j] = reservas[j + 1];
                }
                reservas[--nReservas] = null;
                System.out.println("Reserva #" + id + " cancelada.");
                existeReserva = true;
            }
        }
        if (existeReserva == false) {
            throw new ReservaNoExisteException("No existe la reserva con id: " + id);
        }
    }

    public void listarReservasPorFecha(String fecha) throws FechaInvalidaException {
        if (!fechaValida(fecha)) {
            throw new FechaInvalidaException("Fecha inválida. Use formato YYYY-MM-DD");
        }
        for (int i = 0; i < nReservas; i++) {
            if (reservas[i].getFecha().equals(fecha)) {
                System.out.println(reservas[i]);
            }
        }
    }

    public void mostrarSalonesDisponibles(String fecha, int horaInicio, int horaFin) throws FechaInvalidaException, HorarioInvalidoException {
        if (!fechaValida(fecha)) {
            throw new FechaInvalidaException("Fecha inválida. Use formato YYYY-MM-DD");
        }
        if (horaInicio < HORA_MIN || horaInicio > HORA_MAX || horaFin < HORA_MIN || horaFin > HORA_MAX) {
            throw new HorarioInvalidoException("Las horas deben estar entre " + HORA_MIN + " y " + HORA_MAX);
        }
        if (horaInicio >= horaFin) {
            throw new HorarioInvalidoException("La hora de inicio debe ser menor que la hora de fin");
        }
        for (int i = 0; i < nSalones; i++) {
            Salon s = salones[i];
            boolean disponible = true;
            for (int j = 0; j < nReservas; j++) {
                Reserva r = reservas[j];
                if (r.getSalon().getCodigo().equals(s.getCodigo()) && r.getFecha().equals(fecha)) {
                    if (r.getHoraInicio() < horaFin && r.getHoraFin() > horaInicio) {
                        disponible = false;
                        break;
                    }
                }
            }
            if (disponible) {
                System.out.println(s.toString());
            }
        }
    }

    private Salon buscarSalonPorCodigo(String codigo) {
        for (int i = 0; i < nSalones; i++) {
            if (salones[i].getCodigo().equals(codigo)) {
                return salones[i];
            }
        }
        return null;
    }

    private Profesor buscarProfesorPorId(String id) {
        for (int i = 0; i < nProfesores; i++) {
            if (profesores[i].getId().equals(id)) {
                return profesores[i];
            }
        }
        return null;
    }

    private boolean existeReservaSolapada(Reserva nueva) {
    for (int i = 0; i < nReservas; i++) {
        if (reservas[i].getSalon().getCodigo().equals(nueva.getSalon().getCodigo()) &&
            reservas[i].getFecha().equals(nueva.getFecha()) &&
            (reservas[i].getHoraInicio() < nueva.getHoraFin() || reservas[i].getHoraFin() > nueva.getHoraInicio())) {
            return true;
        }
    }
    return false;
    }

    private boolean fechaValida(String fecha) {
        if (fecha == null || fecha.length() != 10) return false;
        if (fecha.charAt(4) != '-' || fecha.charAt(7) != '-') return false;
        try {
            int anio = Integer.parseInt(fecha.substring(0, 4));
            int mes = Integer.parseInt(fecha.substring(5, 7));
            int dia = Integer.parseInt(fecha.substring(8, 10));
            if (mes < 1 || mes > 12) return false;
            if (dia < 1 || dia > 31) return false;
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
