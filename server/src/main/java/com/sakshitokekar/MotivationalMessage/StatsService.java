package com.sakshitokekar.MotivationalMessage;

import org.springframework.stereotype.Service;
import java.io.*;

@Service
public class StatsService {

    private final String FILE_NAME = "count.txt";

    public synchronized void increment() {
        try {
            int count = getCount();
            count++;

            FileWriter fw = new FileWriter(FILE_NAME);
            fw.write(String.valueOf(count));
            fw.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public int getCount() {
        try {
            File f = new File(FILE_NAME);
            if (!f.exists()) return 0;

            BufferedReader br = new BufferedReader(new FileReader(f));
            String data = br.readLine();
            br.close();

            return (data == null) ? 0 : Integer.parseInt(data);

        } catch(Exception e) {
            return 0;
        }
    }
}
