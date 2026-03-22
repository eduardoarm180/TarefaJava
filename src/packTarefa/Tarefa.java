package packTarefa;
import java.util.Scanner;

public class Tarefa {
	public static void main(String[] args) {
		Scanner inp = new Scanner(System.in);
		String senha = inp.nextLine();
		if(senhaValida(senha)) System.out.println("Senha válida");
		else System.out.println("Senha inválida");
		inp.close();
	}
	public static boolean senhaValida(String senha) {
		if (senha.length() < 8) return false;
		System.out.println(senha.length());
		for(int i = 0; i < senha.length(); i++ ){
			
		}
		
		return true;
	}
}
