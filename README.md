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

**Example:** entering 15 and 15 shows a popup like this (your numbers will depend on the day's forecast):

```
No precipitation expected
Wear a jacket (Feels-Like low of 44.7°F)
```

Temperatures are "feels-like" values, which account for wind and humidity. The app uses West Lafayette, IN as a fixed location (lat 40.42, lon -86.91) for now. User-chosen location was a Schedule (V2.0) item in my HW9 Eisenhower matrix; see the Roadmap below.

## Roadmap

### MVP
- [x] User enters start and end hour in a Swing window
- [x] Pull hourly weather from the Open-Meteo API
- [x] Alert for likely precipitation and big temperature swings
- [x] Recommend an outfit from simple temperature rules
- [x] Input validation for bad or out-of-range hours

### Beyond MVP (Schedule)
- [x] Feels-like temperature for outfit and swing alert (Schedule feature)
- [ ] Let the user set their location instead of a fixed one
- [ ] Asing whether user runs hot or cold typically to influence cutoff temperatures
- [ ] Read their class schedule automatically instead of typing in times
- [ ] Send a morning notification instead of having to run the program

## Tech Stack
- Java (Swing for the GUI)
- Open-Meteo weather API (no API key needed)
- No external libraries and no data storage