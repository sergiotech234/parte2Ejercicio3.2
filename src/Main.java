import java.sql.*;

public class Main {

    public static void main(String[] args) {
//Conexion a una base de datos
        String url="jdbc:oracle:thin:@localhost:1521:xe";
        String user="USUARIO";
        String password="ribera";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
//Consulta para poder hacer la clasificacion
            String sql = """
                SELECT e.nombre AS nombre_equipo,
                       e.pais,
                       SUM(p.puntos) AS puntos_equipo
                FROM ciclista c
                JOIN equipo e ON c.id_equipo = e.id_equipo
                JOIN participacion p ON c.id_ciclista = p.id_ciclista
                GROUP BY e.nombre, e.pais
                ORDER BY puntos_equipo DESC
            """;

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
//Resultado en consola
            System.out.println("=== CLASIFICACIÓN POR EQUIPOS ===");

            while (rs.next()) {
                String equipo = rs.getString("nombre_equipo");
                String pais = rs.getString("pais");
                int puntos = rs.getInt("puntos_equipo");

                System.out.println(equipo + " - " + pais + " - " + puntos);
            }

            rs.close();
            st.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
