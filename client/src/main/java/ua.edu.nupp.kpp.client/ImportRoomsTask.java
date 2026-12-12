package ua.edu.nupp.kpp.client;

import javafx.concurrent.Task;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.logging.Logger;

public class ImportRoomsTask extends Task<Integer> {
    private static final Logger LOG = Logger.getLogger(ImportRoomsTask.class.getName());
    private final Path csvPath;
    private final HttpHotelClient client;

    public ImportRoomsTask(Path csvPath, HttpHotelClient client) {
        this.csvPath = csvPath;
        this.client = client;
    }

    @Override
    protected Integer call() throws Exception {
        updateMessage("Читання CSV-файлу номерів та обладнання...");
        updateProgress(0, 100);

        if (!Files.exists(csvPath)) {
            throw new IllegalArgumentException("Файл не знайдено: " + csvPath.toAbsolutePath());
        }

        List<String> lines = Files.readAllLines(csvPath, StandardCharsets.UTF_8);
        if (lines.size() <= 1) {
            updateMessage("Файл порожній або містить лише заголовок");
            return 0;
        }

        int total = lines.size() - 1;
        int imported = 0;

        for (int i = 1; i < lines.size(); i++) {
            if (isCancelled()) break;

            String line = lines.get(i).trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split(";");
            if (parts.length >= 4) {
                try {
                    Room room = new Room();
                    room.setRoomNumber(parts[0].trim());
                    room.setCategory(parts[1].trim());
                    room.setFloor(Integer.parseInt(parts[2].trim()));
                    room.setEquipment(parts[3].trim());

                    client.addRoom(room);
                    imported++;
                } catch (Exception e) {
                    LOG.warning("Пропущено некоректний рядок CSV '" + line + "': " + e.getMessage());
                }
            } else {
                LOG.warning("Неповний рядок CSV (очікується 4 стовпці): " + line);
            }

            updateProgress(i, total);
            updateMessage("Імпортовано: " + imported + " з " + total);
            Thread.sleep(150);
        }

        updateMessage("Готово. Імпортовано: " + imported);
        return imported;
    }
}