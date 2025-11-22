import java.sql.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class NuevaPeliculaConRollback {
    
    public static void main(String[] args) {
        Connection conexion = null;
        
        try {
            System.out.println("=== PROGRAMA TRANSACCIONES CON ROLLBACK ===");
            
            // 1. Conectar a la base de datos
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/filmoteca", 
    "root", 
    ""  // ← PASSWORD VACÍO (así viene por defecto en XAMPP)
);
            
            System.out.println("✅ Conexión a BD exitosa");
            
            // 2. Iniciar transacción (desactivar autocommit)
            conexion.setAutoCommit(false);
            System.out.println("🔄 Transacción iniciada...");
            
            // 3. Insertar nueva película
            String sql = "INSERT INTO peliculas (titulo, anio, director) VALUES (?, ?, ?)";
            PreparedStatement stmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            stmt.setString(1, "Avatar: El camino del agua");
            stmt.setInt(2, 2022);
            stmt.setString(3, "James Cameron");
            
            System.out.println("🎬 Insertando película: Avatar: El camino del agua");
            stmt.executeUpdate();
            
            // 4. Obtener el ID generado
            ResultSet keys = stmt.getGeneratedKeys();
            long idGenerado = 0;
            if (keys.next()) {
                idGenerado = keys.getLong(1);
                System.out.println("🆔 ID generado: " + idGenerado);
            }
            
            // 5. Preguntar si provocar error
            System.out.println("---");
            String respuesta = leerTexto("❓ ¿Provocamos error para probar ROLLBACK? (s/n): ");
            
            if (respuesta.equalsIgnoreCase("s")) {
                System.out.println("💥 PROVOCANDO ERROR...");
                throw new RuntimeException("Error provocado para probar rollback");
            }
            
            // 6. Si NO hay error, hacer COMMIT
            conexion.commit();
            System.out.println("✅ COMMIT EXITOSO - Película guardada permanentemente");
            System.out.println("📊 ID final de la película: " + idGenerado);
            
        } catch (Exception e) {
            System.err.println("❌ ERROR: " + e.getMessage());
            
            // 7. Si hay error, hacer ROLLBACK
            try {
                if (conexion != null) {
                    conexion.rollback();
                    System.out.println("🔄 ROLLBACK EJECUTADO - Transacción revertida");
                    System.out.println("💡 El ID " + obtenerUltimoID() + " se perdió y no se reutilizará");
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            
        } finally {
            // 8. Cerrar conexión
            try {
                if (conexion != null) conexion.close();
                System.out.println("🔒 Conexión cerrada");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        System.out.println("=== PROGRAMA TERMINADO ===");
    }
    
    // Método para leer entrada del usuario
    public static String leerTexto(String mensaje) {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
            System.out.print(mensaje);
            return in.readLine();
        } catch (Exception e) {
            return "n";
        }
    }
    
    // Método para ver el último ID en la tabla
    public static long obtenerUltimoID() {
        try {
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/filmoteca", "root", "tu_password");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT MAX(id) as ultimo_id FROM peliculas");
            if (rs.next()) {
                return rs.getLong("ultimo_id");
            }
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}