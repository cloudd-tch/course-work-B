import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static HashMap<String, HashSet<String>> prereqs = new HashMap<>();
    static HashMap<String, HashSet<String>> completed = new HashMap<>();

    //add course (2)
    static void addCourse(String course) {
        prereqs.putIfAbsent(course, new HashSet<>());
    }

    //add prereq (3)
    static void addPrereq(String course, String prereq) {
        if(course.equals(prereq)) {
            System.out.println("A course cannot be its own prerequisite");
            return;
        }
        addCourse(course);
        prereqs.putIfAbsent(prereq, new HashSet<>());
        prereqs.get(course).add(prereq);
        System.out.println("Added prereq: " + prereq + " -> " + course);
    }

    //prereqs (4)
    static void Prereq(String course) {
        if(prereqs.containsKey(course)) {
            System.out.println("Prereqs for " + course + " : " + prereqs.get(course));
        } else {
            System.out.println("Course not found");
        }
    }

    //complete (5)
    static void complete(String student, String course) {
        completed.putIfAbsent(student, new HashSet<>());
        completed.get(student).add(course);
        System.out.println(student + " completed " + course);
    }

    //done (6)
    static void done(String student) {
        if(completed.containsKey(student)) {
            System.out.println(student + "' completed courses: " +  completed.get(student));
        }
        else {
            System.out.println("No record");
        }
    }

    //can take (7)
    static void canTake(String student, String course) {
        if(!prereqs.containsKey(course) || prereqs.get(course).isEmpty()) {
            System.out.println("YES");
            return;
        }
        HashSet<String> coursePrereqs = prereqs.get(course);
        HashSet<String> studentDone = completed.getOrDefault(student, new HashSet<>());
        if(studentDone.containsAll(coursePrereqs)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    //allow letters, digits, _ only
    public static void validateAndExecute(String[] parts) {
        for(String word: parts) {
            if(word == null || !word.matches("^[a-zA-z0-9]+$")) {
                System.out.println("Invalid input: " + word + " contains illegal characters.");
                return;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, String> commands = new HashMap<>();
        commands.put("HELP", " --to print all available commands;");
        commands.put("ADD_COURSE", " --to create missing a course;");
        commands.put("ADD_PREREQ", " --to create missing a prereq for a course;");
        commands.put("PREREQS", " --to print all available prerequisites;");
        commands.put("COMPLETE", " --to mark the course as completed for the student;");
        commands.put("DONE", " --to print all the student's completed courses;");
        commands.put("CAN_TAKE", " --to check if the student can take the course;");
        commands.put("EXIT", " --to exit the program;");
        boolean exit = false;
        while(!exit) {
            System.out.println(">> ");
            String input = sc.nextLine().trim();
            if(input.isEmpty()) continue;
            String[] parts = input.split(" ");
            validateAndExecute(parts);
            String command = parts[0].toUpperCase();
            switch (command) {
                //help (1)
                case "HELP":
                    for(String s : commands.keySet()) {
                        System.out.println(s + commands.get(s));
                    }
                    break;
                case "ADD_COURSE":
                    if(parts.length < 2) {
                        System.out.println("Invalid input: type the command and course(s)-");
                    } else {
                        for(int i = 1; i < parts.length; i++) {
                            addCourse(parts[i]);
                        }
                    }
                    break;
                case "ADD_PREREQ":
                    if(parts.length < 3) {
                        System.out.println("Invalid input: type the command, the course and the prerequisite(s) you want to add-");
                    } else {
                        for(int i = 2; i < parts.length; i++) {
                            addPrereq(parts[1], parts[i]);
                        }
                    }
                    break;
                case "PREREQ":
                    if(parts.length < 2) {
                        System.out.println("Invalid input: type the command and the course(s)-");
                    } else {
                        for(int i = 1; i < parts.length; i++) {
                            Prereq(parts[i]);
                        }
                    }
                    break;
                case "CAN_TAKE":
                    if(parts.length < 3) {
                        System.out.println("Invalid input: type the command, the student's name and the course(s)-");
                    } else {
                        for(int i = 2; i < parts.length; i++) {
                            canTake(parts[1], parts[i]);
                        }
                    }
                    break;
                case "COMPLETE":
                    if(parts.length < 3) {
                        System.out.println("Invalid input: type the command, the student's name and the course(s)-");
                    } else {
                        for(int i = 2; i < parts.length; i++) {
                            complete(parts[1], parts[i]);
                        }
                    }
                    break;
                case "DONE":
                    if(parts.length < 2) {
                        System.out.println("Invalid input: type the command and the student's name-");
                    } else {
                        for(int i = 1; i < parts.length; i++) {
                            done(parts[i]);
                        }
                    }
                    break;
                //exit (8)
                case "EXIT":
                    System.out.println("Exiting...");
                    System.out.println("Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid input");
                    System.out.println("Type HELP to see the list of available commands-");
            }
        }
    }
}