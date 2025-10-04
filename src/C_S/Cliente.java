package C_S;

import java.io.*;
import java.net.*;

public class Cliente {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000); 
            System.out.println("Conectado al servidor");

            PrintWriter salida = new PrintWriter(socket.getOutputStream(), true);
            salida.println("Hola servidor");

            BufferedReader entrada = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );
            String respuesta = entrada.readLine();
            System.out.println("El servidor respondió: " + respuesta);

            salida.close();
            entrada.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
