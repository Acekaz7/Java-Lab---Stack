import module java.base;

void main() {
    Scanner sc = new Scanner(System.in);

    String s = sc.next();
    char[] a = new char[1000];
    int top = -1;
    boolean valid = true;

    for(int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if(c == '(' || c == '{' || c == '[') {
            top++;
            a[top] = c;
        }
        else{
            if (top == -1) {
                valid = false;
                break;
            }

            if(c == ')' && a[top] != '(' ||
                    c == '}' && a[top] != '{' ||
                    c == ']' && a[top] != '[') {
                valid = false;
                break;
            }

            top--;
        }
    }

    if (top != -1)
        valid = false;

    IO.println(valid);
}
