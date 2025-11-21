#include <stdio.h>

//Question 31
int main() {
  int a = 0;
  //   0        1       2       4
  a = (a++) + (a++) - (a++) + (++a);
  printf("%d\n", a);

  return 0;
}
//Output => 3. it's all Undefined behaviour there is no correct way of evaluation.

//Question 32.
int main() {
  int a = rand() % 1000;
  //a could be [0, 999] both inclusive
  printf("%d\n", a);
}
//Output => any value between [0, 999] both inclusive

//Question 33
union test {
  int x, y;
  char arr[8];
}u;
int main() {
  printf("%d\n", sizeof(u));
}
//Output => 8. in union it takes the largest size as its own size here we have int as 4 bytes
// and arr as 8 bytes. so it takes 8 bytes, if it were a **STRUCT**
//it would sum all the size and make it as it's size, in this case it would be
// 2 * 4 + 8 * 1 = 16;

//Question 34
void main() {
  int m, i=0, j=1, k=2;
  m = i++ || j++ || k++;
  printf("%d %d %d %d", m,i,j,k);
}
//Output => 1 1 2 2 . cuz remember short circuiting of || operator, so k++ never happens

//Bonus
void main() {
  int m = 5, i = 0, j=5, k=1;
  m = i++ || j++ && k++;
  printf("%d %d %d %d ", m,i,j,k);
}
//Output => 1 1 6 2.
/*
&& has higher precedence than ||. so it goes something like this
m = i++ || (j++ && k++)
the left side turns out to be 0(i++), if it were 1, none of the right side (j++ && k++)
would have executed.
*/

//Question 35
int main() {
  char buf[4] = {1,2,3,4};
  //means p = buf + 1 + 2 => buf[3]
  char p = (buf + 1)[2];
  printf("%d\n", p);

  return 0;
}
//Output => 4.

//Question 36
int main() {
  printf("%m");
}
//Output => Success. the Standard C library denotes "%m" as Success(as string).

//Bonus 
int main() {
  printf("%m%%d");
}
//Output => Success%d. obvious

//Question 37
int main() {
  printf(2 + "codeio");
}
//Output => deio. as "codeio" works as a pointer, so we do pointer arithmetic there.

//Question 38
int main() {
  int a = 5;
  double b;
  printf("%d\n", sizeof(++a + b));
  printf("%d\n", a);
  return 0;
}
//Output => 8 5. The 'a' stays as 5, cuz any operation inside the sizeof function doesn't execute at all.
// the biggest size of the two (int , float) gets stored, when added.

//Bonus
void main() {
  float a = 1.0;
  double b;
  printf("%d\n", sizeof(--a -b));
  printf("%d\n", a);
}
//Output => 8 1.0 . obvious (if u don't get it, look above).

//Question 39
void main() {
  register int i;
  scanf("%d", &i);
  printf("%d", i);
}
//Output => compiler error. cuz we ask for memory(RAM) address, when we store in CPU register.

//Question 40
void main() {
  int a = 5, b = 10;
  {
    int a = 2;
    a++;
    b++;
  }
  printf("%d %d\n", a, b);
}
//Output => 5 11. "a" in the inner block acts as a local variable so 2 becomes 3 and vanishes. but there is no 'b'
// local variable, thus the main variable gets changed to 11.

//Bonus 
int main() {
    int a = 5, b = 7;
    {
        a = 2;
        a++;
        b++;
    }
    printf("%d %d\n", a, b);
    return 0;
}
//Output => 3 8. cuz there is no reinitialisation, the same 'a' is changed to 2. and then a++ to 3.