void main() {
    System.out.println("Please provide the student names and then q to quit");
    //Scanner used to get input
    final Scanner INPUT = new Scanner(System.in);
    //Basically a python dict
    HashMap<String,Character> students = new HashMap<>();
    while (true) {
        System.out.print("> ");
        String name = INPUT.nextLine();
        if (name.equals("q")){
            if (students.isEmpty()){
                System.out.println("No students were provided");
                System.exit(1);
            }
            break;
        }
        //Default N
        students.put(name,'N');
    }
    while (true){
        System.out.print("[check] sign ins, [sign] in, or [q]uit:");
        String command = INPUT.nextLine();
        switch (command){
            case "check":
                for(Map.Entry<String, Character> student : students.entrySet()){
                    System.out.println(student.getKey() + " : " + student.getValue());
                }
                break;
            case "sign":
                System.out.print("> ");
                String name = INPUT.nextLine();
                if(students.containsKey(name)){
                    students.put(name,'Y');
                } else {
                    System.out.println("Student Not Found");
                }
                break;
            case "q":
                System.exit(1);
        }
    }
}
