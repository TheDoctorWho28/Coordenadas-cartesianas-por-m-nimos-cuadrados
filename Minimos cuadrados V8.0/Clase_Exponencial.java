import java.lang.Math;
import java.lang.*; 

public class Clase_Exponencial extends Minimos_Cuadrados_SuperClase{
     private double Ds;
     private double A;
     private double a;
     private double B;
     private double R;
     
     private double DS;
     private double SX;
     private double SXX;
     private double SLNY;
     private double SXLNY;
     private double SLNY2;
     
     //Constructor de default
     public Clase_Exponencial(int _n, double ds, double _sx,double _sxx,double _slny,double _sxlny,double _slny2){
          super(_n);
          //this.Ds=_n*_sxx-Math.pow(_sx,2);}
          this.DS=ds;
          this.SX=_sx;
          this.SXX=_sxx;
          this.SLNY=_slny;
          this.SXLNY=_sxlny;
          this.SLNY2=_slny2;
          /*A=(slny*sxx-sx*sxlny)/Ds;
          a=Math.exp(this.A);
          B=(n*sxlny-sx*slny)/this.Ds;
          R=sxlny/(Math.sqrt(sxx)*slny);
          R=sxlny/(Math.sqrt(sxx)*slny);*/
          
     }
     //Y=+this.a+*e^(+this.B+x)
     public void setN(int xn){
           this.n=xn;
       }
     public void setA(){
        this.A=(this.SLNY*this.SXX-this.SX*this.SXLNY)/this.DS;
     }
     public void seta(){
        this.a=Math.exp(this.A);
     }
     public void setB(){
        this.B=(this.n*this.SXLNY-this.SX*this.SLNY)/this.DS;
     }
     public void setR(){
        this.R=this.SXLNY/(Math.sqrt(this.SXX)*this.SLNY);
     }
     public double getA(){
        return this.A;
     }
     public double geta(){
       return this.a;
     }
     public double getB(){
       return this.B;
     }
     public double getR(){
        return this.R;
     }
}