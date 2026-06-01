import java.lang.Math;
public class Clase_lineal extends Minimos_Cuadrados_SuperClase{
    // Datos de la clase
    private double Ds;
    private double A;
    private double B;
    private double R;
    //Constructor de default
    public Clase_lineal(int _n, double _sxx, double _syy,double _sxy,double _sx,double _sy){
        super(_n);
        this.Ds=_n*_sxx-(_sx*_sx);
        this.A=(_sy*(_sxx-_sx)*_sxy)/this.Ds;
        this.B=(_n*(_sxy-_sx)*_sy)/this.Ds;
        this.R=(_sxy/(Math.sqrt(_sxx*_syy)));
        /*System.out.println("Ds = "+this.Ds);
        System.out.println("A = "+this.A);
        System.out.println("B = "+this.B);
        System.out.println("R = "+this.R);*/
        if(Double.isNaN(this.R)||Double.isNaN(this.A)||Double.isNaN(this.B)){
            System.out.println("\n********************************************************************************************************************************************************************");
            System.out.println("Despues de realizar varios intentos sin exito \nhe determinado que no existe ninguna funcion de forma lineal \nque pueda dar una prediccion acertada en base a los datos proporcionados");
            System.out.println("**********************************************************************************************************************************************************************");
        }else{
             System.out.println("************************************************************************************************************************************************************************************************************************************************************************************");
             System.out.println("El Coeficiente de corelacion que me ayudo a deterinar\nsi la funcion que estos datos seguian era lineal me dio un total de "+this.R);
             if(this.R==0){
                //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                System.out.println("\nMediante diversos calculos en base a los datos que me porporcionaron he determinado que\nno existe corelacion lineal, es decir, \nlos valores que me proporciono no se asemejan o no tienen un comportamiento lineal.");
                System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
             }
             if(Math.abs(this.R)==1){
                 //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                 System.out.println("\n\tEXCELENTE\n\tExiste correlación lineal perfecta, es decir, \nlos valores proporcionados\n\tson exactamente un comportamiento lineal");
                 //System.out.println("\n\n");    
                 System.out.println("\t\t La funcion lineal exacta que se da en base a los datos que me proporciono tiene la forma de \t Y=("+this.A+")+("+this.B+")x");
                 System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
             }
             if(((Math.abs(this.R))>=0.5)&&((Math.abs(this.R))<1)){
                 //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                 System.out.println("\nExiste correlación lineal aceptable, es decir, \nlos valores proporcionados son muy similares a un comportamiento lineal");
                 System.out.println("\nLa funcion lineal mas aproximada que se da en base a los datos que me proporciono\ntiene la forma de \n\t Y=("+this.A+")+("+this.B+")x");
                 System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
             }
             if((0<(Math.abs(this.R)))&&((Math.abs(this.R))<0.5)){
                 System.out.println("\nExiste correlación lineal poco aceptable, es decir, \nlos valores proporcionados son poco similares a un comportamiento lineal");
                 //System.out.println("\n\n"); 
                 System.out.println("\nLa funcion lineal mas posible que se puede generar en base a los datos que me proporciono\ntiene la forma de \t Y=("+this.A+")+("+this.B+")x");
                 System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
             }
             System.out.println("");
        }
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