package es.upm.aled.ejerciciostema2.ej22;

public class ejercicio1 {
	/*Torres de Hanoi: hay que mover N discos de la torre A a la torre B. Pero
	debemos mover con las siguientes restricciones:
	1. Los discos se mueven de forma individual.
	2. No puede haber un disco mas ancho sobre otro menos estrecho
	3. Solo podemos mover el disco que se encuentra en la parte mas alta de
	la torre
	Diseñar el algoritmo que permita resolver el problema.*/
	
	//QUE VAMOS A HACER
	/*Para mover N discos de A a B usando C como auxiliar:
		Mueve N−1 discos de A a C usando B como auxiliar.
		Mueve el disco más grande (el de abajo) de A a B.
		Mueve los N−1 discos de C a B usando A como auxiliar.
	*/
	 public static void hanoi(int n, char origen, char destino, char auxiliar) {
		  // Caso base: solo un disco
	        if (n == 1) {
	            System.out.println("Mover disco de " + origen + " a " + destino);
	            return;
	        }
	        
	        // Paso 1: mover los N-1 discos superiores a la torre auxiliar
	        hanoi(n - 1, origen, auxiliar, destino);

	        // Paso 2: mover el disco más grande a la torre destino
	        System.out.println("Mover disco de " + origen + " a " + destino);

	        // Paso 3: mover los N-1 discos desde la torre auxiliar a la torre destino
	        hanoi(n - 1, auxiliar, destino, origen);
	    }
	 
	 public static void main(String[] args) {
	        int n = 3; // número de discos
	        System.out.println("Movimientos para " + n + " discos:");
	        hanoi(n, 'A', 'B', 'C');
	    }
}
