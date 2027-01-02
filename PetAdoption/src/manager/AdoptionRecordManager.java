package manager;

import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

import model.*;

public class AdoptionRecordManager {
    
    private final ArrayList<AdoptionRecord> adoptionRecords = new ArrayList<>();

    public AdoptionRecordManager() {
        loadAdoptionRecordsFromFile();
    }

    private void loadAdoptionRecordsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\adoptionRecords.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] adoptionRecordData = line.split("\\|", -1);
                AdoptionRecord adoptionRecord = new AdoptionRecord(
                    adoptionRecordData[0],
                    adoptionRecordData[1],
                    adoptionRecordData[2],
                    adoptionRecordData[3],
                    LocalDate.parse(adoptionRecordData[4])
                );
                adoptionRecords.add(adoptionRecord);
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean saveAdoptionRecordsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\adoptionRecords.txt"))) {

            for (AdoptionRecord adoptionRecord: adoptionRecords) {
                String line = 
                adoptionRecord.getId() + "|"
                + adoptionRecord.getAdopterName() + "|"
                + adoptionRecord.getPetName() + "|"
                + adoptionRecord.getPetType() + "|"
                + adoptionRecord.getDate().toString();

                writer.write(line);
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public boolean addAdoptionRecord(Adopter selectedAdopter, Pet selectedPet, LocalDate date) {
        adoptionRecords.add(new AdoptionRecord(
            generateNewAdoptionRecordId(),
            selectedAdopter.getName(),
            selectedPet.getName(),
            selectedPet.getType(),
            date
        ));

        return saveAdoptionRecordsToFile();
    }

    public boolean removeAdoptionRecord(String id) {
        for (int i = 0; i < adoptionRecords.size(); i++) {

            if (adoptionRecords.get(i).getId().equals(id)) {

                adoptionRecords.remove(i);
                return saveAdoptionRecordsToFile();
            }
        }
        return false;
    }

    public ArrayList<AdoptionRecord> getAdoptionRecords() {
        return adoptionRecords;
    }

    private String generateNewAdoptionRecordId() {
        // initialize variable
        int newId = 1;

        try {
            File file = new File("src\\data\\counter\\adoptionRecord_id_counter.txt");

            // read from counter file
            if (file.exists()) {
                Scanner scanner = new Scanner(file);

                if (scanner.hasNextInt()) {
                    newId = scanner.nextInt();
                }

                scanner.close();
            }

            // increment counter
            FileWriter writer = new FileWriter(file);
            writer.write(String.valueOf(newId + 1));
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
        return String.valueOf(newId);
    }

}
