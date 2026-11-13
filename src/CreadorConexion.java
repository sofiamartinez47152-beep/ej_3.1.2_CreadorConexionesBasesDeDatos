public abstract class CreadorConexion {
    public abstract ConexionBD crearConexion(); //Metodo fábrica: Las subclases deciden qué conector instanciar
    public void conectarYProbar(){
        ConexionBD conexion = crearConexion(); //Pide el objeto a la fábrica correspondiente
        System.out.println("Estableciendo parámetros de red y seguridad...");
        conexion.ejecutarConsulta(); //Usa la conexión de forma genérica
    }
}