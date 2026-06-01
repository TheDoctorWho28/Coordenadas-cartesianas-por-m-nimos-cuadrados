import java.lang.Math;
public class Clase_Cuadratica extends Minimos_Cuadrados_SuperClase{
       private double A;
       private double B;
       private double C;
       private double S1;
       private double S2;
       private double S3;
       private double S4;
       private double S5;
       private double SX;
       private double SY;
       private double SXX;
       //Constructor de default
        public Clase_Cuadratica(int _n,double _S1,double _S2,double _S3,double _S4,double _S5,double _sx,double _sy,double _sxx){
            super(_n);
            this.S1=_S1;
            this.S2=_S2;
            this.S3=_S3;
            this.S4=_S4;
            this.S5=_S5;
            
            /*B=(s1*s2-s3*s4)/(s5*s2-(s4*s4));        
            C=(s5*s3-s4*s1)/(s5*s2-(s4*s4));
            A=(SY-SX*B-SXX*C)/N;*/
       }
       public void setN(int xn){
           this.n=xn;
       }
       public void setB(){
          this.B=(this.S1*this.S2-this.S3*this.S4)/(this.S5*this.S2-(this.S4*this.S4));
       }
       public void setC(){
         this.C=(this.S5*this.S3-this.S4*this.S1)/(this.S5*this.S2-(this.S4*this.S4));
       }
       public void setA(){
           this.A=(this.SY-this.SX*this.B-this.SXX*this.C)/this.n;
       }
       public double getA(){
           return this.A;
       }
       public double getB(){
           return this.B;
       }
       public double getC(){
           return this.C;
       }
}