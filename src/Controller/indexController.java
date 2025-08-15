package Controller;

public class indexController {

	public indexController() {
		super();
	}
	
	public static int recursiva(int[] v, int tamanho, int menorAtual) {
		//Condição de parada: quando o tamanho chegar a zero, significa que percorremos todo o vetor.
		if(tamanho == 0) {
			return menorAtual;
		}
		
		
		//Relação de chamada dos passos: 
		//Comparar o elemento atual com o menor valor encontrado até agora
		//Chamar a função com tamanho reduzido e retornar com os mesmos dados e o novo tamanho.
		
		if(v[tamanho - 1]< menorAtual) {
			menorAtual = v[tamanho - 1];
		}
		
		return recursiva(v, tamanho - 1, menorAtual);
	}

}
