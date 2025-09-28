package com.volt.automation.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.Reader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CsvReaderUtil {

    public static Object[][] readCsvForTestMethod(String filePath, String testMethodName) throws Exception {
        List<Object[]> recordsList = new ArrayList<>();

        try (Reader reader = new FileReader(Paths.get(filePath).toFile())) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT
                    .withFirstRecordAsHeader()
                    .parse(reader);

            for (CSVRecord record : records) {
                if (record.get("testMethod").equalsIgnoreCase(testMethodName)) {
                    // Assuming columns pan and mobile
                    String pan = record.get("pan");
                    String mobile = record.get("mobile");
                    recordsList.add(new Object[]{pan, mobile});
                }
            }
        }

        return recordsList.toArray(new Object[0][]);
    }
}
