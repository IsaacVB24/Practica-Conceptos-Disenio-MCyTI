package mx.uam.is.practicadiseno.negocio;

public class ManejadorProxy implements Manejador {

    private final Manejador manejador;

    public ManejadorProxy(Manejador manejador) {
        this.manejador = manejador;
    }

    @Override
    public String[] dameDatos() {
        return manejador.dameDatos();
    }

    @Override
    public boolean agrega(String dato) {
        return manejador.agrega(dato);
    }

    @Override
    public boolean borra(String dato) {
        return manejador.borra(dato);
    }

    @Override
    public void finaliza() {
        manejador.finaliza();
    }

    @Override
    public boolean agregaObservador(Observador o) {
        System.out.println("Se invocó el método agregaObservador(Observador o)");
        return manejador.agregaObservador(o);
    }

    @Override
    public boolean quitaObservador(Observador o) {
        return manejador.quitaObservador(o);
    }
    
}
