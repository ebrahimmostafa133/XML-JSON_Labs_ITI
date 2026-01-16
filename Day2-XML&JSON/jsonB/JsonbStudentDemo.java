package jsonB;

import javax.json.bind.Jsonb;
import javax.json.bind.JsonbBuilder;
import java.util.ArrayList;
import java.util.List;

public class JsonbStudentDemo {
    public static void main(String[] args) {
        
        Jsonb jsonb = JsonbBuilder.create();


        
        Student s1 = new Student("Ahmed", 22, true);

        // Serialize
        String jsonResult = jsonb.toJson(s1);
        System.out.println("Serialized: " + jsonResult);

        // Deserialize
        Student studentBack = jsonb.fromJson(jsonResult, Student.class);
        System.out.println("Deserialized: " + studentBack);

        Student[] studentArray = {
            new Student("Ali", 20, true),
            new Student("Mona", 21, false)
        };

        String arrayJson = jsonb.toJson(studentArray);
        System.out.println("Serialized Array: " + arrayJson);

        Student[] arrayBack = jsonb.fromJson(arrayJson, Student[].class);
        System.out.println("Deserialized Array Count: " + arrayBack.length);


   
        List<Student> studentList = new ArrayList<>();
        studentList.add(new Student("Sara", 19, true));
        studentList.add(new Student("Omar", 23, true));

        String listJson = jsonb.toJson(studentList);
        System.out.println("Serialized List: " + listJson);

        
        List<Student> listBack = jsonb.fromJson(listJson, new ArrayList<Student>().getClass());
        System.out.println("Deserialized List: " + listBack);
    }
}
