public class Main {
    public static void main(String[] args) {
        System.out.println("Probando conexión con SQLite:");
        CreadorConexion gestorSQLite = new CreadorSQLite(); //Usa la fábrica de SQLite
        gestorSQLite.conectarYProbar();

        System.out.println("\nProbando conexión con PostgreSQL:");
        CreadorConexion gestorPostgres = new CreadorPostgreSQL(); //Usa la fábrica de PostgreSQL
        gestorPostgres.conectarYProbar();
    }
}