import java.util.ArrayList;

public class Refrigerador {

    private ArrayList<Producto> stock;

    public Refrigerador(){
        this.stock = new ArrayList<>();
    }

    public void agregarProducto(Producto p){
        this.stock.add(p);
    }

    public ArrayList<Producto> buscarPorPais(String pais){
        ArrayList<Producto> filt = new ArrayList<>();
        for(Producto p : this.stock){
            if(p.getPais().equalsIgnoreCase(pais)){
                filt.add(p);
            }
        }
        return filt;
    }

    public ArrayList<Producto> buscarRegrigeradosLote(int loteIn, int loteF){
        ArrayList<Producto> filt = new ArrayList<>();
        for(Producto p : this.stock){
            if (p instanceof ProductoRefrigerado){
                if(((ProductoRefrigerado)p).getLote()>=loteIn && ((ProductoRefrigerado)p).getLote()<=loteF){
                    filt.add(p);
                }
            }
        }
        return filt;
    }

    int cantidadFrescos(){
        int frescos = 0;
        for(Producto p : this.stock){
            if(p instanceof ProductoFresco){
                frescos++;
            }
        }
        return frescos;
    }
}
