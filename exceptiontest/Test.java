/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package exceptiontest;
import java.io.*;
/**
 *
 * @author LENOVO
 */
public class Test {

    public static void main(String[] args) {
        try (
            FileReader fr = new FileReader("data.txt");
            BufferedReader br = new BufferedReader(fr)
        ) {
            String line = br.readLine();
            int number = Integer.parseInt(line);
            System.out.println("Result: " + (10 / number));
        } catch (FileNotFoundException e) {
            System.out.println("The file was not found: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("The input is not a valid number: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Math error (possible division by zero): " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O error while reading the file: " + e.getMessage());
        }
    }
}
   

