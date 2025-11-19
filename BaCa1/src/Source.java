//Pawel Jandula gr. nr. 5
/*
Opis dzialania programu:
Na poczatku wczytujemy tablice i od razu powiększamy wartości 3- krotnie dla dodatnich i 2-krotnie dla ujemnych, dzięki czemu operujemy od razu na wzorze 3*d + 2 * u
Nastepnie dla kazdej kolumny odpowiednio zaimplementowanej liczymy algorytmem Kadane najkrotszy maksymalny podciag. Do nowo stworzonej tablicy bedziemy wpisywać
odpowiednie elementy idąc kolumnami od 1 do n, następnie od 2 do n itd. Bedziemy przechodzili wszystkie kolumny w sumie k*(k-1)/2 razy, co daje nam O(n^2).
Tym oto sposobem bedziemy szukac maksymalnej podtablicy dwuwymiarowej. Stworzymy sobie 5 zmiennych, dzieki ktorym bedziemy mogli potem odczytac
maksymalną wartość podtablicy, jak i jej poczatek i koniec (i,j,k,l - maxLeft, maxRight, maxUp, maxDown)
W przypadku otrzymania takiej samej sumy, bierzemy mniejsze leksykograficznie.

 */
import java.util.Scanner;

public class Source {

    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int guardianzer = 0;
        int nr_wczyt;
        int liczbawczytywan;
        char dwukropek = ' ';
        int licznikujemnych = 0;
        int max;
        int maxStart;
        int maxEnd;
        int aktualnyStart;
        int maxDotychczas;
        liczbawczytywan = scanner.nextInt();
        for (int g = 1; g <= liczbawczytywan; g++) {
            guardianzer = 0;
            int maxSuma = -1;
            int maxLeft = 0;
            int maxRight = 0;
            int maxUp = 0;
            int maxDown = 0;
            nr_wczyt = scanner.nextInt(); //            musimy wczytywac
            dwukropek = scanner.next().charAt(0); //    puste znaki,podane przy wczytywaniu
            int n = scanner.nextInt();// wiersze
            int m = scanner.nextInt(); // kolumny
            int[][] Tab = new int[n][m]; //deklarujemy dynamicznie rozmiar tablicy dla kazdego przykladu
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < m; j++) {
                    Tab[i][j] = scanner.nextInt();
                    if (Tab[i][j] > 0) {
                        Tab[i][j] *= 3;//
                    }                           // od razu zwiekszamy wartosci w tablicy, by na nich operowac
                    if (Tab[i][j] < 0) {
                        Tab[i][j] *= 2;//
                        licznikujemnych = licznikujemnych + 1;
                    }
                }
            }
            int[] Suma = new int[n];
            for (int i = 0; i < m; i++) {
                for (int w = 0; w < n; w++) {
                    Suma[w] = 0; //zerujemy tablice
                }
                for (int j = i; j < m; j++) {
                    for (int z = 0; z < n; z++) {
                        Suma[z] += Tab[z][j]; // zapisujemy cala kolumne do sumy poprzednch indeksow z kolumny
                    }

                    //Algorytm Kadane:
                    max = 0;
                    maxStart = 0;
                    maxEnd = 0;
                    aktualnyStart = 0;
                    maxDotychczas = 0;
                    int dodatnie = 0;
                    int czyzero = 0;
                    for (int k = 0; k < n; k++) {
                        if(Suma[k] == 0)czyzero = 1; // uzywamy, gdy mamy liczby ujemne i jedno zero
                        if(Suma[k] > 0)dodatnie++; // uzywamy pozniej do sprawdzenia, czy mamy sytuacje, gdzie są same liczby ujemne
                        maxDotychczas += Suma[k];
                        if (maxDotychczas <= 0) {//rownosc, bo nie chcemy brac dodatkowego 0 na poczatku
                            maxDotychczas = 0;
                            aktualnyStart = k + 1;
                        }
                        if (max < maxDotychczas) {
                            maxStart = aktualnyStart;
                            maxEnd = k;
                            max = maxDotychczas;
                        }
                    }
                    if(dodatnie == 0 && guardianzer == 0 && czyzero == 1  && max >= maxSuma){//przypadek, gdy w tablicy mamy zera i ujemne, szukamy 1 wystapienia 0
                        guardianzer = 1;
                        int u = 0;
                        while(Suma[u]!= 0 && u < n - 1){
                            u++;
                        }
                        maxStart = u;
                        maxEnd = u;
                        max = 0;
                        maxLeft = i;
                        maxRight =  j;
                    }
                    //tu sie konczy
                    if (max > maxSuma) { // nowe maksimum
                        maxSuma = max;
                        maxLeft = i;
                        maxRight = j;       // nadpisujemy wspolrzedne bo znalezlismy lepsza podtablice
                        maxUp = maxStart;
                        maxDown = maxEnd;
                    }
                    if ((max == maxSuma) && (((maxRight - maxLeft + 1) * (maxDown - maxUp + 1)) == ((maxEnd - maxStart + 1) * (j - i + 1))) && dodatnie != 0) {// gdy suma jest rowna i liczba elementow jest rowna, bierzemy te, ktore jest mniejsze leksykograficznie
                        if (maxUp > maxStart || (maxUp == maxStart && maxDown > maxEnd) || (maxUp == maxStart && maxDown == maxEnd && maxLeft < i) || (maxUp == maxStart && maxDown == maxEnd && maxLeft == i && maxRight < j)) {// leksykograficznie, szukamy najmniejszych indeksow
                            maxLeft = i;
                            maxRight = j; //// nadpisujemy wspolrzedne bo znalezlismy lepsza podtablice
                            maxUp = maxStart;
                            maxDown = maxEnd;
                        }

                    }
                    if ((max == maxSuma) && (((maxRight - maxLeft + 1) * (maxDown - maxUp + 1)) > ((maxEnd - maxStart + 1) * (j - i + 1)))) {//najmniejsza liczba elementow lub 1 wystapienie
                        maxLeft = i;
                        maxRight = j; // // nadpisujemy wspolrzedne bo znalezlismy lepsza podtablice, ale bez maxa. bo max jest ten sam
                        maxUp = maxStart;
                        maxDown = maxEnd;
                    }


                }
            }
            System.out.print(g + ": ");
            if ((maxUp == -1) && (maxDown == -1) && (maxLeft == m - 1) && (maxRight == m -1) && licznikujemnych != (n * m)) {// w przypadku gdy algorytm Kadane nie osiagnie zadnej liczby, to oznacza, ze w tablicy nie bylo ani jednego dodatniego elementu, a maxStart i maxEnd nie zmienią wartosci i beda rowne - 1 | linijka 91 i 92
                System.out.println("ms_tab = a[0..0][0..0], msum=0");
            }
            else {
                if (licznikujemnych == (n * m)) { //gdy wczytalismy same ujemne
                    System.out.println("ms_tab is empty");
                }
                if ((licznikujemnych != (n * m))) {
                    System.out.print("ms_tab = a[" + maxUp + ".." + maxDown + "][" + maxLeft + ".." + maxRight + "], msum="); //wypisujemy "wspolrzedne" tablicy dwuwymiarowej
                }

                if ((licznikujemnych != (n * m)))
                    System.out.println(maxSuma);

                licznikujemnych = 0; //zerujemy ujemne, by w kolejnej iteracji liczyc od nowa
            }
        }
    }
}

//testy
/*
input.txt
1
1 : 10 10
1 0 4 3 0 -2 2 1 3 0
1 0 4 -2 -3 -4 -1 2 -2 4
4 0 4 2 4 -1 -4 0 3 0
-2 -2 -1 -4 -4 4 -3 3 4 -3
0 3 0 1 2 -1 0 -1 0 3
1 0 4 -3 0 2 -2 -1 0 1
-4 -1 3 -3 -1 1 0 4 -3 0
4 -1 -3 -2 4 -4 -1 -4 2 -1
-2 3 3 -3 3 0 -2 2 3 0
-2 3 -4 -4 -4 3 -4 3 0 2

output.txt
1: ms_tab = a[0..8][0..9], msum=144

input.txt ( z polecenia)
6
1 : 1 6
-2 7 -4 8 -5 4
2 : 2 5
 1 1 -1 -1 0
 1 1 -1 -1 4
3 : 2 5
 0 -1 -1 1 1
 4 -2 -2 1 1
4 : 2 5
 0 -1 -1 4 0
 4 -2 -2 0 0
5 : 2 5
 -1 -2 -3 -1 -2
 -1 -1 -1 -1 -5
6 : 2 5
 0 0 0 0 0
 0 0 0 0 0

output.txt
1: ms_tab = a[0..0][1..5], msum=39
2: ms_tab = a[0..1][0..4], msum=16
3: ms_tab = a[1..1][0..0], msum=12
4: ms_tab = a[0..0][3..3], msum=12
5: ms_tab is empty
6: ms_tab = a[0..0][0..0], msum=0

input.txt
5
1 : 10 1
-3
-2
-3
1
0
1
1
0
3
-1

2 : 4 3
2 -3 -4
4 -3 -2
4 -1 -3
0 2 1

3 : 8 2
0 2
4 -1
-3 0
0 -3
3 -1
0 4
-3 1
-1 -3



4 : 3 1
-3
0
-2


5 : 8 2
0 -1
-4 4
0 1
0 3
-4 -1
-4 0
-1 -2
-3 -3

output.txt
1: ms_tab = a[3..8][0..0], msum=18
2: ms_tab = a[0..2][0..0], msum=30
3: ms_tab = a[0..5][0..1], msum=23
4: ms_tab = a[1..1][0..0], msum=0
5: ms_tab = a[1..3][1..1], msum=24




 */


