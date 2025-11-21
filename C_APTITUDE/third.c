#include <stdio.h>

//Question 21
int main() {
  int a[] = {1,2,3,4,5};
  int b = &a;
  int c = &a + 1;

  printf("%d\n", c-b);
  return 0;
}
//Output => 24. Oooooff. let's break it down. (the above code doesn't compile on modern compiler btw)
//            type
// a     -->  int *       --> pointer to a[0] element.
// &a    -->  int (*)[6]  --> pointer to the entire 6 elements.
// &a[0] -->  int *       --> pointer to a[0] element.

//printf("%p\n", (void*)(a + 1));   // 1004 (next int)
//printf("%p\n", (void*)(&a + 1));  // 1024 (next array of 6 ints!)

// a + 1 moves 4 bytes (1 int)
// &a + 1 moves 24 bytes (6 ints)

//Question 22
int main() {
  int arr[] = {1,2,3,4,5,6};
  int *ptr = (int *)(&arr + 1);
  printf("%d\n", *(ptr-1));
}
//Output => 6. cuz the ptr is pointer of integer type which points to a place after 6
//cuz we added 24 bytes(same size the arr pointer) to it
// and we minus 1 (4bytes) from it. so now it points to 6 and not one cuz ptr is an integer pointer and
//not a "int (*)[6]" pointer

//Question 23 
#define R 10
#define C 20

int main() {
  int (*p)[R][C];
  //int arr[R][C] // the above and this are same.
  printf("%d\n", sizeof(*p));
  return 0;
}
//Output => 800. cuz 10 * 20 -> 200 elements, each of 4 bytes so 4 * 200 => 800.
//the (*p) is just like a variable like 'arr'=> int arr[][].

//Bonus
int main() {
  int (p)[R][C];
//int p[R][C]; same shit
  printf("%d\n", sizeof(p));  
}
//Output => 800. now it's just a regular 2D array.
//So what's the difference between the int (*p)[10][20] and int (p)[10][20].

//The first one is a **POINTER** to a 2D array, while other is a literal 2D array with allocated space.
//The pointer doesn't create an 2D array but can point to a 2D array. but the second one is a 2d array.

//Question 24
void main() {
  int x = 10;

  static int y = x;

  if(x == y) printf("yes");
  else printf("No");
}
//Output => error . cuz static has to be initialized with constants

//Question 25
void main() {
  int i;
  i = (printf("code "), printf("io"));
//i = (1,2,3,4) => i = 4. cuz it takes the last value.  
  printf("%d\n", i);
}
//Output => code io 2. cuz the printf() returns how many characters it prints so "io" has 2.

//Notes on **COMMA** operator in C.
/*
It is not only a separator or elements but also an operator.
It evaluates multiple expressions, left to rightand returns the value of last expression.
it can be used in variable assignment "int i = (2, 3, 5)";
or in loop. "for(int i=1,j=1; i<0, j<2; i++, j++)" this loop will runs cuz it only bothers about j<2 and 
doesn't consider i<0 at all
The below question show this behaviour exactly
*/

//Question 26
int main() {
  int i, j, p=0, q=2;

  for(i=0, j=0; i<p, j<q; i++, j++) {
    printf("Codeio\n");
  }
}

//Output => Codeio Codeio (two times). cuz it doesn't consider i<0 and only considers j<2 cuz of comma operator
// i's value will change but it doesn't affect the loop at all.

//Question 27
int main() {
  https://www.google.com
  printf("Hello");
  return 0;
}
//Output => Hello. the "https:" is a goto label and after the semicolon is a normal comment.
//so our code compiles and works properly.

//Bonus
int main() {
  https:
  printf("Hello");
  goto https;
  
  return 0;
}
//Output => Hello Hello Hello... infinite loop, cuz obvious.

//NOTE : "int arr[][2] = { {1,2}, {3,4} };" --> this declaration doesn't give an error of dimension
//so do this "int arr[2][2] = { {1,2}, {3,4} };" --> no error
// But this will give an error --> "int arr[2][] = { {1,2}, {3,4} };" --> error
//and this -> "int arr[][] = { {1,2}, {3,4} };"--> error
//The inner arrays dimensions must be declared.

//Question 28
int main() {
  int arr[2][2] = { {1,2}, {3,4} };
    
  for(int i=0; i<2; i++)
      for(int j=0; j<2; j++)
          printf("%d ", j[i[arr]]);
}
//Output -> 1 2 3 4. 
/*
arr[i][j] == j[i[arr]].

arr[i][j] == *(*(arr + i) + j)

*(arr + i) ==> points to the ith inner array in the outer array

*(*(arr + i) + j) ==> points to the jth element in ith inner array

In C, a[b] == *(a+b) == b[a]

so j[i[arr]] == j[arr[i]] == *(j + arr[i]) == *(j + i[arr]) == *(j + *(arr + i)) 

and then arr[j][i] == i[j[arr]]. cuz we add j to the arr pointer which gets us the jth inner array and we add to i
to get the ith element in that jth inner array same as arr[j][i];
*/

//Question 29
int main() {
    int arr[] = {00001, 000100, 100000 };
    for(int i=0; i<3; i++)
        printf("%d ", arr[i]);
    return 0;
}
//Output => 1, 64, 100000. Any number starts with a 0 is in Octal number system.so the compiler
//treats 00001 as 8^0 and 000100 as 8^2 and 1000000 as normal integer, as it doesn't start with a 0.

//Question 30
int main() {
  int a, b = 10;
  a = -b--;
  printf("%d %d\n", a, b);
  return 0;
}
//Output => -10 9. both - and -- are unary operator of same precedence. so we do -(b--) ==> -(10)
