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
        int n=0;
        int M=0;
        while(true){
                double sx=0, sy=0;
                double sxy=0, sxx=0, syy=0;
                double sx3=0, sx4=0, sx2y=0;
                double slny=0, sxlny=0, slny2=0;
                double slnx=0, slnx2=0, slnxlny=0;
                
                //BORRADO_PANTALLA();
                TITULO();
                //__________________________________________________________________________________________________
                n=Lectura_Entero("\n\n Cuantos datos desea ingresar ");
                double VX[]=new double [n];
                double VY[]=new double [n];
                for(int i=0; i<n; i++){
                   VX[i]=Lectura_Flotante("\n  Coordenada X"+(i+1)+": ");
                   VY[i]=Lectura_Flotante("  Coordenada Y"+(i+1)+": ");
                }
                //M=n;
                /*
                System.out.println("\n\tCoordenadas");
                for(int i=0; i<n; i++){
                  System.out.print("\n\t["+VX[i]+"] ");
                  System.out.print(" ["+VY[i]+"]\n");
                  ESPERA(20);
                }*/
                /*System.out.print("\n");
                float Grafica[][] = new float [n][n];
                for(int i=0; i<n; i++){
                    //System.out.print("\n");
                    System.out.print("["+(M)+"]");
                    M--;
                    for(int j=0; j<n; j++){
                       System.out.print(" | ");
                    }
                    System.out.print("\n");
                    //System.out.println("["+(i+1)+"]");
                }
                for(int i=0; i<n; i++){
                    System.out.print("["+(i)+"]");
                    M++;
                }
                System.out.print("["+(M)+"]");*/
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
                   //______________________________________________________________sx3+=(Math.pow((VX[i]),3));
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
                ESPERA(180);
                
                //BORRADO_PANTALLA();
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
                out.println("\n\n Gracias por participar, que tenga buen dia ");
                ESPERA(200);
                BORRADO_PANTALLA();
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
        double nad=0;
        //Declarando el bojeto
        Clase_lineal FLIN=null;
        FLIN = new Clase_lineal(N,SXX,SYY,SXY,SX,SY);
        
    }
    public static void FunCuadratico(int N, double SX, double SXX, double SY, double SXY,double SX3, double SX4, double SX2Y){
        Clase_Cuadratica FCUA=null;
        
        //Declarando el objeto
        FCUA = new Clase_Cuadratica(N,SX,SXX,SY,SXY,SX3,SX4,SX2Y);
       
    }
    public static void FunExp(int n,double sx,double sxx, double slny, double sxlny, double slny2){
       //------------------------------------------------------------------------------------------------
       Clase_Exponencial FEXP=null;
    
       FEXP = new Clase_Exponencial(n,sx,sxx,slny,sxlny,slny2);
    }
    public static void FunLog(int n,double slny, double slnx, double slnxlny, double slnx2, double slny2){
       Clase_Potencial FLOG=null;

       FLOG = new Clase_Potencial(n,slny,slnx,slnxlny,slnx2,slny2);
    }
}