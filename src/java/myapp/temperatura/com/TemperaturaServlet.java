/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package myapp.temperatura.com;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "TemperaturaServlet", urlPatterns = {"/TemperaturaServlet"})
public class TemperaturaServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String temperatura = request.getParameter("temperatura");
        String conversion = request.getParameter("conversion");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        //Validacion por dejar espacio vacio en el campo de texto.
        if (temperatura.isEmpty()) {
            out.println("<h1>Error: Por favor ingrese un número. </h1>");
            return;
        }

        //Validacion por poner texto en vez de números
        try {
            double temp = Double.parseDouble(temperatura);
            ConversorTemperatura conversor = new ConversorTemperatura();
            double resultado = conversor.convertir(temp, conversion);

            //Si no hay error por texto mostramos resultado
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet TemperaturaServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1> Resultado de la conversion: " + resultado + "</h1>");
            out.println("<h2>Gracias por usar nuestro servicio.</h2>");
            out.println("</body>");
            out.println("</html>");

            //Si ponemos texto en vez de números, usamos el catch para poder mostrar error.
        } catch (NumberFormatException e) {
            out.println("<h1>Error: Solo se permiten números. </h1>");
        }
    }

    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
