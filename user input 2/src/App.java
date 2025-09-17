import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {



        Scanner in = new Scanner(System.in);  //ei ole normaali javassa. Pitää "importtaa" erikseen
        String input= "";
        int result = 0; // Voi myös olla double (double result = 0;)

        // Integer values
        System.out.println("Write a number, I will multiply it by 10");
        input = in.nextLine();

        // result = input * 10;  // Aluksi tulee syntax error, koska "input" komentoon voi laittaa vain "String" lukuja. Ei numeroita. (Lukee numeron 2 oletuksena ns. "kirjan 2") -> Pitää convertaa inputin "string" value "int" valueksi
        result = Integer.parseInt(input) * 10; // Tällä komennolla vältää syntaks errorin kun tekee laskuja "int result" komennolla. Voi myös olla Double komento (result = Double.parseDouble(input) * 10;)

        System.out.println(result);

        // Huom! Älä käytä "nextInt" komentoa (result = in.nextInt();) voi toimia, tai sitten ei toimi ja tulee outoja erroreita. Aina käytä "nextLine" komentoa

        // System.out.println("Please type something. I will then write it to the console");
        // //input = "Hello"; Ei lueta koodista, vaan consolista
        // input = in.nextLine();

        // System.out.println("You typed " + input);
        








    }
}