package org.cursova;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.cursova.Database.DBHandler;
import org.cursova.Database.Flower;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

@WebServlet(name = "Flower shop", value = "/index.html")
public class Main extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) {

        ArrayList<Flower> flowers = new ArrayList<>();

        DBHandler db = new DBHandler();
        ResultSet rs = db.getFullCatalog();

        try {
            while (rs.next()){

                flowers.add(new Flower(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("price"),
                        rs.getString("category"),
                        db.getFlowerImgPaths(rs.getString("id"))));

            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/index.jsp");

        try {
            request.setAttribute("flowers", flowers);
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