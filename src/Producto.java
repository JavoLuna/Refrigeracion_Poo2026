public abstract class Producto {

    private String fechaC, pais, fechaE;
    private int lote;

    public Producto(String fechaC, String Pais, int lote, String fechaE) {
        this.fechaC = fechaC;
        this.pais = Pais;
        this.lote = lote;
        this.fechaE = fechaE;
    }

    public void setFechaC(String fechaC) {
        this.fechaC = fechaC;
    }
    public void setFechaE(String fechaE) {
        this.fechaE = fechaE;
    }
    public void setLote(int lote) {
        this.lote = lote;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public int getLote() {
        return lote;
    }
    public String getFechaC() {
        return fechaC;
    }
    public String getPais() {return pais;}
    public String getFechaE() {return fechaE;}

    @Override
    public String toString() {
        return "Lote: " + lote + " | Origen: " + pais + " | Fecha envasado: " + fechaE + " | Vence: " + fechaC;
    }
}

class ProductoFresco extends Producto {
    private int peso;

    public ProductoFresco(String fechaC, String Pais, int lote, String fechaE, int peso) {
        super(fechaC, Pais, lote,  fechaE);
        this.peso = peso;
    }

    @Override
    public String toString(){
        return super.toString() + " | Peso: " + peso + "Kg";
    }
}

class ProductoRefrigerado extends Producto {
    private int codigo;

    public ProductoRefrigerado(String fechaC, String Pais, int lote, String fechaE, int codigo){
        super(fechaC, Pais, lote,  fechaE);
        this.codigo = codigo;
    }
    @Override
    public String toString(){
        return super.toString() + " | Codigo de Supervisión: " + codigo;
    }
}

class ProductoCongelado extends Producto {
    private double temp;

    public ProductoCongelado(String fechaC, String Pais, int lote, String fechaE, double temp) {
        super(fechaC, Pais, lote,  fechaE);
        this.temp = temp;
    }

    @Override
    public String toString(){
        return super.toString() + " | Temperatura recomendada: " + temp +"°C";
    }
}