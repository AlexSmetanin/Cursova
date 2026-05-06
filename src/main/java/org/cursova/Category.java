package org.cursova;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.cursova.Database.DBHandler;
import org.cursova.Database.Flower;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;

@WebServlet(name = "Category", value = "/category/*")
public class Category extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String path = request.getPathInfo();

        if (path == null || path.equals("/")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "page not found");
            System.out.println("No page found");
            return;
        }

        ArrayList<String> page = new ArrayList<>(Arrays.asList(path.substring(1).split("/")));

        if (page.size() < 2 || !page.get(1).matches("[0-9]+")) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "page not found");
            System.out.println("No page found");
            return;
        }

        ArrayList<Flower> flowers = new ArrayList<>();

        DBHandler db = new DBHandler();
        ResultSet rs = db.getCategoryCatalog(page.getFirst());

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

        RequestDispatcher dispatcher = request.getRequestDispatcher("/full.jsp");

        if (pages < 0 || flowers.isEmpty()) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "page not found");
            System.out.println("No page found");
            return;
        }

        try {
            request.setAttribute("flowers", flowers);
            request.setAttribute("page", page.get(1));
            request.setAttribute("pages", pages);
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