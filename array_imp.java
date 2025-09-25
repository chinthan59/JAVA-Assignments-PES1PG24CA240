public class array_imp {
    int a[]; //valid, but not initialized
    int b[]=new int[5]; //valid, size is 5
    int c[]=new int[0]; //valid but size is 0
    int d[]=new int[-5];    //error: NegativeArraySizeException
    int e[]=new int['a']; //size will be ascii value of 'a' is 97
}
