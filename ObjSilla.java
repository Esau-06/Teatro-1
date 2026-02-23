public class ObjSilla {
    private int NumSilla;
    private int Fila;
    private int Columna;
    private double Precio;

    public ObjSilla(){
    }

    public ObjSilla(int numSilla, int fila, int columna, double precio){
        NumSilla = numSilla;
        Fila = fila;
        Columna = columna;
        Precio = precio;
    }

    public int getNumSilla(){
        return NumSilla;
    }

    public void setNumSilla(int numSilla){
        NumSilla = numSilla;
    }

    public int getFila(){
        return Fila;
    }

    public void setFila(int fila){
        Fila = fila;
    }

    public int getColumna(){
        return Columna;
    }

    public void setColumna(int columna){
        Columna = columna;
    }

    public double getPrecio(){
        return Precio;
    }

    public void setPrecio(double precio){
        Precio = precio;
    }

}
