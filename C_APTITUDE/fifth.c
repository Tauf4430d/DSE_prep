#include <stdio.h>

//Question 41
int main() {
    int x = 10, *y, **z;
    y = &x;
    z = &y;
    printf("%d\n", *y);
    printf("%d\n", **z);
    printf("%d\n", *(*z));
    
    return 0;
}
//Output => 10 10 10. **z and *(*z) are same.

//Question 42
int main() {
    int a = 1, b = 2, c = 3;
    char d = 0;
    if(a,b,c,d)
        printf("codeio");
    else 
        printf("no");
    return 0;
}
//Output => no. cuz of ',' operator, the last value is selected, which is 0(it doesn't matter that it's a char).

//Question 43
int main() {
    char *str = "c";
    printf("%c", *&*str);
    return 0;
}
//Output => c. the "&*" cancels each out --> so we're left with *str which is 'c'.
/*

*str → dereference the pointer → gives the value 'c'
&(*str) → take the address of that value → gives back the address that str was originally holding
i.e., &(*str) = str
*(&(*str)) → dereference the address again → back to 'c'

*/

//Question 44
int main() {
  if(printf("coding"))
    switch (printf(" is"))
      while(printf(" fun"));
}
//Output => coding is. there is no case inside the switch. 

//Question 45 
int main() {
  int x = 4, y = 4, z = 4;
  if(x == y == z)
    printf("Yes");
  else 
    printf("No");
}
//Output => No. (x == y) == z => 1 == z => 0. so else case gets executed

//Bonus
int main() {
    int x = 4, y = 4, z = 2;
    if(x == y == --z) 
        printf("Yes");
    else 
        printf("No");
    return 0;
}
//Output => yes. if it were z--, it would've been No

//Question 46
void main() {
  int i, j= 3;
  float k = 7;
  i = k % j;
  printf("%d", i);
}
//Output => error. cuz % operator only used between integers

//Bonus
#include <math.h>
void main() {
  int i, j= 3;
  float k = 7;
  i = fmod(k,j);
  printf("%d", i);
}
//Output => 1. we need to the math header file

//Question 47
void main() {
  int a, b = 1;
  int arr[5] = {1,2,3,4,5};
  a = 5 * 4 + arr[--b] - (9 / b);
}
//Output => floatint point exception(division by zero). first the --b gets done. and when the 9/b get evaluated .... bam ...error

//Bonus 
void main() {
  int a, b = 1;
  int arr[5] = {1,2,3,4,5};
  a = 5 * 4 + arr[b++] - (9 / b);
}
//Output => 18. arr[1] => 1. 9/2 => 4. 5 * 4 => 20 => 22 - 4 => 18

//Question 48
void main() {
  int a = 9;
  float b;
  b = a / 2;
  printf("%f\n", b);
}
//Output => 4.00000. 

//Bonus 
void main() {
  int a = 9;
  float b;
  b = (float)a/2;
  printf("%f\n", b);
}
//Output => 4.5000. it becomes like this => ((float)a)/2, if it were like tis (float)(a/2) => 4.0000

//Question 49
void main() {
  int x = 0, k;
  while(+(+x--) != 0) {
    x++;
  }
  printf("%d", x);
}
//Output => -1. let's remove the + from the equation, as it does nothing. +(+x--) => (x-- != 0) => (0 != 0) => 0 and now x = -1.

//Bonus 
void main() {
  int x = 0, k;
  while(+(+x--) == 0) {
    x--;
  }
  printf("%d", x);
}
//Output => -3. look closely, you'll get it.

//Quesion 50
int reverse(int i) {
  if(i > 5)
    exit(0);
  printf("%d\n", i);
  return reverse(i++);
}
void main() {
  reverse(1);
}
//Output => 1 1 1 1 1 1...infinity. look carefully.