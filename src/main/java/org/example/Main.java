package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

import static java.nio.file.Files.newBufferedReader;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        ArrayList<Objednavky> objednavky = new ArrayList<>();

        // === NAČÍTÁNÍ ===
        Path vstup = Path.of("orders.csv");

        try {
            BufferedReader reader = newBufferedReader(vstup);

            reader.lines();

            while(reader.ready()) {
                try{
                    Objednavky obj = Objednavky.parseString(reader.readLine());
                    objednavky.add(obj);
                }catch (IllegalArgumentException e){
                    log.error("Objednavku nelze validovat", e);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // ===ULOŽENÍ==

        String url = "jdbc:mysql://localhost/objednavky67";
        String username = "root";
        String password = "";

        try(Connection conn = DriverManager.getConnection(url, username, password)) {
            PreparedStatement psCreateTable = conn.prepareStatement(createTableSQL);
            psCreateTable.executeUpdate();

            PreparedStatement psInsert = conn.prepareStatement(insertSQL);
            for (Objednavky obj : objednavky) {
                psInsert.setInt(1, obj.getId());
                psInsert.setString(2, obj.getName());
                psInsert.setString(3, String.valueOf(obj.getDate()));
                psInsert.setString(4, obj.getItem());
                psInsert.setInt(5, obj.getPocet());
                psInsert.setDouble(6, obj.getUnitPrice());
                psInsert.setString(7, obj.getNote());

                try{
                    psInsert.executeUpdate();
                }catch (SQLException e){
                    log.error("opakované údaje", e);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private static String createTableSQL = """
            CREATE TABLE IF NOT EXISTS objednavky (
                 id_orders INT PRIMARY KEY,
                 customer_name VARCHAR(55),
                 date DATE,
                 item VARCHAR(55),
                 quantity INT NOT NULL,
                 price DOUBLE NOT NULL,
                 note VARCHAR(200)
             )
            """;

    private static String insertSQL = "INSERT INTO objednavky (id_orders, customer_name, date, item, quantity, price, note) VALUES (?,?,?,?,?,?,?);";
}