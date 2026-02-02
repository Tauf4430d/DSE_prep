#include <stdio.h>

//Question 11
int main() {
  char str[] = "codeio";//*str will always point to the first letter of the string
  char* s1 = str;//str will contain the whole string.

  for(int i=0; i<4; i++) {
    printf("%c", *str);
    s1++;
  }
  return 0;
}
//Output => cccc

//Question 12 
int main() {
  signed char i =0;//char is mapped to char if we give some number. if we use "%c" it will produce that mapped char
  //otherwise, "%d" it will give a int value. char is of a byte size(8 bits)

  for(; i>=0; i++);
  printf("%d", i);
  return 0;
}
//Output => -128. cuz char is 8 bits => 2^8 => 256 => signed => -128 to 127. it goes from 1 to 127 and overflows and this cause the termination of loop

//Question 13
int main() {
  char arr[] = {'a', 'b'};
  char *p = arr;

  if(&arr == &p) {
    printf("Same");
  } else {
    printf("Not same");
  }
}
//Output => Not same. p and &arr are same but &p has the address of the pointer variable and not the address of first element of arr.

//Question 14
int main() {
  int arr[] = {1, 2, 3};
  int *p = arr;

  printf("%d\n", sizeof(p));
  printf("%d\n", sizeof(arr));
}
//Output => 8, 12. cuz the pointers size if universal(8), irregardless of the data type cuz it's 
//going to store an address. the arr size is calculated as (no of elements * sizeof(data type))
//i.e => 3 * (sizeof(int)) => 3 * 4 = 12

//Question 15
int main() {
  int a = 1;
  int b = 1;

  int c = a || --b;
  int d = a-- && --b;

  prinft("a= %d\nb=%d\n", a, b);
  printf("c=%d\nd=%d\n", c,d);
}
//Output => a = 0; b = 0;  c =1; d=0; The only thing to keep in mind is short circuiting of operators
//For both && and ||. i.e the reason the expected answer is not the answer.
//**REMEMBER** ==> 1 && -1 = 1; 2 && 3 = 1; 8 && 8 = 1; but 7 && 0 = 0. anything && is 1 but when 0 
//enters it's 0. 

//Question 16
int main() {
  int x, y=5, z=5;
  x = y == z;
  printf("%d", x);
}
//Output => 1. obvious, isn't it. 

//Bonus
int main() {
  int x, y=5, z=5;

  x += y==z;
  printf("%d", x);
}
//Output => 1. i thought garbage value. but it seems new C compiler takes int as 0 if not declared.
//but it is controversial. let's see

//Question 17
int main() {
  char arr[] = {"codeio"};
  printf("%d", sizeof(arr));
}
//Output => 7. shocking right?? cuz it also takes '\0' (null character).

//Bonus
int main() {
  char arr[] = {"\tcodeio"};
  printf("%d", sizeof(arr));
}
//Output => 8. including the '\t' character.

//Question 18
int main() {
  char arr[] = "geeksforgeeks";
  char *ptr = arr;

  printf("%s", ptr+8);
}
//Output => geeks. the ptr is an address and we know how pointer arithmetic works here
//based on the pointer type(char). so 8 * 1 + ptr which points to 'g' and from there, it is
//handled as a string by C.

//Bonus
int main() {
  printf("\"Hello%%World\"");
}
//Output => "Hello%World". The Double quotes is Literally there.

//Question 19
int func(int n) {
  if(n%2) {
    return n++;
  } else {
    return func(func(n-1));
  }
}
int main() {
  printf("%d\n", func(11));
  printf("%d\n", func(12));
}
//Output => 11, 11

//Question 20
int main() {
  int a = 1;
  int b = ++a + ++a;
  printf("%d\n",b);
}
//Output => 6. cuz after the ++ on both sides, a becames 3 so... This is Undefined behaviour in C.
//More on Undefined behaviour in Tricks and tips.