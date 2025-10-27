/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eva2_do_white_21;

import java.util.Scanner;

/**
 *
 * @author osman
 */
public class EVA2_DO_WHITE_21 {

    public static void main(String[] args) {
    
        Scanner entrada = new Scanner(System.in);

        // Usuario y contraseña correctos
        String usuarioCorrecto = "admin";
        String contrasenaCorrecta = "1234";

        String usuario;
        String contrasena;

        // Bucle que se repite hasta que el usuario y contraseña sean correctos
        do {
            System.out.print("Ingresa tu usuario: ");
            usuario = entrada.nextLine();

            System.out.print("Ingresa tu contraseña: ");
            contrasena = entrada.nextLine();

            if (usuario.equals(usuarioCorrecto) && contrasena.equals(contrasenaCorrecta)) {
                System.out.println("✅ Inicio de sesión exitoso. ¡Bienvenido " + usuario + "!");
            } else {
                System.out.println("❌ Usuario o contraseña incorrectos. Intenta de nuevo.\n");
            }

        } while (!usuario.equals(usuarioCorrecto) || !contrasena.equals(contrasenaCorrecta));

        entrada.close();
    }
}
