/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica.pkg2;

import javax.swing.JOptionPane;

/**
 *
 * @author Wilman
 */
public class Practica2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        crearMatriz();
      
    }
    public static void crearMatriz(){
        int fila=7;
        int columna = Integer.parseInt(JOptionPane.showInputDialog("Digite la cantidad de columnas"));
        columna = columna + 1;
        fila = fila ;
        String matriz [][] = new String [fila][columna];
        
        matriz[0][0]="Lunes  ";
        matriz[1][0]="Martes  ";
        matriz[2][0]="Miercoles  ";
        matriz[3][0]="Jueves  ";
        matriz[4][0]="Viernes  ";
        matriz[5][0]="Sabado  ";
        matriz[6][0]="Domingo  ";
        llenarMatrizConProductos(matriz, fila, columna);
        llenarMatrizVentas(matriz, fila, columna);
        sumaMatriz(matriz, fila, columna);
        mostrarMatriz(matriz, fila, columna);
        
        
    }
    public static void llenarMatrizConProductos (String [][] matriz, int fila, int colum){
        for (int i = 0; i < 1; i++) {
            for (int j = 1; j < colum; j++) {
                matriz[i][j]=JOptionPane.showInputDialog("Digite el nombre del producto"+ j);
                matriz [i][j]+="  ";
            }
        }
    }
    public static void llenarMatrizVentas(String [][] matriz,int fila,int colum){
        int dia = 0;
        for (int i = 1; i < fila; i++) {
            
            for (int j = 1; j < colum; j++) {
                matriz[i][j] = JOptionPane.showInputDialog("Cuantos objetos de" + matriz[0][j] + " se vendio el dia  " + matriz[dia][0]);

            }
            dia=dia+1;
        }

    }
    public static void mostrarMatriz(String [][] matriz, int fila, int colum ){
        String resultado ="";
        for (int i = 0; i < fila; i++) {
            for (int j = 0; j < colum; j++) {
                resultado+=matriz [i][j];
                
            }
            resultado+="\n";
        }
        JOptionPane.showMessageDialog(null, resultado);
    }
    public static void sumaMatriz(String[][] matriz, int fila, int colum) {
        int numero=0;
        int suma=0;
        for (int i = 1; i < fila; i++) {
            for (int j = 1; j < colum; j++) {
                
                
            }
            numero =Integer.parseInt(matriz[i][1]);
            suma= suma+numero;

        }
        JOptionPane.showMessageDialog(null, suma);
    }
    public static void mostrarInfo(){
        
    }
    
}
