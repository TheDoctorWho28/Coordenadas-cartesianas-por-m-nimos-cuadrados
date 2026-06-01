import java.lang.Math;
import java.lang.*; 

public class Clase_Exponencial extends Minimos_Cuadrados_SuperClase{
     private double Ds;
     private double A;
     private double a;
     private double B;
     private double R;
     //Constructor de default
     public Clase_Exponencial(int _n, double _sx,double _sxx,double _slny,double _sxlny,double _slny2){
          super(_n);
          this.Ds=_n*_sxx-Math.pow(_sx,2);
          this.A=(_slny*_sxx-_sx*_sxlny)/this.Ds;
          this.a=Math.exp(this.A);
          this.B=(_n*_sxlny-_sx*_slny)/this.Ds;
          this.R=_sxlny/(Math.sqrt(_sxx)*_slny);
          /*System.out.println("Ds = "+this.Ds);
          System.out.println("\nA = "+this.A);
            System.out.println("\nB = "+this.B);
            System.out.println("\nR = "+this.R);*/
          //System.out.println("\n El coeficiente de corelacion resultante de la evaluación exponencial es "+this.R);
          if(Double.isNaN(this.R)||(Double.isNaN(this.a))||(Double.isNaN(this.B))){
              //(this.a==Double.NaN)||(this.B==Double.NaN)||  
              System.out.println("\n************************************************************************************************************************************************************************");
              System.out.println("Despues de realizar varios intentos sin exito \nhe determinado que no existe ninguna funcion de forma Exponencial \nque pueda dar una prediccion acertada en base a los datos proporcionados");
              System.out.println("**************************************************************************************************************************************************************************");
             }else{
               System.out.println("************************************************************************************************************************************************************************************************************************************************************************************");
               System.out.println("El coeficiente de corelacion resultante de la evaluación exponencial es "+this.R);
               //System.out.println("************************************************************************************************************************************************************************************************************************************************************************************");
               if(this.R==0){
                 // System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                 System.out.println("\nNo existe correlación exponencial, es decir, \nlos valores proporcionados no se semejan o tienen un comportamiento exponencial");
                 System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n\n");
               }
               if(Math.abs(this.R)==1){
                   // System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                   System.out.println("\nExiste correlación exponencial perfecta, es decir, \nlos valores proporcionados son exactamente un comportamiento exponencial\n");
                   System.out.println("Con base en los datos que me ha proporcionado y\nllevando a cabo una serie de pruebas matematicas\nse ha generado la funcion exponencial\nque tiene la forma de Y="+this.a+"*e^("+this.B+"x)");
                   System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n\n");
               }
               if((0.5<Math.abs(this.R))&&(Math.abs(this.R)<1)){
                   //  System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                   System.out.println("\nExiste correlación exponencial aceptable, es decir, \nlos valores proporcionados son muy similares a un comportamiento exponencial\n");
                   System.out.println("Con base en los datos que me ha proporcionado y\nllevando a cabo una serie de pruebas matematicas\nse ha generado la funcion exponencial\nque tiene la forma de Y="+this.a+"*e^("+this.B+"x)");
                   System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n\n");
               }
               if((0<Math.abs(this.R))&&(Math.abs(this.R)<0.5)){
                 //   System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                 System.out.println("\nExiste correlación exponencial poco aceptable, es decir, \nlos valores proporcionados son poco similares a un comportamiento exponencial\n");
                 System.out.println("Con base en los datos que me ha proporcionado y\nllevando a cabo una serie de pruebas matematicas\nse ha generado la funcion exponencial\nque tiene la forma de Y="+this.a+"*e^("+this.B+"x)");
                 System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n\n");
               }
          }
     }
     //Y=+this.a+*e^(+this.B+x)
     public double getA(){
        return this.A;
     }
     public double geta(){
       return this.a;
     }
     public double getB(){
       return this.B;
     }
}