package view;
import javax.swing.JOptionPane;

import Controller.indexController;
public class Index {

	public static void main(String[] args) {
		indexController index = new indexController();
		int[] v = new int [5];
		
		for(int i = 0; i < 5; i++) {
			v[i] = Integer.parseInt(JOptionPane.showInputDialog("Insira o valor para a " + (i+1) + "° posição do vetor:"));
		}
		
		int ult = v[4]; //Valor da ultima posição do vetor;
		
		int mValor = index.recursiva(v, 5, ult);
		
		System.out.println("O menor valor do vetor é: "+ mValor);
	}

}
