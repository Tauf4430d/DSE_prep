import java.util.*;
public class Lecture {

  public static void JobSequencing() {
    int jobsInfo[][] = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};
    class Job {
      int deadline;
      int profit;
      int id; 

      Job(int i, int p, int d) {
        this.deadline = d;
        this.profit = p;
        this.id = i;
      }
    }
    ArrayList<Job> jobs = new ArrayList<>();
    for (int i = 0; i < jobsInfo.length; i++) {
      jobs.add(new Job(i+1, jobsInfo[i][1], jobsInfo[i][0]));
    }
    Collections.sort(jobs, (a,b) -> b.profit-a.profit);//sorting as descending, if ascending a.profit-b.profit
    int time = 0;
    ArrayList<Integer> seq = new ArrayList<>();
    for (int i = 0; i < jobs.size(); i++) {
      if(time < jobs.get(i).deadline) {
        seq.add(jobs.get(i).id);
        time++;
      }
    }
    System.out.println(seq);
  }

  public static void IndianCoins() {
    int[] denomination = {2000, 500, 100, 50, 20, 10, 5, 2, 1};
    int amt  = 590, count = 0;
    for (int i = 0; i < denomination.length; i++) {
      if(denomination[i] <= amt) {
        while (denomination[i] <= amt) {
          count++;
          amt -= denomination[i];
        }
      }
    }
    System.out.println("The Minimum No of coins/notes is : " + count );
  }
  public static void main(String[] args) {
    //IndianCoins();
    // JobSequencing();
    ArrayList<ArrayList<Integer>> arr= new ArrayList<>();
    int job[][] = {{4, 20}, {1, 10}, {1, 40}, {1, 30}};
    for (int i = 0; i < job.length; i++) {
      ArrayList<Integer> a = new ArrayList<>();
      a.add(job[i][0]);
      a.add(job[i][1]);
      arr.add(a);
    }
    System.out.println(arr);
  }
}
