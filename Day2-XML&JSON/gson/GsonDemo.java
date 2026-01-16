package gson;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;

public class GsonDemo {

    public static void main(String[] args) {
        GsonDemo tester = new GsonDemo();
        try {
            Student student = new Student();
            student.setAge(99);
            student.setName("Benzema");

            tester.writeJSON(student);
            Student student1 = tester.readJSON();
            
            System.out.println(student1);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void writeJSON(Student student) throws IOException {

        GsonBuilder builder = new GsonBuilder();
        builder.setPrettyPrinting(); 
        Gson gson = builder.create();

        FileWriter writer = new FileWriter("student.json");
        writer.write(gson.toJson(student)); 
        writer.close();
    }

    private Student readJSON() throws FileNotFoundException {
        GsonBuilder builder = new GsonBuilder();
        Gson gson = builder.create();

        BufferedReader bufferedReader = new BufferedReader(new FileReader("student.json"));
        
        Student student = gson.fromJson(bufferedReader, Student.class);
        return student;
    }
}
