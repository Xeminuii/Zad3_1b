// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("wpisz znak");
    String ch = sc.nextLine();
    Scanner scc = new Scanner(System.in);
    System.out.println("podaj wysokosc");
    int h = scc.nextInt();
    Scanner sccc = new Scanner(System.in);
    System.out.println("podaj ilosc choinek");
    int g = sccc.nextInt();
    for (int k = 0; k < g; k++){
      for (int i = 0; i <= h; i++){
        for (int j = 0; j < h-i; j++){
          System.out.print(" ");
        }
        for (int j = 0; j < i; j++){
          System.out.print(ch);
        }
        System.out.println();
    }
    }
    }
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }