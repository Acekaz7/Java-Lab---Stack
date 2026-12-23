import module java.base;

void main() {
    Scanner sc = new Scanner(System.in);

    String s = sc.next();
    String t = sc.next();

    char[] a = new char[1000];
    char[] b = new char[1000];

    int top1 = -1;
    int top2 = -1;

    for(int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);

        if(c == '#') {
            if (top1 >= 0)
                top1--;
        }
        else{
            top1++;
            a[top1] = c;
        }
    }

    for(int i = 0; i < t.length(); i++) {
        char c = t.charAt(i);

        if(c == '#') {
            if (top2 >= 0)
                top2--;
        }
        else{
            top2++;
            b[top2] = c;
        }
    }

    boolean same = true;

    if(top1 != top2)
        same = false;
    else{
        for(int i = 0; i <= top1; i++) {
            if(a[i] != b[i])
                same = false;
        }
    }

    IO.println(same);
}
