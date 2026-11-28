# Weather Outfit Advisor

## Project Goal
I often forget to check the weather before picking clothes, and sometimes it rains later in the day. This program takes the times I'll be outside and today's weather, alerts me if bad weather hits during that window, and recommends an outfit (e.g. "Wear a jacket today" or "T-shirt and shorts").

## MVP Scope
- User enters the start and end time they'll be outdoors
- Pull hourly temperature and weather for the day from a weather API
- Check for rain/snow or big temperature changes during the user's time window
- Recommend an outfit using simple, deterministic rules based on temperature and weather
- Alert the user about inclement weather and show the recommended outfit

## Setup

You need: JDK 17 or newer (tested with JDK 25) and an internet connection. Run it on a computer with a screen, since it opens a window (I'm using swing for GUI).

1. Clone the repo and go into the folder:

```
git clone https://github.com/chinmaykamjith001/The-Outfit-Advisor
cd The-Outfit-Advisor
```

2. Compile (you may see a note about a deprecated API, which is harmless):

```
javac src/Main.java
```

3. Run:

```
java -cp src Main
```

4. When the window opens, type a start hour and an end hour (0-23) for when you'll be outside, then click Submit.

**Example:** entering 9 and 13 shows a popup like this (your numbers will depend on the day's forecast):

```
No precipitation expected
Wear a jacket (low of 38.7°F)
```

The MVP uses West Lafayette, IN as a fixed location (lat 40.42, lon -86.91). Per my HW9 Eisenhower matrix, user-chosen location is a Schedule (V2.0) item; see Future Plans below.

## Future Plans
- Read the class schedule automatically instead of typing in times
- Let the user set their location instead of a fixed one
- Personalize outfits (e.g. user runs hot/cold, list of clothes they own)
- Send a morning notification instead of having to run the program

## Tech Stack
- Java
- Weather API
