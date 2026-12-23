import module java.base;

void main() {
    Scanner sc = new Scanner(System.in);

    int q = sc.nextInt();
    int[] a = new int[1000];
    int top = -1;

    while(q > 0) {
        String s = sc.next();

        if(s.equals("push")) {
            int x = sc.nextInt();
            top++;
            a[top] = x;
        }
        else if(s.equals("pop")) {
            if(top == -1)
                IO.println(-1);
            else{
                IO.println(a[top]);
                top--;
            }
        }
        else if(s.equals("peek")) {
            if(top == -1)
                IO.println(-1);
            else{
                IO.println(a[top]);
            }
        }

        q--;
    }
}
