import java.lang.Math;
import java.lang.*; 
public class Clase_Potencial extends Minimos_Cuadrados_SuperClase{
    private double SLNY;
    private double SLNX;
    private double SLNXLNY;
    private double SLNX2;
    private double SLNY2;
    private double DS;
    
    private double A;
    private double a;
    private double B;
    private double R;
    //Constructor de default
     public Clase_Potencial(int _n, double _slny, double _slnx, double _slnxlny, double _slnx2, double _slny2, double _ds){
       super(_n);
       this.DS=_ds;
       this.SLNY=_slny;
       this.SLNX=_slnx;
       this.SLNXLNY=_slnxlny;
       this.SLNX2=_slnx2;
       this.SLNY2=_slny2;
       /*this.Ds=_n*_slnx2-(Math.pow(_slnx,2));
       this.A=(_slny*_slnx2-_slnx*_slnxlny)/this.Ds;
       this.a=Math.exp(this.A);
       this.B=(_n*_slnxlny-_slnx*_slny)/this.Ds;
       this.R=_slnxlny/(Math.sqrt(_slnx2*_slny2));*/
    } 
    public void setN(int _n_){
        this.n=_n_;
    }
    public void setA(){
      this.A=(this.SLNY*this.SLNX2-this.SLNX*this.SLNXLNY)/this.DS;
    }
    public void setR(){
       this.R=this.SLNXLNY/(Math.sqrt(this.SLNX2*this.SLNY2));
    }
    public void seta(){
      this.a=Math.exp(this.A);
    }
    public void setB(){
        this.B=(this.n*this.SLNXLNY-this.SLNY*this.SLNY)/this.DS;
    }
    public double getR(){
      return this.R;
    }
    public double geta(){
      return this.a;
    }
    public double getB(){
       return this.B;
    }
}