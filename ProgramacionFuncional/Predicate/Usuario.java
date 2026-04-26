package ProgramacionFuncional.Predicate;

class Usuario {
    String nombre;
    boolean activo;

    Usuario(String nombre, boolean activo) {
        this.nombre = nombre;
        this.activo = activo;
    }

    public boolean isActivo() {
        return activo;
    }

    public String getNombre() {
        return nombre;
    }
}