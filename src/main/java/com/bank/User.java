package com.bank;

import java.sql.*;
import java.util.Scanner;

public class User {

    private Connection connection;
    private Scanner scanner;

    public User(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }
    public void register(){
        scanner.nextLine();
        System.out.println("Full Name: ");
        String full_name = scanner.nextLine();
        System.out.println("Email: ");
        String email = scanner.nextLine();
        System.out.println("Password: ");
        String password = scanner.nextLine();
        if (user_exists(email)){
            System.out.println("User Already Exists for this Email Address!");
            return;
        }
        String register_query = "INSERT INTO user(full_name, email, password) VALUES (?, ?, ?)";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(register_query);
            preparedStatement.setString(1,full_name);
            preparedStatement.setString(2,email);
            preparedStatement.setString(3,password);
            int AffectedRows = preparedStatement.executeUpdate();

            if (AffectedRows > 0){
                System.out.println("Registration successfull!");
            }else {
                System.out.println("Registration Failed!");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    private boolean user_exists(String email) {
            String sql = "Select * from user where email = ?";

            try{
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setString(1,email);
                ResultSet rs = preparedStatement.executeQuery();
                if (rs.next()){
                    return true;
                }else {
                    return false;
                }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
            return false;
    }

    public String login(){
        scanner.nextLine();
        System.out.println("Email: ");
        String email = scanner.nextLine();
        System.out.println("Enter Password: ");
        String password = scanner.nextLine();
        String login_query = "SELECT * FROM user WHERE email = ? AND password = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(login_query);
            preparedStatement.setString(1,email);
            preparedStatement.setString(2,password);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()){
                return email;
            }else {
                return null;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}
