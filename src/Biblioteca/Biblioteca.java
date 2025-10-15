/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package Biblioteca;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Biblioteca extends JFrame {

    public Biblioteca() {
        setTitle("Biblioteca");
        setSize(516, 276);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(0xf4f46f));
        setLayout(new BorderLayout());

        // Panel superior con título
        JPanel frame_top = new JPanel();
        frame_top.setBackground(new Color(0xf4f46f));
        JLabel titulo = new JLabel("Biblioteca");
        titulo.setFont(new Font("Arial", Font.BOLD, 17));
        frame_top.add(titulo);
        add(frame_top, BorderLayout.NORTH);

        // Panel con botones
        JPanel frame_buttons = new JPanel();
        frame_buttons.setBackground(new Color(0xf4f46f));

        JButton btnAgregar = new JButton("Agregar Libro");
        btnAgregar.setBackground(new Color(0x1f4e79));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFont(new Font("Arial", Font.PLAIN, 15));
        frame_buttons.add(btnAgregar);

        JButton btnMostrar = new JButton("Mostrar Libros");
        btnMostrar.setBackground(new Color(0x27ae60));
        btnMostrar.setForeground(Color.WHITE);
        btnMostrar.setFont(new Font("Arial", Font.PLAIN, 15));
        frame_buttons.add(btnMostrar);

        add(frame_buttons, BorderLayout.CENTER);

        // Acción del botón Agregar
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String titulo = JOptionPane.showInputDialog("Título del libro:");
                String autor = JOptionPane.showInputDialog("Autor del libro:");
                if (titulo != null && autor != null && !titulo.isEmpty() && !autor.isEmpty()) {
                    agregarLibro(titulo, autor);
                } else {
                    JOptionPane.showMessageDialog(null, "Por favor ingresa ambos campos.");
                }
            }
        });

        // Acción del botón Mostrar
        btnMostrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarLibros();
            }
        });

        setVisible(true);
    }

    // Método para insertar libro
    public void agregarLibro(String titulo, String autor) {
        try {
            Class.forName("org.sqlite.JDBC"); // Activar el driver
            Connection conn = DriverManager.getConnection("jdbc:sqlite:biblioteca.db");
            Statement stmt = conn.createStatement();

            String sql = "CREATE TABLE IF NOT EXISTS libros (" +
                         "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                         "titulo TEXT NOT NULL," +
                         "autor TEXT NOT NULL)";
            stmt.execute(sql);

            String insert = "INSERT INTO libros(titulo, autor) VALUES(?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(insert);
            pstmt.setString(1, titulo);
            pstmt.setString(2, autor);
            pstmt.executeUpdate();

            pstmt.close();
            stmt.close();
            conn.close();

            JOptionPane.showMessageDialog(this, "Libro agregado correctamente.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    // Método para mostrar libros guardados
    public void mostrarLibros() {
        try {
            Class.forName("org.sqlite.JDBC"); // Activar el driver
            Connection conn = DriverManager.getConnection("jdbc:sqlite:biblioteca.db");
            Statement stmt = conn.createStatement();

            String sql = "SELECT * FROM libros";
            ResultSet rs = stmt.executeQuery(sql);

            StringBuilder lista = new StringBuilder();
            while (rs.next()) {
                lista.append(rs.getInt("id")).append(" - ")
                     .append(rs.getString("titulo")).append(" - ")
                     .append(rs.getString("autor")).append("\n");
            }

            rs.close();
            stmt.close();
            conn.close();

            JOptionPane.showMessageDialog(this, lista.length() > 0 ? lista.toString() : "No hay libros registrados.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new Biblioteca();
    }
}