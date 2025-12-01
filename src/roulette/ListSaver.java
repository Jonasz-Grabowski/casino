package roulette;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class ListSaver {
    public ListSaver(List<List<Long>> list) throws IOException {
        ExecutorService executorService = Executors.newFixedThreadPool(list.size());
        int i = 1;
        for (var playerMoney : list) {
            executorService.submit(createTask(playerMoney, i));
            i++;
        }
        executorService.shutdown();
    }

    private Runnable createTask(List<Long> list, int i) {
        return () -> {
            try {
                BufferedWriter writer = new BufferedWriter(new FileWriter("output" + i + ".txt"));
                writer.write("Gracz " + i + ":\n");
                for (var value : list) {
                    writer.write(value + "\n");
                }
                writer.newLine();
                writer.newLine();
                writer.flush();
                writer.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        };
    }
}
