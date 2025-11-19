//Pawel Jandula gr. nr. 5
/*
Opis programu:
Program implementuje drzewo BST (Binary Search Tree) z roznymi operacjami na nim.
na poczatku program generuje drzewo BST na podstawie wczytanego PREORDER badz POSTORDER, a nastepnie
wykonuje na nim operacje opisane w tresci zadania. Mamy tez tutaj symulacje kolejki priorytetowej zaimplementowanej
na drzewie.
 */

import java.util.Scanner;

public class Source {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int numer = scanner.nextInt();
        for (int i = 1; i <= numer; i++) {
            System.out.println("ZESTAW " + i);
            int liczba_testow;
            liczba_testow = scanner.nextInt();
            BSTtree Drzewo = new BSTtree();
            scanner.nextLine();
            for (int j = 0; j < liczba_testow; j++) {
                String polecenie = scanner.nextLine();
                String[] NaCzesci = polecenie.split(" ");
                switch (NaCzesci[0]) {
                    case "CREATE":
                        String JakiOrder = NaCzesci[1];
                        int IloscLudzi = Integer.parseInt(NaCzesci[2]);
                        Person[] ludzie = new Person[IloscLudzi];
                        for (int k = 0; k < IloscLudzi; k++) {
                            int priorytet = Integer.parseInt(NaCzesci[3 + 3 * k]);
                            String imie = NaCzesci[4 + 3 * k];
                            String nazwisko = NaCzesci[5 + 3 * k];
                            ludzie[k] = new Person(priorytet, imie, nazwisko);
                        }
                        Drzewo.create(JakiOrder, ludzie);
                        break;

                    case "DELETE":
                        int Priorytet = Integer.parseInt(NaCzesci[1]);
                        Drzewo.delete(Priorytet);
                        break;

                    case "ENQUE":
                        int PriorytetE = Integer.parseInt(NaCzesci[1]);
                        String Imie = NaCzesci[2];
                        String Nazwisko = NaCzesci[3];
                        Person Czlowiek = new Person(PriorytetE, Imie, Nazwisko);
                        Drzewo.enque(Czlowiek);
                        break;

                    case "DEQUEMAX":
                        Drzewo.dequeMax();
                        break;

                    case "DEQUEMIN":
                        Drzewo.dequeMin();
                        break;

                    case "NEXT":
                        int NastepnyPriorytet = Integer.parseInt(NaCzesci[1]);
                        Drzewo.next(NastepnyPriorytet);
                        break;

                    case "PREV":
                        int PoprzedniPriorytet = Integer.parseInt(NaCzesci[1]);
                        Drzewo.prev(PoprzedniPriorytet);
                        break;

                    case "PREORDER":
                        Drzewo.preorder();
                        break;

                    case "INORDER":
                        Drzewo.inorder();
                        break;

                    case "POSTORDER":
                        Drzewo.postorder();
                        break;

                    case "HEIGHT":
                        System.out.println("HEIGHT: " + Drzewo.Height());
                        break;
                }
            }
        }
    }
}

class Node {
    public Person info; // element danych (klucz)
    public Node left; // lewy potomek wezla
    public Node right; // prawy lewy potomek wezla

    Node(Person info) {
        this.info = info;
        this.left = null;
        this.right = null;
    }
}

class BSTtree {
    private Node korzen;

    public BSTtree() {
        korzen = null;
    }

    public void create(String Order, Person[] Osoby) {
        korzen = null;
        if (Order.equals("POSTORDER")) {
            for (int i = Osoby.length - 1; i >= 0; i--) {
                korzen = Wstaw(korzen, Osoby[i]);
            }
        }
        if (Order.equals("PREORDER")) {
            korzen = createPreorder(Osoby, 0, Osoby.length - 1);
        }
    }

    private Node createPreorder(Person[] Osoby, int start, int end) {
        if (start > end) {
            return null;
        }
        Person root = Osoby[start];
        Node node = new Node(root);
        int i = start + 1;
        while (i <= end && Osoby[i].priority <= root.priority) {
            i++;
        }
        node.left = createPreorder(Osoby, start + 1, i - 1);
        node.right = createPreorder(Osoby, i, end);
        return node;
    }

    private Node Wstaw(Node Node, Person Osoba) {
        if (Node == null) {
            return new Node(Osoba);
        }
        if (Osoba.priority < Node.info.priority) {
            Node.left = Wstaw(Node.left, Osoba);
        } else {
            Node.right = Wstaw(Node.right, Osoba);
        }
        return Node;
    }

    public void delete(int priority) {
        if (find(priority) != null) {
            korzen = Usun(korzen, priority);
        } else
            System.out.println("DELETE " + priority + ": BRAK");
    }

    private Node Usun(Node Node, int priority) {
        if (Node == null) {
            return null;
        }
        if (priority < Node.info.priority) {
            Node.left = Usun(Node.left, priority);
        } else if (priority > Node.info.priority) {
            Node.right = Usun(Node.right, priority);
        } else {
            if (Node.right == null) {
                return Node.left;
            } else if (Node.left == null) {
                return Node.right;
            }

            Node prev = Node;
            Node nast = Node.right;
            while (nast.left != null) {
                prev = nast;
                nast = nast.left;
            }
            if (prev != Node) {
                prev.left = nast.right;
            } else
                prev.right = nast.right;
            Node.info = nast.info;
        }
        return Node;
    }

    private Person minValue(Node Node) {
        Person pommin = Node.info;
        while (Node.left != null) {
            pommin = Node.left.info;
            Node = Node.left;
        }
        return pommin;
    }

    private Person maxValue(Node Node) {
        Person pommax = Node.info;
        while (Node.right != null) {
            pommax = Node.right.info;
            Node = Node.right;
        }
        return pommax;
    }

    public void enque(Person osoba) {
        korzen = Wstaw(korzen, osoba);
    }

    public void dequeMin() {
        if (korzen != null) {
            Person minimum = minValue(korzen);
            System.out.println("DEQUEMIN: " + minimum.priority + " - " + minimum.name + " " + minimum.surname);
            delete(minimum.priority);
        } else {
            System.out.println("DEQUEMIN: BRAK");
        }
    }

    public void dequeMax() {
        if (korzen != null) {
            Person maksimum = maxValue(korzen);
            System.out.println("DEQUEMAX: " + maksimum.priority + " - " + maksimum.name + " " + maksimum.surname);
            delete(maksimum.priority);
        } else {
            System.out.println("DEQUEMAX: BRAK");
        }
    }

    public void next(int priority) {
        Node travel = nextNode(korzen, null, priority);
        if (travel != null && find(priority) != null) {
            System.out.println("NEXT " + priority + ": " + travel.info.priority + " - " + travel.info.name + " " + travel.info.surname);
        } else {
            System.out.println("NEXT " + priority + ": BRAK");
        }
    }

    public Node nextNode(Node Node, Node zapamietany, int priorytet) {
        if (Node == null) {
            return zapamietany;
        }
        if (Node.info.priority == priorytet) {
            return nextNode(Node.right, zapamietany, priorytet);
        } else if (Node.info.priority > priorytet) {
            zapamietany = Node;
            return nextNode(Node.left, zapamietany, priorytet);
        } else {
            return nextNode(Node.right, zapamietany, priorytet);
        }
    }

    public void prev(int priority) {
        Node travel = prevNode(korzen, null, priority);
        if (travel != null && find(priority) != null) {
            System.out.println("PREV " + priority + ": " + travel.info.priority + " - " + travel.info.name + " " + travel.info.surname);
        } else {
            System.out.println("PREV " + priority + ": BRAK");
        }
    }

    public Node prevNode(Node Node, Node zapamietany, int priorytet) {
        if (Node == null) {
            return zapamietany;
        }
        if (Node.info.priority == priorytet) {
            return prevNode(Node.left, zapamietany, priorytet);
        } else if (Node.info.priority < priorytet) {
            zapamietany = Node;
            return prevNode(Node.right, zapamietany, priorytet);
        } else {
            return prevNode(Node.left, zapamietany, priorytet);
        }
    }

    public Node find(int priority) {
        return findNode(korzen, priority);
    }

    private Node findNode(Node node, int priority) {
        if (node == null || node.info.priority == priority) {
            return node;
        }
        if (priority < node.info.priority) {
            return findNode(node.left, priority);
        } else {
            return findNode(node.right, priority);
        }
    }

    public void preorder() {
        StringBuilder sb = new StringBuilder();
        sb.append("PREORDER: ");
        RecPreorder(korzen, sb);
        if (sb.length() > 10) {
            sb.setLength(sb.length() - 2);
        }
        System.out.println(sb.toString());
    }

    private void RecPreorder(Node Node, StringBuilder sb) {
        if (Node != null) {
            sb.append(Node.info.priority).append(" - ").append(Node.info.name).append(" ").append(Node.info.surname).append(", ");
            RecPreorder(Node.left, sb);
            RecPreorder(Node.right, sb);
        }
    }

    public void postorder() {
        StringBuilder sb = new StringBuilder();
        sb.append("POSTORDER: ");
        RecPostorder(korzen, sb);
        if (sb.length() > 11) {
            sb.setLength(sb.length() - 2);
        }
        System.out.println(sb.toString());
    }

    private void RecPostorder(Node Node, StringBuilder sb) {
        if (Node != null) {
            RecPostorder(Node.left, sb);
            RecPostorder(Node.right, sb);
            sb.append(Node.info.priority).append(" - ").append(Node.info.name).append(" ").append(Node.info.surname).append(", ");
        }
    }

    public void inorder() {
        StringBuilder sb = new StringBuilder();
        sb.append("INORDER: ");
        RecInorder(korzen, sb);
        if (sb.length() > 9) {
            sb.setLength(sb.length() - 2);
        }
        System.out.println(sb.toString());
    }

    private void RecInorder(Node Node, StringBuilder sb) {
        if (Node != null) {
            RecInorder(Node.left, sb);
            sb.append(Node.info.priority).append(" - ").append(Node.info.name).append(" ").append(Node.info.surname).append(", ");
            RecInorder(Node.right, sb);
        }
    }

    public int Height() {
        return RecHeight(korzen);
    }

    private int RecHeight(Node Node) {
        if (Node == null) {
            return -1;
        } else {
            int MaksLewaWysokosc = RecHeight(Node.left);
            int MaksPrawaWysokosc = RecHeight(Node.right);
            return (Maks(MaksLewaWysokosc, MaksPrawaWysokosc) + 1);
        }
    }

    private int Maks(int pierwszawartosc, int drugawartosc) {
        if (pierwszawartosc > drugawartosc)
            return pierwszawartosc;
        else
            return drugawartosc;
    }
}

class Person {
    public int priority; // priorytet osoby
    public String name;
    public String surname;

    public Person(int priority, String name, String surname) {
        this.priority = priority;
        this.name = name;
        this.surname = surname;
    }
}
/*
Testy:
input.txt
1
42
CREATE POSTORDER 9 -9 Ignace Kiteman -6 George Pope -1 Sean Kiteman -2 Venice Obyte -10 Ulysses Doe 2 Xavier Shiffmann 1 Trevor Jump 8 Trevor Xorswap 10 George Green
DELETE -9
NEXT -7
DELETE 4
ENQUE 9 Lincoln Green
DELETE 3
ENQUE -2 Sean Cook
DELETE -3
DELETE -4
DELETE 8
DEQUEMIN
POSTORDER
DEQUEMIN
DELETE -5
DEQUEMAX
DELETE 4
ENQUE 2 John Hoffmann
DEQUEMIN
ENQUE 7 Frank Green
DELETE 0
DELETE 7
DEQUEMIN
DELETE -4
DELETE 7
CREATE POSTORDER 7 -2 Alice Ike -1 Frank Vince -8 Alice Reeves -9 Henry Ulro 5 Katie Einstein 0 Henry Ike 8 John Doe
DEQUEMAX
INORDER
DELETE -4
DELETE -1
DEQUEMAX
DEQUEMAX
DELETE 8
DEQUEMIN
NEXT -4
ENQUE -8 Frank Null
ENQUE 4 Sean Loo
DEQUEMIN
DELETE -10
PREV -7
DEQUEMAX
DEQUEMAX
DEQUEMAX

output.txt:
ZESTAW 1
NEXT -7: BRAK
DELETE 4: BRAK
DELETE 3: BRAK
DELETE -3: BRAK
DELETE -4: BRAK
DEQUEMIN: -10 - Ulysses Doe
POSTORDER: -6 - George Pope, -2 - Sean Cook, -1 - Sean Kiteman, -2 - Venice Obyte, 2 - Xavier Shiffmann, 1 - Trevor Jump, 9 - Lincoln Green, 10 - George Green
DEQUEMIN: -6 - George Pope
DELETE -5: BRAK
DEQUEMAX: 10 - George Green
DELETE 4: BRAK
DEQUEMIN: -2 - Venice Obyte
DELETE 0: BRAK
DEQUEMIN: -2 - Sean Cook
DELETE -4: BRAK
DELETE 7: BRAK
DEQUEMAX: 8 - John Doe
INORDER: -9 - Henry Ulro, -8 - Alice Reeves, -2 - Alice Ike, -1 - Frank Vince, 0 - Henry Ike, 5 - Katie Einstein
DELETE -4: BRAK
DEQUEMAX: 5 - Katie Einstein
DEQUEMAX: 0 - Henry Ike
DELETE 8: BRAK
DEQUEMIN: -9 - Henry Ulro
NEXT -4: BRAK
DEQUEMIN: -8 - Alice Reeves
DELETE -10: BRAK
PREV -7: BRAK
DEQUEMAX: 4 - Sean Loo
DEQUEMAX: -2 - Alice Ike
DEQUEMAX: -8 - Frank Null
 */
