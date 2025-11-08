import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MockDatabase {
    HashMap<String, String[]> database = new HashMap<>();
    Path path;
    List<String> dataList;
    String[] dataList1;
    String[] brokenData;

    MockDatabase() {
        path = Paths.get("/home/miguel/Documents/projects/ATM/database.txt");
        try {
            dataList = Files.readAllLines(path);
            dataList1 = dataList.toArray(new String[0]);

            for (int i = 0; i < dataList1.length; i++) {
                brokenData = dataList1[i].split(";");

                for (int j = 0; j < brokenData.length; j++) {
                    database.put(brokenData[0], new String[] { brokenData[1], brokenData[2], brokenData[3] });
                }
            }

        } catch (IOException e) {
            System.out.println("File does not exist");
        }
    }

    void showDatabase() {
        for (Map.Entry<String, String[]> entry : this.database.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
