package com.codegnan.dao;

import java.sql.*;

import java.util.*;

import com.codegnan.dto.Car;
import com.codegnan.factories.ConnectionFactory;

public class CarDaoImpl implements CarDao {

    @Override
    public String save(Car car) {

        String sql = "INSERT INTO carsmanagement (brand, model, price) VALUES (?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setDouble(3, car.getPrice());

            int count = ps.executeUpdate();
            return count > 0 ? "success" : "failure";

        } catch (Exception e) {
            e.printStackTrace();
            return "failure";
        }
    }


    @Override
    public Car findById(int id) {
        Car c = null;

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("select * from carsmanagement where id=?")) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                c = new Car();
                c.setId(rs.getInt("id"));
                c.setBrand(rs.getString("brand"));
                c.setModel(rs.getString("model"));
                c.setPrice(rs.getDouble("price"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }

    @Override
    public List<Car> findAll() {
        List<Car> list = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("select * from carsmanagement");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Car c = new Car();
                c.setId(rs.getInt("id"));
                c.setBrand(rs.getString("brand"));
                c.setModel(rs.getString("model"));
                c.setPrice(rs.getDouble("price"));
                list.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public String update(Car c) {
        String status = "failure";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(
                             "update carsmanagement set brand=?, model=?, price=? where id=?")) {

            ps.setString(1, c.getBrand());
            ps.setString(2, c.getModel());
            ps.setDouble(3, c.getPrice());
            ps.setInt(4, c.getId());

            if (ps.executeUpdate() == 1)
                status = "success";

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }

    @Override
    public String deleteById(int id) {
        String status = "failure";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps =
                     con.prepareStatement("delete from carsmanagement where id=?")) {

            ps.setInt(1, id);

            if (ps.executeUpdate() == 1)
                status = "success";

        } catch (Exception e) {
            e.printStackTrace();
        }
        return status;
    }
}