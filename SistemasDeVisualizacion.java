package ParcialRecuperatorio;

public class SistemasDeVisualizacion extends Proyecto{
   
    private int cantidadGraficosGenerados;
    public SistemasDeVisualizacion(int cantidadGraficosGenerados, String nombre, String equipoResponsable, EstadoProyecto estadoActual) {
        super(nombre, equipoResponsable, estadoActual);
        this.cantidadGraficosGenerados = cantidadGraficosGenerados;
    }
    
    
      public int getCantidadGraficosGenerados() {
        return cantidadGraficosGenerados;
      }
        @Override
    public String toString() {
        return "SistemasDeVisualizacion{"+ super.toString() + "cantidadGraficosGenerados=" + cantidadGraficosGenerados + '}';
    }
      /* @Override
    public String toString(){
        StringBuilder sb= new StringBuilder();
        sb.append(super.toString());
        sb.append ("Cantidad de graficos generados: " + this.getCantidadGraficosGenerados() + " ");
        return(sb.toString());
    }*/

  
  
}
