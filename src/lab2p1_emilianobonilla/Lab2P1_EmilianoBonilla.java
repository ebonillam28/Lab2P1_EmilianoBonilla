/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab2p1_emilianobonilla;

import java.util.Scanner;

/**
 *
 * @author eboni
 */
public class Lab2P1_EmilianoBonilla {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Bienvenido, ingrese un numero:");
        System.out.println("1)Triangulo");
        System.out.println("2)Sumatoria");
        System.out.println("3)Cine");
        System.out.println("4)Salir");

        System.out.println("");
        System.out.println("");

        int respuesta = entrada.nextInt();

        if (respuesta == 1) {
            int lad1 = 0;
            int lad2 = 0;
            int lad3 = 0;
            int suma = 0;
            int contador = 1;
            int medida = 0;
            int ang1 = 0;
            int ang2 = 0;
            int ang3 = 0;

            System.out.println("");
            System.out.println("Ingrese su primer lado: ");
            lad1 = entrada.nextInt();

            System.out.println("");
            System.out.println("Ingrese su segundo lado: ");
            lad2 = entrada.nextInt();

            System.out.println("");
            System.out.println("Ingrese su tercer lado:");
            lad3 = entrada.nextInt();

            suma = lad1 + lad2;

            if (suma > lad3) {
                System.out.println("");
                System.out.println("Triangulo Valido.");
                System.out.println("");
                System.out.println("Ingrese su primer angulo: ");
                ang1 = entrada.nextInt();

                System.out.println("Ingrese su segundo angulo:");
                ang2 = entrada.nextInt();

                System.out.println("Ingrese su tercer angulo: ");
                ang3 = entrada.nextInt();

                medida = ang1 + ang2 + ang3;

                if (ang1 == 90 || ang2 == 90 || ang3 == 90 && medida == 180) {
                    System.out.println("Triangulo recto");

                } else if (ang1 > 90 || ang2 > 90 || ang3 > 90 && medida == 180) {
                    System.out.println("Triangulo Obtusangulo");

                } else if (ang1 < 90 || ang2 < 90 || ang3 < 90 && medida == 180) {
                    System.out.println("Triangulo Acutangulo");

                } else if (medida != 180) {
                    System.out.println("Los angulos no suman a 180");
                }

            } else if (suma < lad3) {
                System.out.println("Triangulo Invalido");

            }

        } else if (respuesta == 2) {
            System.out.println("Realizaremos la sumatoria");
            int base = 0;
            int exp = 0;
            double total = 0;

            do {
                System.out.println("");
                System.out.println("Ingrese una base:");
                base = entrada.nextInt();

                if (base < 0) {
                    System.out.println("Valor invalido");
                }

            } while (base <= 0);

            do {
                System.out.println("Ingrese el exponente: ");
                exp = entrada.nextInt();
                if (exp < 0) {
                    System.out.println("Valor invalido");

                }
                

            } while (exp <= 0);

            int contador = 0;
            int res = 0;

            while (contador <= exp) {
                res += base;
                contador++;

            }
            System.out.println("El resultado es: " + res);

        }else if (respuesta == 3) {
            System.out.println("");
            System.out.println("Bienvenido. Estas son las reglas: CODIGO / CATEGORIA / PELICULAS INCLUIDAS / PRECIO X PERSONA\n" +
"1 Infantil / Cenicienta, Enredados, Bella y la Bestia / L. 500.00\n" +
"2 Comedia / Son como ninos 1 y 2 / L. 360.00\n" +
"3 Terror / El Conjuro, La Monja, Guerra Z / L. 600.00\n" +
"4 Anime / AOT, KNY / L. 560.00");
          
            int personas = 0;
            int codigo = 0;
            int recaPal = 0;
            int numP = 0;
            int reca3D = 0;
            double descuento = 0;
            double subtotal = 0;
            double total = 0;
            
            
            
              
            System.out.println("");
            System.out.println("Porfavor ingrese el numero de personas: ");
            personas = entrada.nextInt();
            
            System.out.println("");
            System.out.println("Ingrese codigo: ");
            codigo = entrada.nextInt();
            
            System.out.println("");
            System.out.println("Cantidad de personas agrandado palomitas: ");
            numP = entrada.nextInt();
            
            System.out.println("");
            System.out.println("Desea ver la funcion en 3D? [1/0]");
            int funcion = entrada.nextInt();
            
            if (funcion ==1) {
                reca3D = 120;
                
            }else if (funcion ==2) {
                reca3D = 0;
                
            }
            
            
            
            if (codigo ==1) {
                subtotal = personas * 500;
                recaPal = numP * 100;
                total = subtotal + recaPal + reca3D;
                descuento= total * 0.25;
                    System.out.println(" El subtotal es: "+subtotal);
                    System.out.println("Recargo por palomitas: "+recaPal);
                    System.out.println("Recargo por sala 3D: "+reca3D);
                    System.out.println("Descuento aplicado: 0");
                    System.out.println("Total final a pagar: "+descuento);
                    
                    
                
                
            }else if (codigo ==2) {
                subtotal = personas * 360;
                recaPal = numP * 100;
                total = subtotal + recaPal + reca3D;
                descuento= total * 0.15;
                    System.out.println(" El subtotal es: "+subtotal);
                    System.out.println("Recargo por palomitas: "+recaPal);
                    System.out.println("Recargo por sala 3D: "+reca3D);
                    System.out.println("Descuento aplicado: 0");
                    System.out.println("Total final a pagar: "+descuento);
                
            }else if (codigo ==3) {
                subtotal = personas * 600;
                recaPal = numP * 100;
                total = subtotal + recaPal + reca3D;
                descuento= total * 0.25;
                    System.out.println(" El subtotal es: "+subtotal);
                    System.out.println("Recargo por palomitas: "+recaPal);
                    System.out.println("Recargo por sala 3D: "+reca3D);
                    System.out.println("Descuento aplicado: 0");
                    System.out.println("Total final a pagar: "+descuento);
                
            }else if (codigo ==4) {
                subtotal = personas * 560;
                recaPal = numP * 100;
                total = subtotal + recaPal + reca3D;
                descuento= total * 0.15;
                    System.out.println(" El subtotal es: "+subtotal);
                    System.out.println("Recargo por palomitas: "+recaPal);
                    System.out.println("Recargo por sala 3D: "+reca3D);
                    System.out.println("Descuento aplicado: 0");
                    System.out.println("Total final a pagar: "+descuento);
                
                
                
            }
            
            
            
            
            
            
            
            
            
            
            
        }else if (respuesta ==4) {
            System.out.println("Gracias por participar.");
            
        }

    }

}
