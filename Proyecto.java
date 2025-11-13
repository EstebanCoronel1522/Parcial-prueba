
package ParcialRecuperatorio;

import java.util.Objects;


public abstract class Proyecto {
   
    private String nombre;
    private String equipoResponsable;
    private EstadoProyecto estadoActual;

    public Proyecto(String nombre, String equipoResponsable, EstadoProyecto estadoActual) {
        this.nombre = nombre;
        this.equipoResponsable = equipoResponsable;
        this.estadoActual = estadoActual;
    }
       public String getNombre() {
        return nombre;
    }

    public String getEquipoResponsable() {
        return equipoResponsable;
    }

    public EstadoProyecto getEstadoActual() {
        return estadoActual;
   
    }

    public void setEstadoActual(EstadoProyecto estadoActual) {
        this.estadoActual = estadoActual;
    }
        @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Proyecto)) return false;
        Proyecto proyecto = (Proyecto) o;
        return nombre.equals(proyecto.nombre) &&
               equipoResponsable.equals(proyecto.equipoResponsable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre.equals(equipoResponsable));
    }

    /*public boolean existeProyecto (Proyecto proyecto){
        if (this.getNombre().equals(proyecto.getNombre()) && this.getEquipoResponsable().equals(proyecto.getEquipoResponsable())){
            return true;
        }
        return false;
    }*/
    
    protected String muestra(){
        StringBuilder sb= new StringBuilder();
        sb.append ("Nombre proyecto: " + this.getNombre() + " ");
        sb.append ("Estado actual: " + this.getEstadoActual() + " ");
        sb.append ("Atributo del proyecto " + this.getEquipoResponsable() + " ");
        return(sb.toString());
    }
    @Override
    public String toString(){
        return this.muestra();
    }
}
