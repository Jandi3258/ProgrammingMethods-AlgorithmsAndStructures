//Pawel Jandula gr. nr. 5
/*
Opis programu:
program polega na scaleniu posortowanych ciagow, by utrzymac posortowanie i zrobic z nich 1 ciag. Bedziemy to robic tak, ze
wrzucimy pierwsze elementy kazdego ciagu do jednej tablicy, zrobimy z niej kopiec, a nastepnie wypiszemy korzen. Nastepnie zamienimy ta wartosc
z nastepna z tego samego ciagu. Gdy dojdziemy do konca danego ciagu, zmniejszamy rozmiar kopca, dopoki bedzie wiekszy od 0.
 */
import java.util.Scanner;
public class Source {
    public static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        int ilosc_zestawow = scanner.nextInt();
        for(int i = 0; i < ilosc_zestawow; i++){
            int suma = 0;
            int ilosc_liczb = scanner.nextInt();
            int[] LiczbaElementowWTablicy = new int[ilosc_liczb];
            for(int j = 0; j < ilosc_liczb; j++){
                LiczbaElementowWTablicy[j] = scanner.nextInt();
                suma += LiczbaElementowWTablicy[j];// ile elementow w sumie z tablic - ile razy robimy kopiec
            }
            int[] Iterator = new int[ilosc_liczb];
            for(int h = 0; h < ilosc_liczb; h++){
                Iterator[h] = 1;
            }
                int [][]Elements = new int[ilosc_liczb][];

            for(int j = 0; j < ilosc_liczb; j++){
                Elements[j] = new int[LiczbaElementowWTablicy[j]];
                for(int k = 0; k < LiczbaElementowWTablicy[j]; k++){
                    Elements[j][k] = scanner.nextInt();
                }
            }
            Pair []Kopiec = new Pair[ilosc_liczb];
            for(int k = 0; k < ilosc_liczb; k++){
                Kopiec[k] = new Pair(Elements[k][0],k);
                Kopiec[k].wartosc = Elements[k][0];
                Kopiec[k].indeks = k;
            }
            int dlugosckopca = Kopiec.length;

            while(suma > 0) {
                int dlugosc = dlugosckopca;
                for (int g = dlugosc / 2 - 1; g >= 0; g--) {
                    heapify(Kopiec, dlugosc, g);wwqwqqwqwqwqwqwqwwqqq
                }
                System.out.print(Kopiec[0].wartosc + " ");
                if(Iterator[Kopiec[0].indeks] >= LiczbaElementowWTablicy[Kopiec[0].indeks]){ //gdy nie mozemy wziac nastepnego, to musimy uciac
                    Pair pom = Kopiec[0];
                    Kopiec[0] = Kopiec[dlugosckopca - 1];
                    Kopiec[dlugosckopca - 1] = pom;
                    dlugosckopca = dlugosckopca - 1;
                }
                else {
                    Kopiec[0].wartosc = Elements[Kopiec[0].indeks][Iterator[Kopiec[0].indeks]];// wrzucamy kolejny element ciagu do kopca
                    Iterator[Kopiec[0].indeks]++;//zwiekszamy indeks w tablicy
                }
                suma--;
            }
            System.out.println();
        }

    }

    private static void heapify(Pair[] kopiec, int n, int i) {//rekurencyjna budowa kopca
        int lowest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && kopiec[left].wartosc < kopiec[lowest].wartosc) {
            lowest = left;
        }
        if (right < n && kopiec[right].wartosc < kopiec[lowest].wartosc) {
            lowest = right;
        }
        if (lowest != i) {
            int swapindeks = kopiec[i].indeks;
            int swapwartosc = kopiec[i].wartosc;
            kopiec[i].indeks = kopiec[lowest].indeks;
            kopiec[i].wartosc = kopiec[lowest].wartosc;
            kopiec[lowest].indeks = swapindeks;
            kopiec[lowest].wartosc = swapwartosc;
            heapify(kopiec, n, lowest); // rekurencja w dol
        }
    }
    static class Pair{//tworzymy pare, by pamietac indeks, a nastepnie moc brac na kopiec liczbe z tej samej tablicy, co wypisalismy
        int wartosc;
        int indeks;

        Pair(int wartosc, int indeks){
            this.wartosc = wartosc;
            this.indeks = indeks;
        }
    }





}
/*
Testy:
input.txt
2
5
4 5 6 7 8
1 3 5 6
1 6 7 8 9
9 10 11 12 13 14
2 3 4 5 6 7 8
4 7 9 10 11 12 13 14
4
1 3 5 7
5
1 3 4
2 4 6 8 10
1 2 3 4 5 6 7

output.txt
1 1 2 3 3 4 4 5 5 6 6 6 7 7 7 8 8 9 9 9 10 10 11 11 12 12 13 13 14 14
1 1 2 2 3 3 4 4 4 5 5 6 6 7 8 10


input.txt
3
4
1 7 3 10
0
1 3 5 7 9 11 13
2 4 6
1 2 3 4 5 6 7 8 9 10
2
12 14
1 8 9 10 11 12 14 16 18 20 23 24
2 4 5 6 7 8 9 13 17 19 20 23 25 28
8
2 2 2 2 2 2 2 2
1 3
4 5
6 7
2 8
1 5
1 9
10 11
15 49


output.txt
0 1 1 2 2 3 3 4 4 5 5 6 6 7 7 8 9 9 10 11 13
1 2 4 5 6 7 8 8 9 9 10 11 12 13 14 16 17 18 19 20 20 23 23 24 25 28
1 1 1 2 3 4 5 5 6 7 8 9 10 11 15 49
 */