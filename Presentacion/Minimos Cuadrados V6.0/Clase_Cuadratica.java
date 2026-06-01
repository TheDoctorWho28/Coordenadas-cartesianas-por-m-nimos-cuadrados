import java.lang.Math;
public class Clase_Cuadratica extends Minimos_Cuadrados_SuperClase{
       private double A;
       private double B;
       private double C;
       private double s1;
       private double s2;
       private double s3;
       private double s4;
       private double s5;
        //Constructor de default
        public Clase_Cuadratica(int _n, double _sx, double _sx2,double _sy, double _sxy, double _sx3,double _sx4, double _sx2y){
            super(_n);
            this.s1=_sxy-_sx*(_sy/_n);
            this.s2=_sx4-(_sx2*_sx2)/_n;
            this.s3=_sx2y-(_sx2)*(_sy)/_n;
            this.s4=_sx3-(_sx2)*(_sx)/_n;
            this.s5=_sx2-(_sx*_sx)/_n;
            //--------------------------------------
            this.B=(this.s1*this.s2-this.s3*this.s4)/(this.s5*this.s2-(this.s4*this.s4));        
            this.C=(this.s5*this.s3-this.s4*this.s1)/(this.s5*this.s2-(this.s4*this.s4));
            this.A=(_sy-_sx*this.B-_sx2*this.C)/_n;
            if((Double.isNaN(this.B))||(Double.isNaN(this.A))||(Double.isNaN(this.C))){
                System.out.println("\n***************************************************************************************************************************************************************************");
               System.out.println("Despues de realizar varios intentos\tsin exito\nhe determinado que no existe ninguna funcion de forma cuadratica que pueda dar una prediccion acertada en base a los datos proporcionados\n");
               System.out.println("***************************************************************************************************************************************************************************");
            }else{
              System.out.println("**********************************************************************************************************************************************************");
              System.out.println(" La funcion que se encontro \n  en forma cuadratica tiene la forma de\n   Y=("+this.A+")+("+this.B+")X+("+this.C+")X^2");
              System.out.println("************************************************************************************************************************************************************");
            }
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