//Question 1

#include <stdio.h>
int main() {
  for(int n=7; n!=0; n--) 
    printf("n = %d ", n--);
  getchar();
  return 0;
}
//output => n = 7 n = 5 n = 3 n = 1 n = -1 ......infinity

//Question 2
int main() {
  int i=1;
  do {
    printf("%d \n", i++);
    if(i < 15)
      continue;//if we had break here, the output would be same.
  } while(0);
  return 0;
}
//output => 1

//Question 3
char* getString() {
  char* str = "Test for Strings";
  return str;
}
int main() {
  printf("%s", getString());
  return 0;
}
//Output => Test for Strings

//Question 4
int main() {
  static int i = 5;//cuz it will be stored in memory and doesn't get intialised every time on recursion.
  if(--i){
    main();
    printf("%d", i);
  }
  return 0;
}
//Output => 0 0 0 0 

//Question 5
int main() {
  int x; 
  printf("%d", scanf("%d", &x));
  //if we did
  //printf("%d", scanf("%d %d", &x, &y));
  //it would return 2.
  return 1;
}
//Output => 1; cuz the scanf returns no of values it has taken in. in our case it only one.

//Question 6
int main() {
  int first = 50; 
  int second = 60, third;

  third = first + /*code*/ + second;
  printf("%d /*test*/\n", third);
  return 0;
}
//Output => 110 /*test*/

//Bonus
int main() {
  for(int i=2; i!=0; i/*terst*/--) {//but this wont work => i-/*terst*/- and i+/*terst*/= 2 and i-/*terst*/=2
      printf("%d ",i);
  }
  return 0;
}
//Output => 2 1
int main() {
  for(int i=2; i!=0; i-=/*terst*/2) {
      printf("%d",i);
  }
  return 0;
}
//Output => 2

//Question 7
int main() {
  int i;
  i = 1, 2, 3;//Operator '=' has higher precedence than ','. so it treats as (i=1), 2, 3.
  printf("%d", i);
  return 0;
}
//Output => 1
int main() {
  int i;
  i = (1, 2, 3);//last element of the arr is set.
  printf("%d", i);
  return 0;
}
//Output => 3

//Question 8
void main() {
  int c = 5, n = 1000;
  do {
    n /= c;
  } while(c--);
  printf("%d \n", n);
}
//Output => floating point exception(which is infact an error of division by zero)

//Question 9
#define prod(a, b) a*b

int main() {
  int x=3, y=4;
  
  printf("%d", prod(x+2, y-1));
  return 0;
}
//Output => 10. it takes the values as literally. like x+2*y-1 and applies BODMAS. so 3+2*4-1 => 3+(8)-1 => 10.
//This is only for define statement. the below would give normal behaviour.
int prod1(int a, int b) {
  return a*b;
}
void main() {
  int x = 3, y =4;
  printf("%d", prod1(x+2, y-1));
}
//Output => 15. normal behaviour. values are passed as 5, 3;