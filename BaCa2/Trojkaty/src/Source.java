//Pawel Jandula gr. nr. 5
/*
Na samym poczatku dostajemy n odcinkow, z ktorych probujemy utowrzyc trojkat. Zadanie polega na posortowaniu otrzymanych danych (do tego
posluzy nam sortowanie szybkie) oraz znalezieniu odcinkow, z ktorych mozna stworzyc trojkat i wypisanie ich indeksow oraz ile jest takich ,,trojek".
Uzywamy do tego bin searcha, ktorym szukamy ostatniego wystapienia odcinka, z ktorego mozna stworzyc trojkat, a nastepnie wypisanie trojki: i j k, gdzie
k to liczba z przedzialu (j + 1, najwyzszaliczba), gdzie najwyzsza liczba to ta, ktora znalezlismy bin searchem, o ile taka istnieje,

petla w petli * bin search - zlozonosc czasowa ( n * (n-1) * log n + min(nlogn) lub max(n^2)(quicksort)


 */

import java.util.Scanner;
public class Source{
    public static int[] Tab;
    public static int low, upp;
    public static int suma;
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int n;
        n = scanner.nextInt();
        for (int k = 1; k <= n; k++) {
            int licznik = 0;
            int m;
            m = scanner.nextInt();
            Tab = new int[m];
            for (int z = 0; z < m; z++) {
                Tab[z] = scanner.nextInt();
            }
            int liczba = m;
            // Sortowanie szybkie - quick sort
            Quick_Sort(Tab,0, liczba - 1);
            System.out.print(k + ": " + "n" + "= ");
            System.out.println(m);
            for (int d = 0; d < m; d++){
                if(((d)% 25 == 0) && d != 0){
                    System.out.println();
                }
                System.out.print(Tab[d] + " ");//wypisujemy posortowana tablice
            }
            System.out.println();
            for(int i = 0; i < m - 2; i++){
                for(int j = i + 1; j < m - 1; j++){
                     low = j + 1; // ograniczenie dolne // bo chcemy szukac tylko na przedziale, ktory nam zostal
                     upp = m - 1; // ograniczenie górne
                    suma = Tab[i] + Tab[j];
                    SearchBinFirst(upp);
                        for (int l = j + 1; l < low; l++) {
                        licznik++;
                        if(licznik <= 10) {
                            System.out.print("(" + i + "," + j + "," + l + ") ");
                        }
                    }


                }
            }

            if(licznik!= 0) {
                System.out.println();
            }
            System.out.print("Total number of triangles is: ");
            System.out.print(licznik);
            System.out.println();


        }
    }



    //Quick Sort - poczatek / polega na dzieleniu elementow na mniejsze/rowne i wieksze od pivota, a nastepnie rekurencyjnym powtarzaniu czynnosci
    public static int zmiana(int[] Tab, int L, int P)
    {
        int pivot = Tab[P];
        int i = (L - 1);
        for (int j = L; j < P; j++)
        {

            if (Tab[j] <= pivot)//szukamy elementow wiekszych od pivota i zamieniamy z pivotem, by pivot byl po lewej stronie tych liczb
            {
                i++;

                int pom = Tab[i];
                Tab[i] = Tab[j];
                Tab[j] = pom;
            }
        }

        int pom = Tab[i + 1];
        Tab[i + 1] = Tab[P];//wstawiamy pivota po liczbach mniejszych i rownych od niego
        Tab[P] = pom;

        return i + 1;// pivot bedzie na tym miejscu
    }
    public static void Quick_Sort(int[] Tab, int L, int P)
    {
        if (L < P)
        {
            int indeksrozdzialu = zmiana(Tab, L, P);//podzial na liczby mniejsze, rowne od pivota i wieksze

            Quick_Sort(Tab, L, indeksrozdzialu - 1);//rekurencyjnie wywołujemy dla przedziałow, ktore dzieli pivot
            Quick_Sort(Tab, indeksrozdzialu + 1, P); // metoda dziel i zwyciezaj
        }
    }
    public static void SearchBinFirst(int upp){
        while(low <= upp) { // do momentu pozostania takiego samego elementu wskaznika lub ,,miniecia sie"
            int curr = ((low + upp) / 2);
            if(suma <= Tab[curr]){// jezeli suma jest mniejsza badz rowna, wiemy, ze musimy szukac na lewo od tej liczby
                upp = curr - 1;
            }
            if((suma > Tab[curr])){ // szukamy ostatniego wystapienia, czyli naajwyzszej mozliwej liczby
                low = curr + 1;
            }

        }
    }
//Quick Sort - koniec
}

/*  Testy:
input.txt
20
5
2 16 1 16 6
16
10 4 2 16 20 15 8 12 12 5 1 12 9 17 8 17
18
17 20 3 19 6 13 20 13 14 15 20 8 12 13 7 20 15 8
19
3 20 14 20 16 19 10 14 6 11 17 8 15 3 20 14 8 15 20
6
1 15 13 17 14 19
13
4 12 16 20 2 6 12 13 13 17 15 11 13
7
15 11 6 15 6 20 6
10
4 19 4 4 9 10 8 6 9 9
16
13 5 16 8 20 14 5 15 16 3 11 12 14 9 14 11
9
6 12 18 14 16 9 10 2 19
5
7 3 13 13 13
10
18 7 19 10 6 16 20 19 6 1
10
16 1 3 15 4 2 6 8 12 9
19
1 13 7 16 11 17 13 16 15 19 16 6 8 20 6 10 9 14 9
17
15 14 13 5 7 12 10 6 20 20 11 7 12 2 6 3 11
4
6 7 3 10
5
17 9 18 15 14
8
3 15 3 19 15 9 7 15
12
13 15 13 18 2 1 4 14 18 20 17 12
18
19 6 15 14 17 18 15 18 17 14 9 19 20 8 6 12 14 1

output.txt
1: n= 5
1 2 6 16 16
(0,3,4) (1,3,4) (2,3,4)
Total number of triangles is: 3
2: n= 16
1 2 4 5 8 8 9 10 12 12 12 15 16 17 17 20
(0,4,5) (0,8,9) (0,8,10) (0,9,10) (0,13,14) (1,2,3) (1,4,5) (1,4,6) (1,5,6) (1,6,7)
Total number of triangles is: 282
3: n= 18
3 6 7 8 8 12 13 13 13 14 15 15 17 19 20 20 20 20
(0,1,2) (0,1,3) (0,1,4) (0,2,3) (0,2,4) (0,3,4) (0,5,6) (0,5,7) (0,5,8) (0,5,9)
Total number of triangles is: 617
4: n= 19
3 3 6 8 8 10 11 14 14 14 15 15 16 17 19 20 20 20 20
(0,2,3) (0,2,4) (0,3,4) (0,3,5) (0,4,5) (0,5,6) (0,7,8) (0,7,9) (0,7,10) (0,7,11)
Total number of triangles is: 674
5: n= 6
1 13 14 15 17 19
(1,2,3) (1,2,4) (1,2,5) (1,3,4) (1,3,5) (1,4,5) (2,3,4) (2,3,5) (2,4,5) (3,4,5)
Total number of triangles is: 10
6: n= 13
2 4 6 11 12 12 13 13 13 15 16 17 20
(0,3,4) (0,3,5) (0,4,5) (0,4,6) (0,4,7) (0,4,8) (0,5,6) (0,5,7) (0,5,8) (0,6,7)
Total number of triangles is: 199
7: n= 7
6 6 6 11 15 15 20
(0,1,2) (0,1,3) (0,2,3) (0,3,4) (0,3,5) (0,4,5) (0,4,6) (0,5,6) (1,2,3) (1,3,4)
Total number of triangles is: 23
8: n= 10
4 4 4 6 8 9 9 9 10 19
(0,1,2) (0,1,3) (0,2,3) (0,3,4) (0,3,5) (0,3,6) (0,3,7) (0,4,5) (0,4,6) (0,4,7)
Total number of triangles is: 66
9: n= 16
3 5 5 8 9 11 11 12 13 14 14 14 15 16 16 20
(0,1,2) (0,3,4) (0,4,5) (0,4,6) (0,5,6) (0,5,7) (0,5,8) (0,6,7) (0,6,8) (0,7,8)
Total number of triangles is: 416
10: n= 9
2 6 9 10 12 14 16 18 19
(0,2,3) (0,7,8) (1,2,3) (1,2,4) (1,2,5) (1,3,4) (1,3,5) (1,4,5) (1,4,6) (1,5,6)
Total number of triangles is: 49
11: n= 5
3 7 13 13 13
(0,2,3) (0,2,4) (0,3,4) (1,2,3) (1,2,4) (1,3,4) (2,3,4)
Total number of triangles is: 7
12: n= 10
1 6 6 7 10 16 18 19 19 20
(0,1,2) (0,7,8) (1,2,3) (1,2,4) (1,3,4) (1,5,6) (1,5,7) (1,5,8) (1,5,9) (1,6,7)
Total number of triangles is: 57
13: n= 10
1 2 3 4 6 8 9 12 15 16
(1,2,3) (1,5,6) (1,8,9) (2,3,4) (2,4,5) (2,5,6) (2,8,9) (3,4,5) (3,4,6) (3,5,6)
Total number of triangles is: 29
14: n= 19
1 6 6 7 8 9 9 10 11 13 13 14 15 16 16 16 17 19 20
(0,1,2) (0,5,6) (0,9,10) (0,13,14) (0,13,15) (0,14,15) (1,2,3) (1,2,4) (1,2,5) (1,2,6)
Total number of triangles is: 676
15: n= 17
2 3 5 6 6 7 7 10 11 11 12 12 13 14 15 20 20
(0,2,3) (0,2,4) (0,3,4) (0,3,5) (0,3,6) (0,4,5) (0,4,6) (0,5,6) (0,7,8) (0,7,9)
Total number of triangles is: 374
16: n= 4
3 6 7 10
(0,1,2) (1,2,3)
Total number of triangles is: 2
17: n= 5
9 14 15 17 18
(0,1,2) (0,1,3) (0,1,4) (0,2,3) (0,2,4) (0,3,4) (1,2,3) (1,2,4) (1,3,4) (2,3,4)
Total number of triangles is: 10
18: n= 8
3 3 7 9 15 15 15 19
(0,2,3) (0,4,5) (0,4,6) (0,5,6) (1,2,3) (1,4,5) (1,4,6) (1,5,6) (2,3,4) (2,3,5)
Total number of triangles is: 27
19: n= 12
1 2 4 12 13 13 14 15 17 18 18 20
(0,4,5) (0,9,10) (1,3,4) (1,3,5) (1,4,5) (1,4,6) (1,5,6) (1,6,7) (1,8,9) (1,8,10)
Total number of triangles is: 115
20: n= 18
1 6 6 8 9 12 14 14 14 15 15 17 17 18 18 19 19 20
(0,1,2) (0,6,7) (0,6,8) (0,7,8) (0,9,10) (0,11,12) (0,13,14) (0,15,16) (1,2,3) (1,2,4)
Total number of triangles is: 609


 */