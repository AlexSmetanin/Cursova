package org.cursova;

import java.io.*;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.cursova.Database.DBHandler;
import org.cursova.Database.Flower;

@WebServlet(name = "Items", value = "/item/*")
public class Items extends HttpServlet {
    private String message;

    public void init() {
        message = "Hello World!";
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String path = request.getPathInfo();

        if (path == null || path.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, message);
            System.out.println("No page found");
            return;
        }

        System.out.println("path: " + path);

        String id = path.substring(1);

        System.out.println("id: " + id);

        Flower flowers = null;

        DBHandler db = new DBHandler();
        ResultSet rs = db.getFlower(id);

        try {

            while (rs.next()){
                flowers = new Flower(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("price"),
                        rs.getString("category"),
                        db.getFlowerImgPaths(rs.getString("id")));
            }

            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(flowers == null){
            response.sendError(HttpServletResponse.SC_NOT_FOUND, message);
        }

        //System.out.println("category: " + flowers.getCategory().toUpperCase().charAt(0) + flowers.getCategory().substring(1));

        RequestDispatcher dispatcher = request.getRequestDispatcher("/items.jsp");
        try {
            request.setAttribute("flowers", flowers);
            request.setAttribute("images", flowers.getImageSize());
            dispatcher.forward(request, response);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        response.setContentType("text/html");



    }

    public void destroy() {
    }
}