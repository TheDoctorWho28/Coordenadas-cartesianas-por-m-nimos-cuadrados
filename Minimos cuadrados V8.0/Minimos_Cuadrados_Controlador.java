//Programa para cargar un Vector con números aleatorios
import java.io.*;
import java.util.*;
import static java.lang.System.out;
import java.lang.Math;

public class Minimos_Cuadrados_Controlador{
    public static void main(String args[]) throws java.io.IOException{
        //lectura de numeros desde el taclado
        Scanner LeerTeclado = new Scanner(System.in);
        //varible para el calculo del promedio del vector y el promedio
        int n=0, N=0;
        int M=0;
        BORRADO_PANTALLA();
        ESPERA(1200);
        while(true){
                double sx=0, sy=0;
                double sxy=0, sxx=0, syy=0;
                double sx3=0, sx4=0, sx2y=0;
                double slny=0, sxlny=0, slny2=0;
                double slnx=0, slnx2=0, slnxlny=0;
                TITULO();
                //__________________________________________________________________________________________________
                n=Lectura_Entero("\n\n Cuantos datos desea ingresar ");
                double VX[]=new double [n];
                double VY[]=new double [n];
                for(int i=0; i<n; i++){
                   VX[i]=Lectura_Flotante("\n  Coordenada X"+(i+1)+": ");
                   VY[i]=Lectura_Flotante("  Coordenada Y"+(i+1)+": ");
                }
                M=(n*5);
                N=n;
                System.out.print("\n");
                for(int i=(N*5); i>0; i--){
                    //System.out.print("\n");
                    System.out.print("["+(M)+"]");
                    M--;
                    if(i<10){
                      for(int j=((N*5)+1); j>0; j--){
                        ESPERA(40);
                        System.out.print(" | ");
                      }
                    }else{
                      for(int j=((N*5)+1); j>0; j--){
                         ESPERA(10);
                         System.out.print("  | ");
                      }
                    }
                    //M--;
                    System.out.print("\n");
                    //System.out.println("["+(i+1)+"]");
                }
                for(int i=0; i<(n*5); i++){
                    ESPERA(20);
                    System.out.print(" ["+(i)+"]");
                    M++;
                }
                System.out.print("["+(n*5)+"]\n\n\n");
                ESPERA(7890);
                //algoritmo para calcular la sumatoria de X y de Y
                //________________________________________________________________
                for(int i=0; i<n; i++){
                   sx+=VX[i]; 
                   sy+=VY[i];
                   //_____________________________________________________________________________________
                   //algoritmo par la sumatoria de los cuadrados y de los productos de las 2 coordenadas
                   sxy+=(VX[i]*VY[i]);
                   sxx+=(VX[i]*VX[i]);
                   syy+=(VY[i]*VY[i]);
                   //________________________________________________________________________________
                   //algoritmo para calcular la suma de los cubos de las x
                   sx3+=(Math.pow((VX[i]),3));
                   sx4+=(Math.pow((VX[i]),4));
                   sx2y+=(Math.pow((VX[i]),2)*VY[i]);
                   //-------------------------------------------------------
                   //algoritmo para la sumatoria que se usara en la clase exponencial
                   slny+=(Math.log(VY[i]));
                   sxlny+=(VX[i]*Math.log(VY[i]));
                   slny2+=(Math.pow((Math.log(VY[i])),2));
                   //algoritmo para la sumatoria de la clase logaritmica
                   slnx+=(Math.log(VX[i]));
                   slnx2+=(Math.log(VX[i]*VX[i]));
                   slnxlny+=(Math.log(VX[i])+Math.log(VY[i]));
                }
                //System.out.println("\n\nLa funcion que resulta en base a los datos que se me proporciono es \n \n       f(x)=Ax^2+Bx+C");
                /*out.println("\nSumatoria de X= "+sx);
                out.println("\nSumatoria de Y= "+sy);
                out.println("\nSumatoria de Y*X= "+sxy);
                out.println("\nSumaroria de X^2= "+sxx);
                out.println("\nSumaroria de Y^2= "+syy);*/
                FunLineal(n, sxx, sxy, syy, sx, sy);
                ESPERA(90);
                FunCuadratico(n,sx,sxx,sy,sxy,sx3,sx4,sx2y);
                ESPERA(120);
                FunExp(n, sx, sxx, slny, sxlny, slny2);
                ESPERA(150);
                FunLog(n,slny,slnx,slnxlny,slnx2,slny2);
                ESPERA(889);
                out.println("\n\n");//BORRADO_PANTALLA();
                ESPERA(2800);
                
        }
    }
    public static int Lectura_Entero(String TxtMsg) throws java.io.IOException{     
        String dato_Leido;
        int dato_Int;       
        BufferedReader leer_Teclado = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            System.out.print("\n"+TxtMsg);
            dato_Leido = leer_Teclado.readLine();
            if(dato_Leido.equalsIgnoreCase("Exit")) {
                BORRADO_PANTALLA();
                ESPERA(120);
                out.println("\n\n Gracias por participar, que tenga buen dia ");
                ESPERA(90);
                System.exit(0);
            }
            //Integer.parseInt
            try{
                dato_Int=Integer.parseInt(dato_Leido);
                if(dato_Int<=0){
                    System.out.println("------------------------------------------------------------------");
                    System.out.println("        No Pueden Introducirse Números Menores O Iguales A Cero");
                    System.out.println("--------------------------------------------------------------------"); 
                    continue;
                }
                return dato_Int;
            }
            catch(NumberFormatException e){
                System.out.println("-----------------------------------------------------------");
                System.out.println("        Ingrese solo numeros reales y enteros");
                System.out.println("-----------------------------------------------------------");
            }
        }
    }
    public static double Lectura_Flotante(String TxtMsg) throws java.io.IOException{     
        String dato_Leido;
        double dato_double;       
        BufferedReader leer_Teclado = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            System.out.print(TxtMsg);
            dato_Leido = leer_Teclado.readLine();
            if(dato_Leido.equalsIgnoreCase("Exit")) {
                ESPERA(530);
                BORRADO_PANTALLA();
                out.println("\n\n Gracias por participar, que tenga buen dia ");
                System.exit(0);
            }
            //Integer.parseInt
            try{
                dato_double=Double.parseDouble(dato_Leido);
                if(dato_double<=0){
                   System.out.println("----------------------------------------------------------------");
                    System.out.println("        No Pueden Introducirse Números Menores O Iguales A Cero");
                    System.out.println("----------------------------------------------------------------"); 
                    continue;
                }else{
                   return dato_double;
                }
            }
            catch(NumberFormatException e){
                System.out.println("-------------------------------------------------------------");
                System.out.println("        Ingrese solo numeros reales");
                System.out.println("-------------------------------------------------------------");
            }
        }
    }
    public static void TITULO(){
        out.println("");      
        out.println("************************************************************************************************************************************************************************************************************************************************************************************");     
        out.println("                                                                                                      Bienvenido                 ");
        out.println("                                                                                                 Minimos Cuadrados  ");
        out.println("******************************************************************************************************************************************************************************************************************************************************************************");     
        //_____________________________________________________________________________________________________________
    }
    //---------------------------------------------------------------------------
    //Borrado de pantalla
    //---------------------------------------------------------------------------
    public static void BORRADO_PANTALLA(){
        try{
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        }catch(Exception e){
            out.print("\nError,Fallos del sistema");         
        } 
    }
     public static void ESPERA(int MLS){
        //_____________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________________
        //con esta instruccion el programa pausa toda ejecucion por un intervalo de tiempo especifico(el tiempo se encuentra en milisegundos)
         try {
           //algoritmo para pausar el programa
           Thread.sleep(MLS);
           //el tiempo se mide en milisegundos y esto aclara que tardara 4.5 segundos
        } catch (InterruptedException e) {
           e.printStackTrace();
        }
    }
    public static void RTITULO(String TxtMsg){
        out.println("\n");      
        out.println("************************************************************************************************************************************************************************************************************************************************************************************");     
        out.println("");
        out.println("                           "+TxtMsg);
        out.println("");
        out.println("******************************************************************************************************************************************************************************************************************************************************************************");     
        out.println("\n\n\n\n\n");
    }
    
    public static void FunLineal(int N, double SXX, double SYY, double SXY, double SX, double SY) throws java.io.IOException{
        //Declarando el bojeto
        Clase_lineal FLIN=null;
        int nad=0;
        double A=0, B=0, R=0, Ds=0;
        Ds=N*SXX-(SX*SX);
        A=(SY*(SXX-SX)*SXY)/Ds;
        B=(N*(SXY-SX)*SY)/Ds;
        R=(SXY/(Math.sqrt(SXX*SYY)));
        FLIN = new Clase_lineal(nad,Ds,A,B,R);
        
        if(Double.isNaN(FLIN.getR())||Double.isNaN(FLIN.getA())||Double.isNaN(FLIN.getB())){
            System.out.println("\n********************************************************************************************************************************************************************");
            System.out.print("Despues de realizar varios intentos sin exito \nhe determinado que no existe ninguna funcion de forma lineal \nque pueda dar una prediccion acertada en base a los datos proporcionados");
            System.out.print("**********************************************************************************************************************************************************************");
        }else{
            if(FLIN.getA()==0||FLIN.getB()==0){
              System.out.println("\n********************************************************************************************************************************************************************");
              System.out.print("Despues de realizar varios intentos sin exito \nhe determinado que no existe ninguna funcion de forma lineal \nque pueda dar una prediccion acertada en base a los datos proporcionados");
              System.out.print("***********************************************************************************************************************************************************************");
            }else{
                 System.out.println("************************************************************************************************************************************************************************************************************************************************************************************");
                 System.out.println("El Coeficiente de corelacion que me ayudo a deterinar\nsi la funcion que estos datos seguian era lineal me dio un total de "+FLIN.getR());
                 if(FLIN.getR()==0){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nMediante diversos calculos en base a los datos que me porporcionaron he determinado que\nno existe corelacion lineal, es decir, \nlos valores que me proporciono no se asemejan o no tienen un comportamiento lineal.");
                    System.out.print("************************************************************************************************************************************************************************************************************************************************************************************");
                 }
                 if(Math.abs(FLIN.getR())==1){
                     //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                     System.out.println("\n\tEXCELENTE\n\tExiste correlación lineal perfecta, es decir, \nlos valores proporcionados\n\tson exactamente un comportamiento lineal");
                     //System.out.println("\n\n");    
                     System.out.println("\t\t La funcion lineal exacta que se da en base a los datos que me proporciono tiene la forma de \t Y=("+FLIN.getA()+")+("+FLIN.getB()+")x");
                     System.out.print("************************************************************************************************************************************************************************************************************************************************************************************");
                 }
                 if((Math.abs(FLIN.getR())>=0.5)&&(Math.abs(FLIN.getR())<1)){
                     //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                     System.out.println("\nExiste correlación lineal aceptable, es decir, \nlos valores proporcionados son muy similares a un comportamiento lineal");
                     System.out.println("\nLa funcion lineal mas aproximada que se da en base a los datos que me proporciono\ntiene la forma de \n\t Y=("+FLIN.getA()+")+("+FLIN.getB()+")x");
                     System.out.print("************************************************************************************************************************************************************************************************************************************************************************************");
                 }
                 if((0<(Math.abs(FLIN.getR())))&&((Math.abs(FLIN.getR()))<0.5)){
                     System.out.println("\nExiste correlación lineal poco aceptable, es decir, \nlos valores proporcionados son poco similares a un comportamiento lineal");
                     //System.out.println("\n\n"); 
                     System.out.println("\nLa funcion lineal mas posible que se puede generar en base a los datos que me proporciono\ntiene la forma de \t Y=("+FLIN.getA()+")+("+FLIN.getB()+")x");
                     System.out.print("************************************************************************************************************************************************************************************************************************************************************************************");
                 }
                 
            }
            
        }
    }
    public static void FunCuadratico(int N, double SX, double SXX, double SY, double SXY,double SX3, double SX4, double SX2Y){
        Clase_Cuadratica FCUA=null;
        double s1=0,s2=0,s3=0,s4=0,s5=0;
        int nad=0;
        //Declarando el objeto
        s1=SXY-SX*(SX/N);
        s2=SX4-(SXX*SXX)/N;
        s3=SX2Y-(SXX)*(SY)/N;
        s4=SX3-(SXX)*(SX)/N;
        s5=SXX-(SX*SX)/N;
        //--------------------------------------
        FCUA = new Clase_Cuadratica(N,s1,s2,s3,s4,s5,SX,SY,SXX);
        FCUA.setN(N);
        if(Double.isNaN(FCUA.getB())||Double.isNaN(FCUA.getA())||Double.isNaN(FCUA.getC())||FCUA.getA()==0||FCUA.getB()==0||FCUA.getC()==0){
           System.out.println("*************************************************************************************************************************************************************************************************************************************************************");
           System.out.println("Despues de realizar varios intentos\tsin exito\nhe determinado que no existe ninguna funcion de forma cuadratica que pueda dar una prediccion acertada en base a los datos proporcionados\n");
           System.out.print("*************************************************************************************************************************************************************************************************************************************************************");
        }else{
          System.out.println("*******************************************************************************************************************************************************************************************************************************************************");
          System.out.println(" La funcion que se encontro \n  en forma cuadratica tiene la forma de\n   Y=("+FCUA.getA()+")+("+FCUA.getB()+")X+("+FCUA.getC()+")X^2");
          System.out.println("**********************************************************************************************************************************************************************************************************************************************");
        }
    }
    public static void FunExp(int n,double sx,double sxx, double slny, double sxlny, double slny2){
       //------------------------------------------------------------------------------------------------
       double Ds=0;
       Clase_Exponencial FEXP=null;
       Ds=n*sxx-Math.pow(sx,2);
       
       FEXP = new Clase_Exponencial(n,Ds,sx,sxx,slny,sxlny,slny2);
       FEXP.setN(n);
       FEXP.setA();
       FEXP.seta();
       FEXP.setB();
       FEXP.setR();
       /*System.out.println("Ds = "+this.Ds);
         System.out.println("\nA = "+this.A);
           System.out.println("\nB = "+this.B);
           System.out.println("\nR = "+this.R);*/
         //System.out.println("\n El coeficiente de corelacion resultante de la evaluación exponencial es "+this.R);
       if(Double.isNaN(FEXP.getR())||(Double.isNaN(FEXP.getA()))||(Double.isNaN(FEXP.getB()))){
          //(this.a==Double.NaN)||(this.B==Double.NaN)||  
          System.out.println("\n************************************************************************************************************************************************************************");
          System.out.println("Despues de realizar varios intentos sin exito \nhe determinado que no existe ninguna funcion de forma Exponencial \nque pueda dar una prediccion acertada en base a los datos proporcionados");
          System.out.println("**************************************************************************************************************************************************************************");
         }else{
            System.out.println("************************************************************************************************************************************************************************************************************************************************************************************");
            System.out.println("El coeficiente de corelacion resultante de la evaluación exponencial es "+FEXP.getR());
            //System.out.println("************************************************************************************************************************************************************************************************************************************************************************************");
            if(FEXP.getR()==0){
              // System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
              System.out.println("\nNo existe correlación exponencial, es decir, \nlos valores proporcionados no se semejan o tienen un comportamiento exponencial");
              System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n\n");
            }
            if(Math.abs(FEXP.getR())==1){
                   // System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                   System.out.println("\nExiste correlación exponencial perfecta, es decir, \nlos valores proporcionados son exactamente un comportamiento exponencial\n");
                   System.out.println("Con base en los datos que me ha proporcionado y\nllevando a cabo una serie de pruebas matematicas\nse ha generado la funcion exponencial\nque tiene la forma de Y="+FEXP.geta()+"*e^("+FEXP.getB()+"x)");
                   System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n\n");
            }
            if((0.5<Math.abs(FEXP.getR()))&&(Math.abs(FEXP.getR())<1)){
                //  System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                System.out.println("\nExiste correlación exponencial aceptable, es decir, \nlos valores proporcionados son muy similares a un comportamiento exponencial\n");
                System.out.println("Con base en los datos que me ha proporcionado y\nllevando a cabo una serie de pruebas matematicas\nse ha generado la funcion exponencial\nque tiene la forma de Y="+FEXP.geta()+"*e^("+FEXP.getB()+"x)");
                System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n\n");
            }
            if((0<Math.abs(FEXP.getR()))&&(Math.abs(FEXP.getR())<0.5)){
              //   System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
              System.out.println("\nExiste correlación exponencial poco aceptable, es decir, \nlos valores proporcionados son poco similares a un comportamiento exponencial\n");
              System.out.println("Con base en los datos que me ha proporcionado y\nllevando a cabo una serie de pruebas matematicas\nse ha generado la funcion exponencial\nque tiene la forma de Y="+FEXP.geta()+"*e^("+FEXP.getB()+"x)");
              System.out.println("************************************************************************************************************************************************************************************************************************************************************************************");
            }
          }
    }
    public static void FunLog(int n,double slny, double slnx, double slnxlny, double slnx2, double slny2){
       Clase_Potencial FLOG=null;
       double Ds=0;
       
       Ds=n*slnx2-(Math.pow(slnx,2));
       /*this.A=(_slny*_slnx2-_slnx*_slnxlny)/this.Ds;
       this.a=Math.exp(this.A);
       this.B=(_n*_slnxlny-_slnx*_slny)/this.Ds;
       this.R=_slnxlny/(Math.sqrt(_slnx2*_slny2));*/
       
       //int _n, double _slny, double _slnx, double _slnxlny, double _slnx2, double _slny2, double _ds
       
       FLOG = new Clase_Potencial(n,slny,slnx,slnxlny,slnx2,slny2,Ds);
       //(n,slny,slnx,slnxlny,slnx2,slny2)
       FLOG.setN(n);
       FLOG.setA();
       FLOG.seta();
       FLOG.setB();
       FLOG.setR();

         if(Double.isNaN(FLOG.getR())){
                //(this.a==Double.NaN)||(this.B==Double.NaN)||(
                System.out.println("\n***************************************************************************************************************************************************************************");
                System.out.println("Despues de realizar varios intentos sin exito \nhe determinado que no existe ninguna funcion de forma Potencial \nque pueda dar una prediccion acertada en base a los datos proporcionados");
                System.out.println("*****************************************************************************************************************************************************************************");
             }else{
                System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                System.out.println("El coeficiente de corelacion de la evaluacion potencial da un total de CO="+FLOG.getR());
                if(FLOG.getR()==0){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nNo existe correlación exponencial, es decir, los valores proporcionados no se semejan o tienen un comportamiento potencial");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
                if(Math.abs(FLOG.getR())==1){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nExiste correlación exponencial perfecta, es decir, los valores proporcionados son exactamente un comportamiento potencial\n");
                    System.out.println("La funcion construida con la forma logaritmica\nusando los datos que me proporciono\n se obtiene la forma de Y="+FLOG.geta()+"X^("+FLOG.getB()+")");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
                if((0.5<=Math.abs(FLOG.getR()))&&(Math.abs(FLOG.getR())<1)){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nExiste correlación exponencial aceptable, es decir, los valores proporcionados son muy similares a un comportamiento potencial\n");
                    System.out.println("La funcion construida con la forma logaritmica\nusando los datos que me proporciono\n se obtiene la forma de Y="+FLOG.geta()+"X^("+FLOG.getB()+")");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
                if((0<Math.abs(FLOG.getR()))&&(Math.abs(FLOG.getR())<0.5)){
                    //System.out.println("\n************************************************************************************************************************************************************************************************************************************************************************************");
                    System.out.println("\nExiste correlación potencial poco aceptable, es decir, los valores proporcionados son poco similares a un comportamiento potencial\n");
                    System.out.println("La funcion construida con la forma potencial\nusando los datos que me proporciono\n se obtiene la forma de Y="+FLOG.geta()+"X^("+FLOG.getB()+")");
                    System.out.println("************************************************************************************************************************************************************************************************************************************************************************************\n");
               }
         }
       
       
    }
}