import java.util.Scanner;

public class RileyEmocoes {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);

int alegria = 0;
int tristeza = 0;


System.out.print("Quantas amizades Riley fez? ");
int amizades = sc.nextInt();

if (amizades > 0) {
alegria += amizades * 10;
} else {
tristeza += 30;
}


System.out.print("Digite a nota A1: ");
double A1 = sc.nextDouble();

System.out.print("Digite a nota A2: ");
double A2 = sc.nextDouble();

System.out.print("Digite a nota A3: ");
double A3 = sc.nextDouble();

double media = (A1 + A2 + A3) / 3;

if (media >= 7) {
alegria += 50;
} else {
tristeza += 50;
}


System.out.print("Quantos exercícios Riley fez (0 a 10)? ");
int feitos = sc.nextInt();

int naoFeitos = 10 - feitos;

alegria += feitos * 10;
tristeza += naoFeitos * 10;


System.out.println("\nPontuação final:");
System.out.println("Alegria: " + alegria);
System.out.println("Tristeza: " + tristeza);

if (alegria > tristeza) {
System.out.println("A mudança para a nova cidade foi uma experiência incrível para Riley.");
} else {
System.out.println("A mudança para a nova cidade foi complicada para Riley.");
}

sc.close();
}
}