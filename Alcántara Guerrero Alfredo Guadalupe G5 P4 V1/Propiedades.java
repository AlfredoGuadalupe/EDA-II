public class Propiedades{
 
	public static void main(String[] args) {
  		String a="";
		a += "\nNombre de usuario:\t\t\t"+System.getProperty("user.name");
		a += "\nDirectorio principal:\t\t\t"+System.getProperty("user.home");
		a += "\nSistema operativo:\t\t\t"+System.getProperty("os.name");
		a += "\nVersion del sistema operativo:\t\t"+System.getProperty("os.version");
		a += "\nArquitectura del sistema operativo:\t"+System.getProperty("os.arch");
		a += "\nVersion de Java:\t\t\t"+System.getProperty("java.version")+"\n";

		System.out.print(a);
	}
}