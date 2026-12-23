import module java.base;

void main() {
    Scanner sc = new Scanner(System.in);

    String s = sc.next();
    char[] a = new char[1000];
    int top = -1;

    for (int i = 0; i < s.length(); i++) {
        if (top >= 0 && a[top] == s.charAt(i)) {
            top--;
        }
        else {
            top++;
            a[top] = s.charAt(i);
        }
    }

    for (int i = 0; i <= top; i++) {
        IO.print(a[i]);
    }
}
