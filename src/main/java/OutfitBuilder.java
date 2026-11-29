import java.io.FileReader;
import java.io.IOException;
import java.net.*;
import java.net.http.*;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import java.io.Reader;

public class OutfitBuilder {

    public static void main(String[] args) {
        double[] tempData = getAvgTemp();
        ArrayList<String> outfits = getOutfits(tempData[0]);
        boolean hasHoodie = false;
        IO.println("Outfit Options for " + outfits.get(0) + " weather:");
        for (int i = 1; i < outfits.size(); i++) {
            IO.println(outfits.get(i));
            if (outfits.get(i).equals("hoodies:")) {
                hasHoodie = true;
            }
        }
        if (tempData[1] > 0.0) {
            IO.println("Since it is also raining, add a raincoat to your outfit.");
        }
        if (hasHoodie) {
            IO.println("Hairstyle Recommendation: High Ponytail");
        }
    }

    public static double[] getAvgTemp() {
        double avgTemp = 0.0;
        double[] tempData = new double[2];
        //format: call api, get temperature by hour
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create("https://api.open-meteo.com/v1/forecast?latitude=40.425869&longitude=-86.908066&hourly=temperature_2m,precipitation&models=ncep_gfs_seamless&timezone=auto&forecast_days=1")).GET().build();
        try {
            HttpResponse<String> response = client.send(request, BodyHandlers.ofString());
            //find temperature for current day from 6 am local time to 8 pm (20 pm) local time, store in array
            JsonElement element = JsonParser.parseString(response.body());
            JsonObject object = element.getAsJsonObject();
            JsonObject hourlyObj = object.getAsJsonObject("hourly");
            JsonArray tempArray = hourlyObj.getAsJsonArray("temperature_2m");
            double[] dayTemps = new double[15];
            for (int i = 0; i < 15; i++) {
                dayTemps[i] = tempArray.get(i+6).getAsDouble();
            }
            //get average temperature of the day
            for (int j = 0; j < dayTemps.length; j++) {
                avgTemp += dayTemps[j];
            }
            avgTemp = avgTemp / dayTemps.length;
            tempData[0] = avgTemp;
            //also check whether precipitation exists (if any value in the precipitation array is not 0, then yes)
            JsonArray precip = hourlyObj.getAsJsonArray("precipitation");
            for (int i = 0; i < 24; i++) {
                if (precip.get(i).getAsInt() != 0) {
                    tempData[1] = 1.0;
                } 
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return tempData;
    }

    public static ArrayList<String> getOutfits(double avgTemp) {
        //see which temperature category avgTemp falls into
        ArrayList<String> outfits = new ArrayList<>();
        String tempCategory = "";
        if (avgTemp <= 0.0) {
            tempCategory = "freezing";
        } else if (avgTemp <= 10.0) {
            tempCategory = "cold";
        } else if (avgTemp <= 15.0) {
            tempCategory = "cool";
        } else if (avgTemp <= 20.0) {
            tempCategory = "pleasant";
        } else {
            tempCategory = "warm";
        }
        outfits.add(0, tempCategory);
        // add in 3 random options per array in each JSON object corresponding to temperature category
        try (Reader reader = new FileReader("docs/VihithaClothes.json", StandardCharsets.UTF_8)) {
            JsonElement element = JsonParser.parseReader(reader);
            JsonObject object = element.getAsJsonObject();
            JsonObject tempObj = object.getAsJsonObject(tempCategory);
            Object[] clothingCats = tempObj.keySet().toArray();
            for (int i = 0; i < clothingCats.length; i++) {
                outfits.add(clothingCats[i].toString() + ":");
                JsonArray arr = tempObj.getAsJsonArray(clothingCats[i].toString());
                int randIndex1 = (int) (Math.random() * arr.size());
                int randIndex2 = (int) (Math.random() * arr.size());
                while (randIndex2 == randIndex1) {
                    randIndex2 = (int) (Math.random() * arr.size());
                }
                /*int randIndex3 = (int) (Math.random() * arr.size());
                while (randIndex3 == randIndex2 || randIndex3 == randIndex1) {
                    randIndex3 = (int) (Math.random() * arr.size());
                }*/
                outfits.add(arr.get(randIndex1).getAsString());
                outfits.add(arr.get(randIndex2).getAsString());
                //outfits.add(arr.get(randIndex3).getAsString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return outfits;
    }
}