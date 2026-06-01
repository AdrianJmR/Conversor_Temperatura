/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package myapp.temperatura.com;

/**
 *
 * @author Adrian
 */
public class ConversorTemperatura {

    public double convertir(double temp, String conversion) {

        double resultado = 0;

        switch (conversion) {
            case "CF":
                resultado = (temp * 9 / 5) + 32;
                break;

            case "FC":
                resultado = (temp - 32) * 5 / 9;
                break;

            case "CK":
                resultado = (temp + 273.15);
                break;

            case "KV":
                resultado = (temp - 273.15);
                break;
        }
        
        return resultado;
    }
}
