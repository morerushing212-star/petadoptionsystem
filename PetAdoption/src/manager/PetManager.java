package manager;

import java.io.*;
import java.util.*;

import model.Pet;

public class PetManager {

    private final ArrayList<Pet> pets = new ArrayList<>();
    
    //regex patterns for validation
    private final String PET_NAME_PATTERN = "^\\p{L}+\\.?(?:[ '-]\\p{L}+\\.?)*$";

    public PetManager() {
        loadPetsFromFile();
    }

    private void loadPetsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src\\data\\pets.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String petData[] = line.split("\\|", -1);
                
                String petId = petData[0];
                String petName = petData[1];
                String petAge = petData[2];
                String species = petData[3];
                Double price = Double.parseDouble(petData[4]);
                String petType = petData[5];

                pets.add(new Pet(petId, petName, petAge, species, price, petType));
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean savePetsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src\\data\\pets.txt"))) {
            for (Pet pet: pets) {
                String petId = pet.getPetId();
                String petName = pet.getName();
                String petAge = pet.getAge();
                String species = pet.getSpecies();
                double price = pet.getPrice();
                String petType = pet.getType();

                String line = petId + "|" + petName + "|" + petAge + "|" + species + "|" + price + "|" + petType;
                writer.write(line);
                writer.newLine();
            }   
            // return true if successful 
            return true;        
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public ArrayList<Pet> getPetData() {
        return pets;
    }

    public boolean validatePetName(String petName) {
        return petName.matches(PET_NAME_PATTERN);
    }

    public boolean validatePetAge(String petAge) {
        try {
            double age = Double.parseDouble(petAge.trim());
            if (age % 1 != 0) {
                return false;
            }

            return age > 0;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean validatePetPrice(String petPrice) {
        try {
            double price = Double.parseDouble(petPrice.trim());
            if (price > 100000) {
                return false;
            } 

            return price >= 0;
        
        } catch (NumberFormatException e) {
            return false;
        } 
    }

    private String generateNewPetId() {
        // initialize variable
        int newId = 1;

        try {
            File file = new File("src\\data\\counter\\pet_id_counter.txt");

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

    public void addPet(String petName, String age, String species, String priceString, String type) {
        String petId = generateNewPetId();
        double price = Double.parseDouble(priceString);
        pets.add(new Pet(petId, petName, age, species, price, type));
        savePetsToFile();
    }

    public boolean updatePet(String petId, String petName, String age, String species, String priceString, String type) {

    double price = Double.parseDouble(priceString);

        for (int i = 0; i < pets.size(); i++) {

            Pet pet = pets.get(i);

            if (pet.getPetId().equals(petId)) {

                pets.set(i, new Pet(petId, petName, age, species, price, type));

                return savePetsToFile();
            }
        }

    return false;
    }

    public boolean removePet(String petId) {

        for (int i = 0; i < pets.size(); i++) {

            if (pets.get(i).getPetId().equals(petId)) {

                pets.remove(i);
                return savePetsToFile();

            }
        }

        return false;
    }

}
