public class Reserva {
    private int idReserva;
    private String fecha;
    private int horaInicio;
    private int horaFin;
    private int asistentes;
    private Salon salon;
    private Profesor profesor;

    public Reserva(int idReserva, String fecha, int horaInicio, int horaFin, int asistentes, Salon salon, Profesor profesor) {
        this.idReserva = idReserva;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.asistentes = asistentes;
        this.salon = salon;
        this.profesor = profesor;
    }

    public int getIdReserva() {
        return idReserva;
    }

    public String getFecha() {
        return fecha;
    }

    public int getHoraInicio() {
        return horaInicio;
    }

    public int getHoraFin() {
        return horaFin;
    }

    public int getAsistentes() {
        return asistentes;
    }

    public Salon getSalon() {
        return salon;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    @Override
    public String toString() {
        return "Reserva{ idReserva= " + idReserva + ", fecha= " + fecha + ", horaInicio= " + horaInicio + ", horaFin= " + horaFin + ", asistentes= " + asistentes + ", salon= " + salon + ", profesor= " + profesor + '}';
    }
}
