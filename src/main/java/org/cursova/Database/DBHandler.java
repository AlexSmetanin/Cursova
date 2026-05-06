package org.cursova.Database;

import java.sql.*;
import java.util.ArrayList;

public class DBHandler extends Config {


    public Connection getConnection() throws ClassNotFoundException, SQLException {
        String connString = "jdbc:mysql://" + dbHost + ":" + dbPort + "/" + dbName;

        Class.forName("com.mysql.cj.jdbc.Driver");

        return DriverManager.getConnection(connString, dbUser, dbPassword);
    }

//    public void registerUser(String firstName, String lastName, String username,
//                             String password, String country, String gender) {
//
//
//        String insert = ("INSERT INTO " + Const.FLOWER_TABLE + "("
//                + Const.FLOWER_FIRSTNAME + "," + Const.FLOWER_LASTNAME + "," + Const.FLOWER_USERNAME + ","
//                + Const.FLOWER_PASSWORD + "," + Const.FLOWER_COUNTRY + "," + Const.FLOWER_GENDER + ")"
//                + "VALUES (?, ?, ?, ?, ?, ?)");
//
//        //PreparedStatement psSt;
//
//        try {
//            PreparedStatement psSt = getConnection().prepareStatement(insert);
//
//            psSt.setString(1, firstName);
//            psSt.setString(2, lastName);
//            psSt.setString(3, username);
//            psSt.setString(4, password);
//            psSt.setString(5, country);
//            psSt.setString(6, gender);
//
//            psSt.executeUpdate();
//
//        } catch (SQLException | ClassNotFoundException e) {
//            System.out.println("Some info is null");
//        }
//    }

    public ResultSet getFlower(String id){
        ResultSet rs = null;

        String select = "SELECT * FROM " + Const.FLOWER_TABLE + " WHERE " + Const.FLOWER_ID + " =?";

        try {
            PreparedStatement ps = getConnection().prepareStatement(select);

            ps.setString(1, id);

            rs = ps.executeQuery();

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return rs;

    }

    public ResultSet getFullCatalog() {

        ResultSet rs = null;

        String getFlowers = "SELECT * FROM " + Const.FLOWER_TABLE;

        try {

            PreparedStatement ps = getConnection().prepareStatement(getFlowers);

            rs = ps.executeQuery();

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return rs;
    }

    public ArrayList<String> getFlowerImgPaths(String id) {

        ArrayList<String> flowers = new ArrayList<>();
        String getFlowers = "SELECT * FROM " + Const.IMGFLOWER_TABLE + " WHERE " + Const.IMGPRODUCTFLOWER_ID + " =?";

        try {
            PreparedStatement ps = getConnection().prepareStatement(getFlowers);

            ps.setString(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                flowers.add(rs.getString(Const.IMGFLOWER_PHOTOPATH));

            }

        } catch (SQLException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return flowers;

    }

    public ResultSet getCategoryCatalog(String category) {

        ResultSet rs = null;

        String getFlowers = "SELECT * FROM " + Const.FLOWER_TABLE + " WHERE " + Const.FLOWER_CATEGORY + " =?";

        try {

            PreparedStatement ps = getConnection().prepareStatement(getFlowers);

            ps.setString(1, category);

            rs = ps.executeQuery();

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return rs;

    }

    public ResultSet getSearch(String q) {

        ResultSet rs = null;

        String getFlowers = "SELECT * FROM " + Const.FLOWER_TABLE + " WHERE " + Const.FLOWER_NAME + " LIKE ?";

        try {

            PreparedStatement ps = getConnection().prepareStatement(getFlowers);

            ps.setString(1, "%"+q+"%");

            rs = ps.executeQuery();

        } catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        return rs;

    }
}
