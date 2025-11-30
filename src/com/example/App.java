package com.example;

import com.example.dao.UserDAO;
import com.example.model.User;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        UserDAO dao = new UserDAO();
        Scanner sc = new Scanner(System.in);
        System.out.println("Simple JDBC App - users table");

        while (true) {
            System.out.println("\nOptions: 1=create  2=list  3=update  4=delete  5=exit");
            System.out.print("Choose: ");
            String opt = sc.nextLine().trim();
            try {
                switch (opt) {
                    case "1":
                        System.out.print("Name: ");
                        String name = sc.nextLine();
                        System.out.print("Email: ");
                        String email = sc.nextLine();
                        User u = new User(name, email);
                        dao.createUser(u);
                        System.out.println("Created: " + u);
                        break;
                    case "2":
                        List<User> all = dao.getAllUsers();
                        if (all.isEmpty()) System.out.println("No users.");
                        else all.forEach(System.out::println);
                        break;
                    case "3":
                        System.out.print("Id to update: ");
                        int uid = Integer.parseInt(sc.nextLine());
                        System.out.print("New name: ");
                        String nn = sc.nextLine();
                        System.out.print("New email: ");
                        String ne = sc.nextLine();
                        boolean ok = dao.updateUser(uid, nn, ne);
                        System.out.println(ok ? "Updated." : "No user with that id.");
                        break;
                    case "4":
                        System.out.print("Id to delete: ");
                        int did = Integer.parseInt(sc.nextLine());
                        boolean del = dao.deleteUser(did);
                        System.out.println(del ? "Deleted." : "No user with that id.");
                        break;
                    case "5":
                        System.out.println("Bye.");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (SQLException sqe) {
                System.err.println("SQL error: " + sqe.getMessage());
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }
}
