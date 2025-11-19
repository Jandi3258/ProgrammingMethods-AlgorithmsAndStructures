//Pawel Jandula
/*
Opis Algorytmu:
Na początku wczytujemy dane odpowiednio i rozpagtrujemy 2 przypadki: INF: i ONP:
nastepnie pozbywamy się spacji miedzy symbolami
Prrzechodzimy przez kaĹźdy znak z lewej do prawej,
operandy dodajemy bezposrednio do wyniku, operatory dodajemy na stos wedlug ch
priorytetow, jesli mamy prawy nawias, usuwamy wszystko ze stosu, aĹź do lewego
nawiasu. Na biezaco sprawdzamy poprawnosc wyrazenia. onp->inf Przechodzimy przez
kazdy znak, operand dodajemy do stosu, gdy mamy operator, pobieramy dwa operandy
ze stosu, Ĺiczymy je z operatorem i dodajemy do wyniku, a jesli jest unarny to
jeden element ze stosu. wynik tego dzialania umieszczamy na stosie i powtarzamy do samego konca
 */
import java.util.Scanner;

public class Source {
    public static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            String Typ = scanner.next();
            String input = scanner.nextLine();
            if (czyONP(Typ)) {
                System.out.print("INF: ");
                input = UsuwanieZbednychSymboliONP(input);
                char[] data = input.toCharArray();
                OnpInf(data);

            } else {
                System.out.print("ONP: ");
                input = UsuwanieZbednychSymboliINF(input);
                char[] data = input.toCharArray();
                if (TestInf(data)) {
                    InfOnp(data);
                }
                else System.out.print("error");
            }
            System.out.println();
        }
    }

    public static boolean czyONP(String str) {
        if( str.charAt(0) == 'O' ){
            return true;
        }
        else
            return false;
    }

    public static void InfOnp(char[] data) {
        StackChar stackChar = new StackChar(data.length);

        for (int i = 0; i < data.length; i++) {
            char currentChar = data[i];
            if (CzyLitera(currentChar)) {
                System.out.print(currentChar);
                System.out.print(" ");
            } else if (LewostronnyOperator(currentChar)) {
                char lastChar = stackChar.getLastElement();
                if (LewostronnyOperator(currentChar)) {
                    while (Priorytet(currentChar) <= Priorytet(lastChar) && Priorytet(lastChar) != 10) {
                        System.out.print(lastChar);
                        System.out.print(" ");
                        stackChar.pop();
                        lastChar = stackChar.getLastElement();
                    }
                    stackChar.push(currentChar);
                }
            } else if (PrawostronnyOperator(currentChar)) {
                char lastChar = stackChar.getLastElement();
                while (Priorytet(currentChar) < Priorytet(lastChar) && Priorytet(lastChar) != 10) {
                    System.out.print(lastChar);
                    System.out.print(" ");
                    stackChar.pop();
                    lastChar = stackChar.getLastElement();
                }
                stackChar.push(currentChar);
            }
            else if (currentChar == ')') {
                currentChar = stackChar.getLastElement();
                while (currentChar != '(') {
                    System.out.print(currentChar);
                    System.out.print(" ");
                    stackChar.pop();
                    currentChar = stackChar.getLastElement();
                }
                stackChar.pop();
            } else if (currentChar == '(') {
                stackChar.push(currentChar);
            }

        }
        stackChar.print();


    }
    ///////////////////////////////////////////////////////////////////////////////
    public static void OnpInf(char[] data) {
        StackString stack = new StackString(data.length);
        StackInt stackPriority = new StackInt(data.length);
        StringBuilder tmp;
        StringBuilder pomS;
        pomS = new StringBuilder();
        int operandQuantity = 0;
        int operatorQuantity = 0;
        int licznik = 0;
        int tylda = 0;
        int poprzedni = 0;
        for (int i = 0; i < data.length; i++) {
            char currentChar = data[i];

            if (CzyLitera(currentChar)) {
                stack.push(currentChar);
                stackPriority.push(Priorytet(currentChar));
                operandQuantity++;
            }
            else {
                tmp = new StringBuilder();
                if (currentChar != '~' && currentChar !='!') {
                    operatorQuantity++;
                    if (currentChar == '=' || currentChar == '^') {
                        if (stackPriority.getLastElement() < Priorytet(currentChar)) { // sprawdzamy lewa strone
                            tmp.append("(").append(stack.pop()).append(")");
                            poprzedni = 0;
                        } else {
                            if(stack.size != 0)
                                tmp.append(stack.pop());
                            poprzedni = 0;
                        }
                    } else {
                        if (stackPriority.getLastElement() <= Priorytet(currentChar)) { // sprawdzamy lewa strone
                            tmp.append("(").append(stack.pop()).append(")");
                        } else {
                            if( poprzedni == 0) {
                                tmp.append(stack.pop());//tu na pewno to
                            }
                            else {
                                poprzedni = 1;
                                String pom = stack.pop();
                                pom.substring(2);
                                tmp.append(pom);

                            }
                        }
                    }
                    stackPriority.pop();
                    String currentTmp = tmp.toString();
                    tmp = new StringBuilder();
                    if (currentChar == '=' || currentChar == '^') {
                        if (stackPriority.getLastElement() <= Priorytet(currentChar)) {
                            tmp.append("(").append(stack.pop()).append(")").append(currentChar).append(currentTmp);//tu musi byc tak
                            poprzedni = 0;
                        } else {
                            if(stack.size != 0) {
                                tmp.append(stack.pop()).append(currentChar).append(currentTmp);//konieczna
                                poprzedni = 0;
                            }
                            else {
                                tmp.append(currentChar).append(currentTmp);//poprawne
                                poprzedni = 0;
                            }
                        }
                    } else {//tu
                        if (stackPriority.getLastElement() < Priorytet(currentChar)) {
                            tmp.append("(").append(stack.pop()).append(")").append(currentChar).append(currentTmp);//to jest dobrze
                            poprzedni = 0;

                        }
                        else {
                            if (stack.array[0].substring(1,1) !=  " ") {
                                String zmienna = stack.pop();
                                tmp.append(zmienna).append(currentChar).append(currentTmp);
                            } else {
                                tmp.append(currentChar).append(currentTmp);
                            }
                            poprzedni = 0;


                        }
                    }
                } else {
                    if (stackPriority.getLastElement() < Priorytet(currentChar)) {
                        tmp.append(currentChar).append("(").append(stack.pop()).append(")");
                        poprzedni = 0;
                    } else {
                        tmp.append(currentChar).append(stack.pop());//tu tez tak musi byc
                        poprzedni = 0;
                    }
                }
                stackPriority.pop();
                pomS = tmp;
                stack.push(tmp.toString());

                stackPriority.push(Priorytet(currentChar));
            }
        }
        if (operandQuantity - 1 == operatorQuantity) {
            int licznikliczb = 0;
            int licznikznakow = 0;
            char[] c = new char[pomS.length()];
            for (int i = 0; i < pomS.length(); i++) {
                c[i] = pomS.charAt(i);
                if(CzyLitera(pomS.charAt(i)))licznikliczb++;
                if(CzyZnak(pomS.charAt(i)))licznikznakow++;
            }
            if(data.length == 1 && CzyLitera(data[0])){
                System.out.print(data);
            }
            else if(TestInf(c) && (licznikliczb +  licznikznakow  == data.length)){
                for (int i = 0; i < pomS.length() - 1; i++) {
                    System.out.print(pomS.charAt(i) + " ");
                }
                System.out.print(pomS.charAt(pomS.length() - 1));
            }
            else
                System.out.print("error");
        } else {
            System.out.print("error");
        }
        operandQuantity = 0;
        operatorQuantity = 0;
    }
    ////////////////////////////////////////////////////////////////////////////////////////////////////////
    public static boolean TestInf(char[] data) {
        int stan = 0;
        int operandCounter = 0;
        int operatorCounter = 0;
        int openBracketCounter = 0;
        int closedBracketCounter = 0;
        char firstBracket = '(';
        char lastBracket = ')';
        for (int i = 0; i < data.length; i++) {
            char currentChar = data[i];
            if (CzyLitera(currentChar)) {
                if (stan == 0 || stan == 2) {
                    stan = 1;
                } else {
                    return false;
                }
                operandCounter++;
            } else if (DwuznakowyOperator(currentChar)) {
                if (stan == 1) {
                    stan = 0;
                } else {
                    return false;
                }
                operatorCounter++;
            } else if (currentChar == '~' || currentChar =='!') {
                if (stan == 0 || stan == 2) stan = 2;
                else return false;
            } else if (currentChar == '(') {
                if (stan == 0 || stan == 2) stan = 0;
                else return false;
                if (closedBracketCounter == 0 && openBracketCounter == 0) firstBracket = currentChar;
                lastBracket = currentChar;
                openBracketCounter++;
            } else if (currentChar == ')') {
                if (stan != 1) return false;
                if (closedBracketCounter == 0 && openBracketCounter == 0) firstBracket = currentChar;
                lastBracket = currentChar;
                closedBracketCounter++;
            }
        }
        if( stan == 1 && closedBracketCounter == openBracketCounter && firstBracket == '(' && lastBracket == ')' && operandCounter - 1 == operatorCounter){
            return true;
        }
        else return false;
    }

    private static boolean CzyLitera(char character) {
        if (character >= 'a' && character <= 'z')
            return true;
        else return false;
    }

    private static String UsuwanieZbednychSymboliINF(String str) {
        String res = "";
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            if (CzyZnak(currentChar) || CzyLitera(currentChar) || currentChar == '(' || currentChar == ')') {
                res += currentChar;
            }
        }
        return res;
    }

    private static String UsuwanieZbednychSymboliONP(String str) {
        String res = "";
        for (int i = 0; i < str.length(); i++) {
            char currentChar = str.charAt(i);
            if (CzyZnak(currentChar) || CzyLitera(currentChar)) {
                res += currentChar;
            }
        }
        return res;
    }

    private static int Priorytet (char character) {
        switch (character) {
            case '=':
                return 0;
            case '|':
                return 1;
            case '&':
                return 2;
            case '<':
            case '>':
                return 3;
            case '+':
            case '-':
                return 4;
            case '*':
            case '/':
            case '%':
                return 5;
            case '^':
                return 6;
            case '~':
            case '!':
                return 7;
        }
        if (CzyLitera(character)) return 8;
        return 10;
    }

    private static boolean LewostronnyOperator(char character) {
        char[] leftCombineOperators = {'<', '>', '+' , '-' , '*', '/', '%','&','|'};
        for (int i = 0; i < 9; i++) {
            if (character == leftCombineOperators[i]) return true;
        }
        return false;
    }

    private static boolean PrawostronnyOperator(char character) {
        char[] rightCombineOperators = {'=', '^', '~','!'};
        for (int i = 0; i < 4; i++) {
            if (character == rightCombineOperators[i]) return true;
        }
        return false;
    }

    private static boolean CzyZnak(char character) {
        char[] allowedCharacters = {'=', '<', '>', '+' , '-', '*', '/', '%', '^', '~','|','&','!'};
        for (int i = 0; i < 13; i++) {
            if (character == allowedCharacters[i]) return true;
        }
        return false;
    }

    private static boolean DwuznakowyOperator(char character) {
        char[] allowedCharacters = {'=', '<', '>', '+' , '-', '*', '/', '%', '^','&','|'};
        for (int i = 0; i < 11; i++) {
            if (character == allowedCharacters[i]) return true;
        }
        return false;
    }

}

class StackChar {
    int size;
    char[] array;
    int lastElement;

    StackChar(int sizeOfStack) {
        this.size = sizeOfStack;
        this.array = new char[sizeOfStack];
        this.lastElement = 0;
    }

    public void push(char value) {
        this.array[this.lastElement] = value;
        this.lastElement++;
    }

    public char pop() {
        if (this.lastElement > 0 ) {
            char result = this.array[this.lastElement - 1];
            this.lastElement--;
            return result;
        }
        return '0';
    }

    public char getLastElement() {
        if (this.lastElement > 0 )
            return this.array[this.lastElement - 1];
        return '0';
    }

    public void print () {
        for (int i = this.lastElement - 1; i >= 0; i--) {
            System.out.print(this.array[i] + " ");
        }

    }

}

class StackInt {
    int size;
    int[] array;
    int lastElement;

    StackInt(int sizeOfStack) {
        this.size = sizeOfStack;
        this.array = new int[sizeOfStack];
        this.lastElement = 0;
    }

    public void push(int value) {
        this.array[this.lastElement] = value;
        this.lastElement++;
    }

    public int pop() {
        if (this.lastElement > 0 ) {
            int result = this.array[this.lastElement - 1];
            this.lastElement--;
            return result;
        }
        return 0;
    }

    public int getLastElement() {
        if (this.lastElement > 0 )
            return this.array[this.lastElement - 1];
        return 0;
    }
}

class StackString {
    int size;
    String[] array;
    int lastElement;

    StackString(int sizeOfStack) {
        this.size = sizeOfStack;
        this.array = new String[sizeOfStack];
        this.lastElement = 0;
    }

    public void push(String value) {
        this.array[this.lastElement] = value;
        this.lastElement++;
    }

    public void push(char value) {
        this.array[this.lastElement] = Character.toString(value);
        this.lastElement++;
    }

    public String pop() {
        if (this.lastElement > 0 ) {
            String result = this.array[this.lastElement - 1];
            this.lastElement--;
            return result;
        }
        return "0";
    }
}

/*
input.txt
10
INF: a)+(b
ONP: ab+a~a-+
INF: a+b+(~a-a)
INF: x=~~a+b*c
INF: t=~a<x<~b
INF: ~a-~~b<c+d&!p|!!q
INF: a^b*c-d<xp|q+x
INF: x=~a*b/c-d+e%~f
ONP: xabcdefg++++++=
ONP: ab+c+d+e+f+g+

output.txt
ONP: error
INF: a + b + ( ~ a - a )
ONP: a b + a ~ a - +
ONP: x a ~ ~ b c * + =
ONP: t a ~ x < b ~ < =
ONP: a ~ b ~ ~ - c d + < p ! & q ! ! |
ONP: error
ONP: x a ~ b * c / d - e f ~ % + =
INF: x = a + ( b + ( c + ( d + ( e + ( f + g ) ) ) ) )
INF: a + b + c + d + e + f + g



input.txt
15
INF: a < x < b
INF: a = x < b
INF: (x>a) + (x<b)
INF: ((a+b*c))
ONP: abc*+
ONP: abc^*
ONP: abc*^
ONP: ab*c^
ONP: ab^c*
ONP: ab=c=
ONP: ab=c*
ONP: ab=c=
ONP: abc==
ONP: ab*c+
ONP: ab+c*

output.txt
ONP: a x < b <
ONP: a x b < =
ONP: x a > x b < +
ONP: a b c * +
INF: a + b * c
INF: a * b ^ c
INF: a ^ ( b * c )
INF: ( a * b ) ^ c
INF: a ^ b * c
INF: ( a = b ) = c
INF: ( a = b ) * c
INF: ( a = b ) = c
INF: a = b = c
INF: a * b + c
INF: ( a + b ) * c


 */