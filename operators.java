public class operators {
    public static void main(){
        char op[]={'+','-','*','/','%','>','<','&','^','|','='};
        for(int i=0;i<op.length;i++){
            int a=5,b=1;
            switch (op[i]) {
                case '+':
                    System.out.println(a+b);
                    break;
                case '-':
                    System.out.println(a-b);
                    break;
                case '*':
                    System.out.println(a*b);
                    break;
                case '/':
                    System.out.println(a/b);
                    break;
                case '%':
                    System.out.println(a%b);
                    break;
                case '>':
                    System.out.println(a>b);
                    break;
                case '<':
                    System.out.println(a<b);
                    break;
                case '&':
                    System.out.println(a&b);
                    break;
                case '^':
                    System.out.println(a^b);
                    break;
                case '|':
                    System.out.println(a|b);
                    break;
                default:
                    break;
            }
        }
        String ops[]={"==","<=",">=","++","--","!=",">>","<<"};
        for(int i=0;i<ops.length;i++){
            int a=5,b=1;
            switch (ops[i]) {
                case "==":
                    System.out.println(a==b);
                    break;
                case "!=":
                    System.out.println(a!=b);
                    break;
                case ">=":
                    System.out.println(a>=b);
                    break;
                case "++":
                    System.out.println(a++);
                    break;
                case "--":
                    System.out.println(a--);
                    break;
                case ">>":
                    System.out.println(a>>0);
                    break;
                case "<<":
                    System.out.println(a<<0);
                    break;
                default:
                    break;
            }
        }
    }
}
