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

@WebServlet(name = "Flower shop - search", value = "/search")
public class Search extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) {

        String q = request.getParameter("q");
        String page = request.getParameter("page");

        if (page == null) {
            page = "1";
        }

        ArrayList<Flower> flowers = new ArrayList<>();

        DBHandler db = new DBHandler();
        ResultSet rs = db.getSearch(q);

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
            rs.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        int pages = (int) Math.ceil( (double) flowers.size() / 8);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/search.jsp");

        try {
            request.setAttribute("flowers", flowers);
            request.setAttribute("pages", pages);
            request.setAttribute("page", page);
            request.setAttribute("q", q);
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