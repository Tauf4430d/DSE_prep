import java.util.*;
class ActivitySelection {
  public static void main(String[] args) {
    int startTime[] = {1, 3, 0, 5, 8, 5};
    int endTime[] = {2, 4, 6, 7, 9, 9};

    //what if the endTime is not sorted

    int arr[][] = new int[startTime.length][3]; //0 col ->idx, 1 col -> startTime, 2 col -> endTime
    for (int i = 0; i < endTime.length; i++) {
      arr[i][0] = i;
      arr[i][1] = startTime[i];
      arr[i][2] = endTime[i];
    }
    //apply the same shit but with the above 2d shit.(I didn't implement it on the below, it's already looking like a mess   )
    
    Arrays.sort(arr, Comparator.comparingDouble(o -> o[2])); // to sort based on the 2nd col. ie endTime.

    //1st activity is chosen, as it would have the smallest time(cuz it's first one right??) assuming it's sorted based on the endtime.
    int maxAct = 1;//first activity
    ArrayList<Integer> ans = new ArrayList<>();
    ans.add(0); //first activity
    int lastEnd = endTime[0];//was not there b4 mistake.

    //mistake: on the loop i used endTime[i-1] directly which was a mistake, cuz what if the next activity is not
    //chosen and the last end would be the end of previous two steps back(ie i-2) and not the previous one(i.e i-1)
    //so needed to save it(make a variable )

    for (int i = 1; i < endTime.length; i++) {
      if(startTime[i] >= lastEnd /*endTime[i-1]*/) {
        maxAct++;//activity selected.
        ans.add(i);
        lastEnd = endTime[i];//was not there b4 mistake.
      }
    }
    System.out.print(maxAct + " activites are selected : ");
    for (int i = 0; i < ans.size(); i++) {
      System.out.print("A"+ans.get(i)+ " ");
    }
    System.out.println();
  }
}