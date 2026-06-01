    //
// Superclase Empleado

public class Minimos_Cuadrados_SuperClase{
    
    // Atributos o Variables
    protected int n;
    //protected double xr;
    //, double _sx, double _sy, double _sxy, double _sx2, double _sx3, double _sx4, double _sx2y
    //--------------------------------------
    // Metodos de entrada de datos -setters-
    //--------------------------------------
    public Minimos_Cuadrados_SuperClase(int xn){
       this.n = xn; 
       //this.xr=r;
       /*this.sx=_sx;
       this.sx2=_sx2;
       this.sxy=_sxy;
       this.sx=_sx;
       this.sy=_sy;*/
    }
    public int getN(){
        return this.n;
    }
    /*public double getR(){
        return this.xr;
    }*/
    /*
    public double getSY(){
        return this.sy;
    }
    public double getSX(){
        return this.sx;
    }
    public double getSXX(){
        return this.sx2;
    }
    public double getSXXX(){
        return this.sx3;
    }
    public double getSXXXX(){
        return this.sx4;
    }
    public double getSXXY(){
        return this.sx2y;
    }
    public double getSXY(){
        return this.sxy;
    }*/
}

