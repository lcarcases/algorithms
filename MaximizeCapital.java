import java.util.*;

/**
 * Given a set of investment projects with their respective profits,
 * an initial capital and a number of projects to select,  
 * we need to maximize our initial capital.
 * 
 * You are given:

   k: The maximum number of projects you can select.
   W: Your initial capital.

   Two arrays:
       Profits[]: The profit you can earn from each project.
       Capital[]: The minimum required capital to start each project.
       Your goal is to maximize and return your final profit after completing at most k projects.
 */

 /**
  * Note: In the algorithm, we will use two heaps:

        capitalsMinHeap: A Min Heap containing all project capitals. We will use this heap to select the project with the minimum capital requirement.
                         It acts like a bag where we put projects capital that need less capital. 
        profitsMaxHeap:  A Max Heap containing all project profits. We will use this heap to pick of selected project the one with maximum profit.
                         In the max heap, will be putting the profits of selected projects always kepping at the top the one with the maximum profit.
  */

public class MaximizeCapital {

    public void checkTestCases() {
        // Inital capitals
        int[] c = { 0, 1, 2, 1, 7, 2 };
        // Total projects to select
        int[] k = { 1, 2, 3, 3, 2, 4 };
        // Capitals needed for each project
        int[][] capitals = {
            {1, 1, 2},
            {1, 2, 2, 3}, 
            {1, 3, 4, 5, 6}, 
            {1, 2, 3, 4}, 
            {6, 7, 8, 10}, 
            {2, 3, 5, 6, 8, 12}
        };
        // Profits for each project
        int[][] profits = {
            {1, 2, 3},
            {2, 4, 6, 8}, 
            {1, 2, 3, 4, 5}, 
            {1, 3, 5, 7}, 
            {4, 8, 12, 14}, 
            {1, 2, 5, 6, 8, 9}
        };

        for(int i = 0; i < capitals.length; i++) {
           int maxProfit =  maximizeCapital(capitals[i], profits[i], k[i], c[i]);
           System.out.println("For initial capital:" + c[i] + ",total projects to select: "+ k[i] + ", capitals projects: "+ Arrays.toString(capitals[i]) + " and profits: "+ Arrays.toString(profits[i]) + " max returned profits is: " + maxProfit);
        }
    }

    public int maximizeCapital(int[] capitals, int[] profits, int totalProjects, int initiaCapital) {
         int capital = initiaCapital;
         int[] currentProject;
         int currentCapitalProject;
         int posCurrentProject;
         int totalSelectedProjects = 0;
         boolean stillProjectsToSelect=true;
         PriorityQueue<int[]> capitalsMinHeap = new PriorityQueue<int[]>((a, b) -> Integer.compare(a[0], b[0]));
         PriorityQueue<Integer> profitsMaxHeap = new PriorityQueue<Integer>(Collections.reverseOrder());

         // Initialize Capitals in MinHeap
         for(int i = 0; i < capitals.length; i++) {
             // [5,0] - capital=5, index=0. By default, the MinHeap will sort by capital (first element)
             capitalsMinHeap.add(new int[]{capitals[i],i});
         }
         // While MeanHeap is not empty or is empty but still projects to select
         // and remain profits in MaxHeap
         while( !capitalsMinHeap.isEmpty() || (stillProjectsToSelect && !profitsMaxHeap.isEmpty())) {
            if(!capitalsMinHeap.isEmpty()) {
                // Extract next investment that need the lest capital
                currentProject = capitalsMinHeap.poll();
                // Capital needed for current project
                currentCapitalProject = currentProject[0];
                // Position of current project in profits array
                posCurrentProject = currentProject[1];
                // If current accumulated capital is greater than the required
                if(capital >= currentCapitalProject) {
                    // Add current profit project to MaxHeap
                    profitsMaxHeap.add(profits[posCurrentProject]);
                // In case accumulated capital is less than the required
                } else {
                    // If there are still profits in MaxHeap and still projects to select and
                    if(!profitsMaxHeap.isEmpty() && totalSelectedProjects <= totalProjects) {
                        // Update accumulated capital
                        capital += profitsMaxHeap.poll();
                        // Increase total selected projects
                        totalSelectedProjects++;
                        // If my current capital is enough to select the current project
                        if(capital >= currentCapitalProject) {
                            // Add current profit project to MaxHeap
                            profitsMaxHeap.add(profits[posCurrentProject]);
                        }
                    }
                }
            // In case there are no more projects to select
            } else {
                // Update accumulated capital
                capital += profitsMaxHeap.poll();
                // Increase total selected projects
                totalSelectedProjects++;
            }
             // Verifies if there are still projects to select
            stillProjectsToSelect = stillProjectToSelect(totalProjects,totalSelectedProjects);
         }
         
         return capital;
    }

    private boolean stillProjectToSelect(int projectsToSelect,int totalSelectedProjects) {
        return totalSelectedProjects < projectsToSelect;
    }
} 
