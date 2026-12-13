/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package u5_2_classrelationships.interfaces;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author aramos2027
 */


// Aini, this is you from like a few days ago.
/*
    it might look ultra super daunting right now, but you have an outline.
    view pdf on google docs
    view the SortPlayers.txt file: 
        - the code is the exact same, but you need to change a fewthings: 
            Player >>> Task (int ranking>>> priority, String name >>> task, int age >>> Complexity)
        - the tasks are preset: you change the "name" in the array to the name of the task
    i love you. it may seem rough right now, but you can do this. 
    you know you can.

    Note: the code wasn't the exact same, but you just needed to add a second ranking for the complexity of the task.
*/

public class U5_2_classRelationshipsInterfaces {

/*
making the list of tasks to complete, giving them a:
   - number (1 to 10, 1 most important), 
   - task name, 
   - complexity (second most important ranking, 1 to 4 difficulty))
*/ 
    public static void main(String[] args) {
        // this list is kind of just for me haha, random order of miscellaneous tasks
        //taskList >>> Task
        List<Task> tasks = new ArrayList<>();
        tasks.add(new Task(2, "Wake up, fold laundry", 1));
        tasks.add(new Task(4, "Finish last page of physics homework", 7));
        tasks.add(new Task(2, "Study the FRQ prompts for AP Government", 10));
        tasks.add(new Task(1, "Record video for the AP Physics extra Credit Project", 3));
        tasks.add(new Task(1, "Send Recorded video to Benji for the project", 2));
        tasks.add(new Task(3, "Complete CompSci Code Testing Assignment", 9));
        tasks.add(new Task(3, "Complete CompSci Method Design Assignment", 9));
        tasks.add(new Task(2, "Make a study guide for the AP Government MCQ exam on Tuesday", 8));
        tasks.add(new Task(3, "work on the physics extra assignment, Fall Review 1", 5));
        tasks.add(new Task(4, "Redo Some CSAwesome assignments if I'm a", 9));
        tasks.add(new Task(5, "Make evidence guide for AP Lit (Hamlet) FRQ 3 for Friday", 9));
        tasks.add(new Task(10, "Email Mr. Caro about the NHS project Idea", 3));
        tasks.add(new Task(6, "Email Prof. Firouzian about final grade: thank him for teaching me this semester but clarify that his email from earlier was including my final grade", 9));

        //Using Comprable interface
        System.out.println("Tasks ordered by priority - #1 being most important, #10 least important");
        Collections.sort(tasks);
        System.out.println("After Sorting:");
        System.out.println("================================");
       
        // for loop:
        // t is a temporary variable for tasks, the for loop will print every task individualy
        // then it goes back to the top of the loop and prints the next task until it reaches the end of the list

        for (Task t : tasks) { // note for myself: for is when you can see ending point. 
                               // while is when you don't know when it will end
            System.out.println(t);
            
        }
    }
}

    class Task implements Comparable<Task> {
        private int priority;
        private String task;
        private int complexity;

        public Task(int priority, String task, int complexity) {
            this.priority = priority;
            this.task = task;
            this.complexity = complexity;
        }

        public int getPriority() {
            return priority;
        }

        public String getTask() {
            return task;
        }

        public int getComplexity() {
            return complexity;
        }

  
        @Override
        public int compareTo(Task otherTask) {
            // Compare by priority first
            int priorityComparison = Integer.compare(this.priority, otherTask.getPriority());
            if (priorityComparison != 0) {
                return priorityComparison;
            }
            // If priorities are the same, compare by complexity
            return Integer.compare(this.complexity, otherTask.getComplexity());
        }

        @Override
        public String toString() {
            return task + " (Priority: " + priority + ", Complexity: " + complexity + ")";
        }
    }
        
    
