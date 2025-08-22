package controller;

public class Div{
  public static Double divisao(Double dividendo,Double divisor){
    if(dividendo < divisor) return dividendo;
    dividendo -= divisor;
    return divisao(dividendo,divisor);
  }
}
