import module java.base;

void main() {
    Scanner sc = new Scanner(System.in);

    String s = sc.next();
    char[] a = new char[1000];
    int top = -1;

    for(int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if(top >= 0 && (a[top] == c + 32 || a[top] == c - 32)) {
            top--;
        }
        else{
            top++;
            a[top] = c;
        }
    }

    for(int i = 0; i <= top; i++) {
        IO.print(a[i]);
    }
    IO.println("");
}
