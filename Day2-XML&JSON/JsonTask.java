import javax.json.*;
import java.io.*;

public class JsonTask {

    public static void main(String[] args) throws IOException {

        FileReader fileReader = new FileReader("task1/library.json");
        JsonReader reader = Json.createReader(fileReader);

        JsonObject root = reader.readObject();

        // ROOT -> catalog
        JsonObject catalog = root.getJsonObject("catalog");

        // Librarian
        JsonObject librarian = catalog.getJsonObject("librarian");
        System.out.println("Librarian Name: " + librarian.getString("name"));
        System.out.println("Librarian Email: " + librarian.getString("email"));

        // Books array
        JsonArray books = catalog.getJsonArray("book");

        System.out.println("\nBooks in catalog:");
        for (int i = 0; i < books.size(); i++) {
            JsonObject book = books.getJsonObject(i);
            System.out.println(
                "- " + book.getString("title") +
                " by " + book.getString("author") +
                " (" + book.getString("publish_date") + ")"
            );
        }

        reader.close();
        fileReader.close();

        // ================= PART 2: Write JSON =================

        JsonObjectBuilder newBook = Json.createObjectBuilder()
                .add("id", "bk200")
                .add("author", "Ebrahim Benzema")
                .add("title", "Advanced Java")
                .add("genre", "Computer")
                .add("price", "60.00")
                .add("publish_date", "2024-01-01")
                .add("description", "Advanced Java concepts.");

        JsonArrayBuilder booksBuilder = Json.createArrayBuilder(books);
        booksBuilder.add(newBook);

        JsonObjectBuilder catalogBuilder = Json.createObjectBuilder()
                .add("book", booksBuilder)
                .add("librarian", librarian);

        JsonObject finalOutput = Json.createObjectBuilder()
                .add("catalog", catalogBuilder)
                .build();

        FileWriter fileWriter = new FileWriter("output.json");
        JsonWriter writer = Json.createWriter(fileWriter);

        writer.writeObject(finalOutput);

        writer.close();
        fileWriter.close();
    }
}
