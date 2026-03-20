import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class AgeVerifier {
	
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("Schreibe dein Name:");
		String name = scanner.nextLine();

		System.out.print("Schreibe dein Geburtsjahr:");
		int jahr = scanner.nextInt();

        System.out.print("Schreibe dein Geburtsmonat:");
        int monat = scanner.nextInt();

        System.out.print("Schreibe dein Geburtsdatum:");
        int tag = scanner.nextInt();

		LocalDate dataNascimento = LocalDate.of(jahr, monat, tag);
		LocalDate hoje = LocalDate.now();

		int idade = Period.between(dataNascimento, hoje).getYears();

		if (idade >=18) {
			System.out.println(name +", Eintritt erlaubt");
		}else{
			System.out.println(name +", Eintritt nicht erlaubt");
		}

	scanner.close();
}
}

//Dokumentation des Codes. 

// LocalDate = macht dein System mit Daten arbeiten
// Period.between = macht den Berechnung der Differenz zwischen zwei Daten
// if (idade >= 18) Geschäftsregel
// imports, sind von Java, um die Flexibilität im Code zu gewährleisten, um Klassen vorhanden im Java zu verwenden. 