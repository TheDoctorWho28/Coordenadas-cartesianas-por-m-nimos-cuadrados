import java.lang.Math;
public class Clase_lineal extends Minimos_Cuadrados_SuperClase{
    // Datos de la clase
    private double Ds;
    private double A;
    private double B;
    private double R;
    //Constructor de default
    public Clase_lineal(int _n, double _ds, double _a, double _b, double _r){
        super(_n);
        this.Ds=_ds;
        this.A=_a;
        this.B=_b;
        this.R=_r;
        /*System.out.println("Ds = "+this.Ds);
        System.out.println("A = "+this.A);
        System.out.println("B = "+this.B);
        System.out.println("R = "+this.R);*/
        
    }
    public double getA(){
       return this.A;
    }
        public double getB(){
        return this.B;
    }
        public double getR(){
        return this.R;
    }
}