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
		boolean temMai = false;
		boolean temMin = false;
		boolean temNum = false;
		if (senha.length() < 8) return false;
		
		for(int i = 0; i < senha.length(); i++ ){
			char carac = senha.charAt(i);
			if (Character.isUpperCase(carac)) temMai = true;
			if (Character.isLowerCase(carac)) temMin = true;
			if (Character.isDigit(carac)) temNum = true;
		}
		return(temMai && temMin && temNum);
	}
}
