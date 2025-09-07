package TradeMeAPIs.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class TestDataReader {

    private static final String TEST_DATA_PATH = "src/main/resources/test-data/";

    public static String readJsonAsString(String fileName) throws IOException {
        String fullPath = TEST_DATA_PATH + fileName;
        return new String(Files.readAllBytes(Paths.get(fullPath)));
    }
}
