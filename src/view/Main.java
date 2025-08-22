package view;

import java.util.Scanner;
import controller.Div;

public class Main{
  public static void main(String args[]){
    Scanner in = new Scanner(System.in);
    Div di = new Div();

    Double dividendo = input_int("Insira o dividendo:");
    Double divisor = input_int("Insira o divisor:");

    System.out.println(dividendo +" % " +divisor +" = " +di.divisao(dividendo,divisor));
  }
  public static Double input_int(String text){
    Scanner in = new Scanner(System.in);
    while(true){
      System.out.println(text);
      Double num = in.nextDouble();
      return num;
    }
  }
}
