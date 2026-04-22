import java.sql.*;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n1. Añadir artista");
            System.out.println("2. Listar artistas");
            System.out.println("3. Añadir concierto");
            System.out.println("4. Listar conciertos");
            System.out.println("5. Registrar entrada");
            System.out.println("6. Listar entradas");
            System.out.println("0. Salir");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> insertarArtista();
                case 2 -> listarArtistas();
                case 3 -> insertarConcierto();
                case 4 -> listarConciertos();
                case 5 -> insertarEntrada();
                case 6 -> listarEntradas();
            }

        } while (opcion != 0);
    }

    // INSERT ARTISTA
    static void insertarArtista() {
        try (Connection con = ConexionBD.conectar()) {

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Genero: ");
            String genero = sc.nextLine();
            System.out.print("Pais: ");
            String pais = sc.nextLine();

            String sql = "INSERT INTO Artista(nombre, generoMusical, paisOrigen) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, nombre);
            ps.setString(2, genero);
            ps.setString(3, pais);

            ps.executeUpdate();
            System.out.println("Artista añadido");

        } catch (SQLException e) {
            System.out.println("Error BD");
        }
    }

    // LISTAR ARTISTAS
    static void listarArtistas() {
        try (Connection con = ConexionBD.conectar()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Artista");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.out.println("Error");
        }
    }

    // INSERT CONCIERTO
    static void insertarConcierto() {
        try (Connection con = ConexionBD.conectar()) {

            System.out.print("ID artista: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Lugar: ");
            String lugar = sc.nextLine();

            System.out.print("Precio: ");
            double precio = sc.nextDouble();

            String sql = "INSERT INTO Concierto(artista_id, fecha, lugar, precioEntrada) VALUES (?, SYSDATE, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, lugar);
            ps.setDouble(3, precio);

            ps.executeUpdate();
            System.out.println("Concierto añadido");

        } catch (SQLException e) {
            System.out.println("Error");
        }
    }

    // LISTAR CONCIERTOS
    static void listarConciertos() {
        try (Connection con = ConexionBD.conectar()) {

            String sql = "SELECT c.id, a.nombre, c.lugar FROM Concierto c JOIN Artista a ON c.artista_id = a.id";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " - " + rs.getString(2) + " en " + rs.getString(3));
            }

        } catch (SQLException e) {
            System.out.println("Error");
        }
    }

    // INSERT ENTRADA
    static void insertarEntrada() {
        try (Connection con = ConexionBD.conectar()) {

            System.out.print("ID concierto: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Comprador: ");
            String comp = sc.nextLine();

            System.out.print("Cantidad: ");
            int cant = sc.nextInt();

            String sql = "INSERT INTO Entrada(concierto_id, comprador, cantidad, fechaCompra) VALUES (?, ?, ?, SYSDATE)";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, comp);
            ps.setInt(3, cant);

            ps.executeUpdate();
            System.out.println("Entrada registrada");

        } catch (SQLException e) {
            System.out.println("Error");
        }
    }

    // LISTAR ENTRADAS
    static void listarEntradas() {
        try (Connection con = ConexionBD.conectar()) {

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Entrada");

            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("comprador"));
            }

        } catch (SQLException e) {
            System.out.println("Error");
        }
    }
}