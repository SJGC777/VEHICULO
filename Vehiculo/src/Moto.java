
public class Moto extends Vehiculo implements Transportable {
    private String tipo;
    
    public Moto(String marca, String modelo, int año) {
        super(marca, modelo, año);
        this.tipo = "Desconocido";
    }
    public Moto(String marca, String modelo, int año, String tipo){
        super(marca, modelo, año);
        this.tipo = tipo;
    }
    
    @Override
    public void arrancar() {
        System.out.println("La moto " + marca + " esta arrancando.");
    }
    
    @Override
    public void detener() {
        System.out.println("La moto " + marca + " se ha detenido.");
    }
    
    @Override
    public int capacidadTransporte(){
        return 2;
    }
}

        
