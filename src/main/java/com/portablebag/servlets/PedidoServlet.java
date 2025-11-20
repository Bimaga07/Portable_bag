package com.portablebag.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet; // <--- ESTA IMPORTACIÓN ES VITAL
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

// ESTA ETIQUETA (@WebServlet) ES LA QUE ARREGLA EL ERROR 404
@WebServlet(name = "PedidoServlet", urlPatterns = {"/procesarPedido"})
public class PedidoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Si entran directo, los mandamos al formulario
        response.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        
        String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");
        String tipoMaleta = request.getParameter("tipoMaleta");
        String personalizacion = request.getParameter("personalizacion");
        
        String idSolicitud = "PB-" + (int)(Math.random() * 10000);

        request.setAttribute("req_nombre", nombre);
        request.setAttribute("req_email", email);
        request.setAttribute("req_tipoMaleta", tipoMaleta);
        request.setAttribute("req_personalizacion", personalizacion);
        request.setAttribute("req_idSolicitud", idSolicitud);

        RequestDispatcher dispatcher = request.getRequestDispatcher("confirmacion.jsp");
        dispatcher.forward(request, response);
    }
}