# weather-outfit-builder
WeatherFit: Outfit Receommendations based on the weather for the day!

The Problem: Every morning, I spend way too long figuring out what to wear based on the weather outside, because 1. I'm indecisive, and 2. Midwest weather is ever-changing, especially in the fall and spring. I'd like to solve this problem and automate this task to save time in the mornings.

How it Works: I'm going to build a Java program to pull weather data from the OpenMateo weather API and output an outfit idea based on what's in my closet. The program will pick out a top, a bottom, and shoes, and depending on if the weather calls for it, a hat, a coat, etc. The program will be customized to myself, so the weather I feel cold/warm in. Since most of my clothes are solid basics, matching won't be too much of a concern either. 
![alt text](image.png)

Tech Stack: Java, JSON, GSON Library, OpenMateo API

Cloning Instructions:
1. Click the green '<> Code' Button and copy the URL of the repository. 
2. In your IDE's terminal, or your device's terminal, CD to your directory of choice, and type 'git clone ' and then paste in the URL. 
3. CD into the weather-outfit-builder folder.
4. Ensure your device has JDK Version 11 or higher for the API call to work.
5. Run these commands in your IDE/Device terminal to run the program:
    javac -cp lib/gson-2.15.0.jar src/main/java/OutfitBuilder.java
    On MacOS/LINUX: java -cp lib/gson-2.15.0.jar:src/main/java OutfitBuilder
    On Windows: java -cp "lib/gson-2.15.0.jar;src/main/java" OutfitBuilder

Your Output should look something like this after (will change depending on current weather): 

Outfit Options for cold weather:
jackets:
32 heat jeacket
old navy black jacket
prana checkered jacket
hoodies:
yellow amazon hoodie
red amazon hoodie
aeropostale teal hoodie
tops:
white square-neck long sleeve
brown thumb-hole long sleeve
purple crew-neck long sleeve
jeans:
uniqlo blue jeans
ross light blue jeans
ross dark blue jeans
Since it is also raining, add a raincoat to your outfit.
Hairstyle Recommendation: High Ponytail

Roadmap: 
-[x] Add in my clothes in a JSON file
-[x] Write code for API call to OpenMateo for West Lafayette, Indiana
-[x] Get average daytime temperature (6 am to 8 pm) for current day
-[x] Match that temperature with a temperature category in the JSON
-[x] Pick out 3 random, unique options for clothes within each category
-[x] Output to user
-[] GUI for this app
-[] Add in functionality for this to work anywhere by using a geographic location API call as well to determine user location

Demo: 
https://youtu.be/4f6EepBNWVA
