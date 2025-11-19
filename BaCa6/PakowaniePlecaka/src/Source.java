//Pawel Jandula gr nr 5
/*
Opis Programu:
Program realizuje rozwiazanie problemu plecakowego, opisanego na wykĹadzie na 2 sposoby: rekurencyjnie oraz iteracyjnie z uzyciem stosu.

 */
import java.util.Scanner;

class DoubleObject {
    int lewy;
    int prawy;

    DoubleObject(int Lewy, int Prawy){
        this.lewy = Lewy;
        this.prawy = Prawy;
    }
}

class StackDwuwymiarowy {
    DoubleObject[] arr;
    int top;

    StackDwuwymiarowy(int rozmiar){
        arr = new DoubleObject[rozmiar];
        top = -1;
    }
    boolean IsEmpty() {
        if(top == -1){
            return true;
        }
        else return false;
    }
    void push(int Lewy, int Prawy){
        DoubleObject Obj = new DoubleObject(Lewy, Prawy);
        arr[++top] = Obj;
    }
    DoubleObject pop(){
        return arr[top--];
    }

    String wynik(){
        if(!this.IsEmpty()){
            String pom ="";
            for(int i = 0; i <= this.top; i++){
                DoubleObject Element = arr[i];
                pom += " " + Element.prawy;
            }
            return pom;
        }
        else
            return "BRAK";
    }
}

public class Source{
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int liczba_wczytywan, pojemnosc_plecaka, liczba_elementow;
        liczba_wczytywan = scanner.nextInt();
        for(int k = 0; k < liczba_wczytywan; k++){
            pojemnosc_plecaka = scanner.nextInt();
            liczba_elementow = scanner.nextInt();
            int []Wartosci = new int[liczba_elementow];
            for(int i = 0; i < liczba_elementow; i++){
                Wartosci[i] = scanner.nextInt();
            }
            String Iteracyjnie = StackSimPackage(Wartosci, pojemnosc_plecaka);
            if(Iteracyjnie == "BRAK"){
                System.out.println("BRAK");
                continue;
            }
            String Rekurencyjnie = recPackage(Wartosci, pojemnosc_plecaka, 0, "");

            System.out.println("REC: " + pojemnosc_plecaka + " =" + Rekurencyjnie);
            System.out.println("ITER: " + pojemnosc_plecaka + " =" + Iteracyjnie);
        }


    }
    public static String recPackage(int[] Element, int BrakujacaWartosc, int Aktualny_Indeks, String AktualneElementy){ //czasowo 2^n pamieciowo: n
        if(BrakujacaWartosc == 0) return AktualneElementy;// Warunek koĹcowy: jeĹli brakujÄca wartoĹÄ wynosi 0, zwracamy aktualne elementy
        if(Element.length == Aktualny_Indeks) return ""; // Warunek koĹcowy: jeĹli indeks osiÄgnÄĹ dĹugoĹÄ tablicy Element, zwracamy pustÄ wartoĹÄ
        if(Element[Aktualny_Indeks] <= BrakujacaWartosc){
            // Sprawdzamy, czy dodanie aktualnego elementu przynosi rozwiÄzanie
            String IncludeResult = recPackage(Element, BrakujacaWartosc - Element[Aktualny_Indeks],Aktualny_Indeks + 1, AktualneElementy + " " + Element[Aktualny_Indeks]);
            if(IncludeResult != ""){// JeĹli dodanie elementu przynosi rozwiÄzanie, zwracamy je
                return  IncludeResult;
            }
            else // W przeciwnym razie, kontynuujemy bez tego elementu
                return recPackage(Element, BrakujacaWartosc, Aktualny_Indeks + 1, AktualneElementy);
        }
        else// JeĹli wartoĹÄ aktualnego elementu jest wiÄksza od brakujÄcej wartoĹci, kontynuujemy bez tego elementu
            return recPackage(Element, BrakujacaWartosc, Aktualny_Indeks + 1, AktualneElementy);
    }


    static String StackSimPackage(int[] Element, int BrakujacaWartosc){ //2^n
        StackDwuwymiarowy Stos = new StackDwuwymiarowy(Element.length + 1);
        int Suma = BrakujacaWartosc;
        int AktualnyIndeks = 0;
        boolean CzyZnalezione = false;
        while(true){
            if(Suma == 0){
                CzyZnalezione = true;
                break;
            }
            if((AktualnyIndeks == Element.length) && (Stos.IsEmpty() == false)){
                DoubleObject Elem = Stos.pop();
                Suma += Elem.prawy;//wartosc
                AktualnyIndeks = Elem.lewy + 1;//indeks
            }
            if(Element[AktualnyIndeks] <= Suma){
                Stos.push(AktualnyIndeks, Element[AktualnyIndeks]);
                Suma -= Element[AktualnyIndeks];
            }
            AktualnyIndeks++;

            if(Suma == 0){
                CzyZnalezione = true;
                break;
            }

            if((AktualnyIndeks == Element.length) && Stos.IsEmpty() == false){// suma < 0 niepotrzebne
                DoubleObject Elem = Stos.pop();
                Suma += Elem.prawy;
                AktualnyIndeks = Elem.lewy + 1;
            }

            if(AktualnyIndeks == Element.length && Stos.IsEmpty() == true){
                CzyZnalezione = false;
                break;
            }
        }


        if(CzyZnalezione){
            return Stos.wynik();
        }
        else
            return "BRAK";
    }
}


/*
Testy:
input.txt:
5
10
5
4 7 2 6 9
15
3
5 10 3
20
4
6 8 12 5
8
4
3 5 2 7
12
3
4 6 2

output.txt:
REC: 10 = 4 6
ITER: 10 = 4 6
REC: 15 = 5 10
ITER: 15 = 5 10
REC: 20 = 8 12
ITER: 20 = 8 12
REC: 8 = 3 5
ITER: 8 = 3 5
REC: 12 = 4 6 2
ITER: 12 = 4 6 2

input.txt:
2
20
5
11 8 7 6 5
21
3
5 6 7

output.txt:
REC: 20 = 8 7 5
ITER: 20 = 8 7 5
BRAK

input.txt:
5
12
4
2 4 6 3
16
5
4 6 3 2 1
24
6
1 9 4 7 2 5
8
3
2 4 2
14
4
3 5 2 1

output.txt:
REC: 12 = 2 4 6
ITER: 12 = 2 4 6
REC: 16 = 4 6 3 2 1
ITER: 16 = 4 6 3 2 1
REC: 24 = 1 9 7 2 5
ITER: 24 = 1 9 7 2 5
REC: 8 = 2 4 2
ITER: 8 = 2 4 2
BRAK
 */