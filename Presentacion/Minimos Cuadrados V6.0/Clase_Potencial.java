import java.lang.Math;
import java.lang.*; 
public class Clase_Potencial extends Minimos_Cuadrados_SuperClase{
    private double Ds;
    private double A;
    private double a;
    private double B;
    private double R;
    //Constructor de default
     public Clase_Potencial(int _n, double _slny, double _slnx, double _slnxlny, double _slnx2, double _slny2){
       super(_n);
       this.Ds=_n*_slnx2-(Math.pow(_slnx,2));
       this.A=(_slny*_slnx2-_slnx*_slnxlny)/this.Ds;
       this.a=Math.exp(this.A);
       this.B=(_n*_slnxlny-_slnx*_slny)/this.Ds;
       this.R=_slnxlny/(Math.sqrt(_slnx2*_slny2));
         if(Double.isNaN(this.R)){
                //(this.a==Double.NaN)||(this.B==Double.NaN)||(
                System.out.println("\n***************************************************************************************************************************************************************************");
                System.out.println("Despues de realizar varios intentos sin exito \nhe determinado que no existe ninguna funcion de forma Potencial \nque pueda dar una prediccion acertada en base a los datos proporcionados");
                System.out.println("*****************************************************************************************************************************************************************************");
             }else{
                System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                System.out.println("El coeficiente de corelacion de la evaluacion potencial da un total de CO="+this.R);
                if(this.R==0){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nNo existe correlación exponencial, es decir, los valores proporcionados no se semejan o tienen un comportamiento potencial");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
                if(Math.abs(this.R)==1){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nExiste correlación exponencial perfecta, es decir, los valores proporcionados son exactamente un comportamiento potencial\n");
                    System.out.println("La funcion construida con la forma logaritmica\nusando los datos que me proporciono\n se obtiene la forma de Y="+this.a+"X^("+this.B+")");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
                if((0.5<=Math.abs(this.R))&&(Math.abs(this.R)<1)){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nExiste correlación exponencial aceptable, es decir, los valores proporcionados son muy similares a un comportamiento potencial\n");
                    System.out.println("La funcion construida con la forma logaritmica\nusando los datos que me proporciono\n se obtiene la forma de Y="+this.a+"X^("+this.B+")");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
                if((0<Math.abs(this.R))&&(Math.abs(this.R)<0.5)){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nExiste correlación potencial poco aceptable, es decir, los valores proporcionados son poco similares a un comportamiento potencial\n");
                    System.out.println("La funcion construida con la forma potencial\nusando los datos que me proporciono\n se obtiene la forma de Y="+this.a+"X^("+this.B+")");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
         }
    } 
    public double geta(){
      return this.a;
    }
    public double getB(){
       return this.B;
    }
}