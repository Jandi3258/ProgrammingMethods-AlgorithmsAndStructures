//Pawel Jandula gr nr 5
/*
Opis dziaÄšÂania programu:
By znaleÄšĹĂÂ pierwsze i ostatnie wystapienie elementu w tablicy 2D, bedziĂÂmy przechodziĂÂ wierszami po kolei i szukaĂÂ wystĂÂpieÄšÂ danej liczby.
Z polecenia wiemy, ÄšĹşe leksykograficznie wystapienia liczymy od najmniejszego indeksu wiersza, a w przypadku gdy sĂÂ rowne, to bierzemy ten z mniejszym indeksem kolumny.
Tak wiĂÂc idziemy wierszami i gdy mamy pierwsze wystapienie w wierszu danej liczby, wybieramy je i mamy finalne First. Ostatnie wystapienie danej liczby w wierszu zapamietujemy i
nadpisujemy, gdy w kolejnych wierszach znajdziemy to wystapienie.
By znaleÄšĹĂÂ wystĂÂpienie w danym wierszu, korzystam z bin_searchÄĹw : bin_search_first i bin_search_last.
 */
import  java.util.Scanner;

public class Source {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int n;
        int wiersze, kolumny;
        int szukana_wartosc;
        n = scanner.nextInt();
        for (int m = 0; m < n; m++) {
            wiersze = scanner.nextInt();
            kolumny = scanner.nextInt();
            int[][] Tab = new int[wiersze][kolumny];
            for (int i = 0; i < wiersze; i++) {
                for (int j = 0; j < kolumny; j++) {
                    Tab[i][j] = scanner.nextInt();
                }

            }
            szukana_wartosc = scanner.nextInt();
            int RecFirst = Rec_BinSearch_First(Tab,szukana_wartosc,0,kolumny - 1,kolumny - 1,0,wiersze);
            if(RecFirst != -1)
                System.out.println("recFirst: " + szukana_wartosc + " = a[" + (RecFirst / 1000) + "][" + (RecFirst % 1000) + ']');
            else
                System.out.println("recFirst: " + szukana_wartosc +" missing in array ");
            int RecLast = Rec_BinSearch_Last(Tab, szukana_wartosc, 0, kolumny - 1, kolumny - 1, wiersze - 1, wiersze);
            if(RecLast != -1)
                System.out.println("recLast: " + szukana_wartosc + " = a[" + (RecLast / 1000) + "][" + (RecLast % 1000) + ']');
            else
                System.out.println("recLast: " + szukana_wartosc +" missing in array ");
            int IterFirst = Iter_Bin_Search_First(Tab, szukana_wartosc, 0, kolumny -1, wiersze);
            if(IterFirst != -1)
                System.out.println("iterFirst: " + szukana_wartosc + " = a[" + (IterFirst / 1000) + "][" + (IterFirst % 1000) + ']');
            else
                System.out.println("iterFirst: " + szukana_wartosc +" missing in array ");
            int IterLast = Iter_Bin_Search_Last(Tab, szukana_wartosc, 0, kolumny - 1, wiersze);
            if(IterLast != -1)
                System.out.println("iterLast: " + szukana_wartosc + " = a[" + (IterLast / 1000) + "][" + (IterLast % 1000) + ']');
            else
                System.out.println("iterLast: " + szukana_wartosc +" missing in array ");
            System.out.println("---");

        }
    }

    static int Rec_BinSearch_First(int[][] A, int x, int L, int R, int r, int n, int ilosc_wierszy) {//r - dlugosc wiersza
        if(n == ilosc_wierszy) return -1;
        if (L > R) return Rec_BinSearch_First(A, x, 0, r, r, n + 1, ilosc_wierszy); // brak elementu // idziesz do dolu
        int m = (L + R)/ 2;
        if (x == A[n][m]) {
            if (m == L || (m == 0 || A[n][m - 1] != x)) // Sprawdzenie, czy to pierwsze wystĂÂpienie
                return m + n * 1000;
            else
                return Rec_BinSearch_First(A, x, L, m - 1, r, n, ilosc_wierszy); // Kontynuuj w lewej czĂÂÄšÂci
        }
        if (x > A[n][m])
            return Rec_BinSearch_First(A, x, m + 1, R, r, n, ilosc_wierszy); // Kontynuuj w prawej czesci
        else
            return Rec_BinSearch_First(A, x, L, m - 1, r, n, ilosc_wierszy);//Kontynuuj w lewej czesci
    }


    static int Rec_BinSearch_Last(int[][] A, int x, int L, int R, int r, int n, int ilosc_wierszy) {
        if(n == -1)return -1;
        if (L > R) return Rec_BinSearch_Last(A, x, 0, r, r, n - 1, ilosc_wierszy); // brak elementu idziesz do gory
        int m = (L + R)/ 2; // m Ă˘ÂÂ ÄšÂrodek
        if (x == A[n][m]) {
            if (m == R || m == r || A[n][m + 1] != x) // Sprawdzenie, czy to ostatnie wystĂÂpienie
                return m + n * 1000;
            else
                return Rec_BinSearch_Last(A, x, m + 1, R, r, n, ilosc_wierszy); // Kontynuuj w prawej czĂÂÄšÂci
        }
        if (x > A[n][m])
            return Rec_BinSearch_Last(A, x, m + 1, R, r, n, ilosc_wierszy);
        else
            return Rec_BinSearch_Last(A, x, L, m - 1,r ,n, ilosc_wierszy);
    }

    static int Iter_Bin_Search_First(int[][] A, int x, int L, int R, int wiersze) {
        for(int i = 0; i < wiersze; i++) {
            int s = -1; // Inicjalizujemy zmiennĂÂ s na -1, aby przechowaĂÂ indeks pierwszego wystĂÂpienia
            int zmiennaL = L, zmiennaR = R;
            while (zmiennaL <= zmiennaR) {
                int mid = (zmiennaL + zmiennaR) / 2;
                if (A[i][mid] == x) {
                    s = mid; // Aktualizujemy s na indeks mid, bo znaleÄšĹliÄšÂmy wystĂÂpienie x
                    zmiennaR = mid - 1; // Przesuwamy R w lewo, aby szukaĂÂ w lewej czĂÂÄšÂci tablicy
                } else if (A[i][mid] < x) {
                    zmiennaL = mid + 1; // Szukamy w prawej czĂÂÄšÂci tablicy
                } else {
                    zmiennaR = mid - 1; // Szukamy w lewej czĂÂÄšÂci tablicy
                }
            }
            if(s != -1){
                return s + i * 1000;
            }
        }
        return -1; // Zwracamy indeks pierwszego wystĂÂpienia x lub -1, jeÄšÂli x nie wystĂÂpuje w tablicy
    }



    static int Iter_Bin_Search_Last(int[][] A, int x, int zmiennaL, int zmiennaR, int wiersze) {
        for(int i = wiersze - 1; i >= 0; i--) {
            int s = -1; // Inicjalizujemy zmiennĂÂ s na -1, aby przechowaĂÂ indeks ostatniego wystĂÂpienia
            int L = zmiennaL, R = zmiennaR;
            while (L <= R) {
                int mid = (L + R) / 2;
                if (A[i][mid] == x) {
                    s = mid; // Aktualizujemy s na indeks mid, bo znaleÄšĹliÄšÂmy wystĂÂpienie x
                    L = mid + 1; // Przesuwamy L w prawo, aby szukaĂÂ w prawej czĂÂÄšÂci tablicy
                } else if (A[i][mid] < x) {
                    L = mid + 1; // Szukamy w prawej czĂÂÄšÂci tablicy
                } else {
                    R = mid - 1; // Szukamy w lewej czĂÂÄšÂci tablicy
                }
            }
            if (s != -1) { // Zwracamy indeks ostatniego wystĂÂpienia x lub -1, jeÄšÂli x nie wystĂÂpuje w tablicy
                return s + i * 1000;
            }
        }
        return -1;
    }

}
/* Testy:
input.txt
1
1 2
1 1
1

output.txt
recFirst: 1 = a[0][0]
recLast: 1 = a[0][1]
iterFirst: 1 = a[0][0]
iterLast: 1 = a[0][1]
---


input.txt:
6
3 3
1 1 1
1 1 1
1 1 1
1
3 4
0 0 0 0
0 1 2 2
2 2 2 2
1
2 2
5 6
6 7
5
2 2
2 3
2 3
2
1 2
1 1
1
2 1
1
1
1


output.txt:
recFirst: 1 = a[0][0]
recLast: 1 = a[2][2]
iterFirst: 1 = a[0][0]
iterLast: 1 = a[2][2]
---
recFirst: 1 = a[1][1]
recLast: 1 = a[1][1]
iterFirst: 1 = a[1][1]
iterLast: 1 = a[1][1]
---
recFirst: 5 = a[0][0]
recLast: 5 = a[0][0]
iterFirst: 5 = a[0][0]
iterLast: 5 = a[0][0]
---
recFirst: 2 = a[0][0]
recLast: 2 = a[1][0]
iterFirst: 2 = a[0][0]
iterLast: 2 = a[1][0]
---
recFirst: 1 = a[0][0]
recLast: 1 = a[0][1]
iterFirst: 1 = a[0][0]
iterLast: 1 = a[0][1]
---
recFirst: 1 = a[0][0]
recLast: 1 = a[1][0]
iterFirst: 1 = a[0][0]
iterLast: 1 = a[1][0]
---

 */