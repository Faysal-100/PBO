/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exceptiontest;
import java.io.*;
import java.net.*;
/**
 *
 * @author LENOVO
 */
public class FileUploaderException {
     public static void main(String[] args) {
        String filePath = "data.txt";               
        String serverAddress = "localhost";         
        int serverPort = 12345;                     

        try (
            FileInputStream fis = new FileInputStream(filePath);
            Socket socket = new Socket(serverAddress, serverPort);
            OutputStream out = socket.getOutputStream()
        ) {
            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }

            System.out.println("File uploaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found → " + e.getMessage());
        } catch (UnknownHostException e) {
            System.out.println("Error: Unknown host → " + e.getMessage());
        } catch (SocketException e) {
            System.out.println("Error: Socket issue → " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error: I/O failure → " + e.getMessage());
        }
    }
}
    

