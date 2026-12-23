import module java.base;

void main() {
    Scanner sc = new Scanner(System.in);

    String s = sc.next();
    int count = 0;

    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if (c == '(') {
            if (count > 0)
                IO.print(c);
            count++;
        }
        else {
            count--;
            if (count > 0)
                IO.print(c);
        }
    }
}
