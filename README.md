# Weather Outfit Advisor
A tool that makes sure you're dressed for the weather during the hours you'll be outdoors.

> **Grading note:** the MVP version of this project is tagged `mvp` (use that tag to see the code as it was when the MVP was done).

## The problem (AKA the project goal)
I often forget to check the weather before picking clothes, and sometimes it rains later in the day. This program takes the times I'll be outside and today's weather, alerts me if bad weather hits during that window, and recommends an outfit (e.g. "Wear a jacket today" or "T-shirt and shorts").

## How It Works
The user types a start hour and an end hour (and optionally a latitude and longitude). The app checks that the input is valid, requests that day's hourly forecast from the Open-Meteo API, and looks only at the hours the user will be outside. It finds the lowest and highest feels-like temperature and the highest chance of rain in that window, then shows alerts (likely precipitation, big temperature swing) and an outfit based on the coldest hour (with umbrella if high chance of precipitation).

![System diagram](docs/flowchart_v2.png)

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

4. When the window opens, type a start hour and an end hour (0-23) for when you'll be outside. Then, if your location is outside of West Lafayette (which are the prefilled lat and lon values), enter your coordinates in the latitude (-90 to 90) and longitude (-180 to 180), then click Submit.

### Examples

> Note: The outputs vary depending on location and weather conditions on that specific day.

**1. Default location, a single hour.** Start hour `15`, end hour `15`, default coordinates:

```
ALERT: Precipitation likely (99%)
Wear a jacket and bring an umbrella (Feels-Like low of 42.3°F)
```
![Default location example](docs/WL.png)

**2. Another location.** Start hour `9`, end hour `9`, latitude `35.68`, longitude `139.69` (Tokyo, hours in Tokyo time):

```
No precipitation expected
Wear a jacket (Feels-Like low of 38.6°F)
```
![Tokyo example](docs/Tokyo.png)

**3. A long window with a big temperature swing.** Start hour `0`, end hour `23`, default coordinates. On days when the feels-like temperature changes by 15°F or more, you also get a swing alert:

```
ALERT: Precipitation likely (60%)
ALERT: Big Feels-Like temperature swing (36.2°F to 62.3°F), bring an extra layer
Wear a jacket and bring an umbrella (Feels-Like low of 36.2°F)
```
![Swing example](docs/SWING.png)

Temperatures are "feels-like" values, which account for wind and humidity. The latitude and longitude fields default to West Lafayette, IN (lat 40.42, lon -86.91), so you can leave them as they are. To check another place, type its coordinates (for example Tokyo is 35.68 and 139.69), and the hours are read in that location's local time. 

## Roadmap

### MVP
- [x] User enters start and end hour in a Swing window
- [x] Pull hourly weather from the Open-Meteo API
- [x] Alert for likely precipitation and big temperature swings
- [x] Recommend an outfit from simple temperature rules
- [x] Input validation for bad or out-of-range hours

### Beyond MVP (Schedule)
- [x] Feels-like temperature for outfit and swing alert (Schedule feature)
- [x] Let the user set their location instead of a fixed one
- [ ] Asking whether user runs hot or cold to adjust cutoff temperatures
- [ ] Read their class schedule automatically instead of typing in times
- [ ] Send a morning notification instead of having to run the program

## Tech Stack
- Language: Java 
- Libraries: Swing for the GUI, java.net.URL to reach API url, java.util.Scanner to read JSON (No external libraries)
- External tools: Open-Meteo weather API (no API key needed)
- No data storage

## Demo

https://www.youtube.com/watch?v=30CoUJajtMQ

## Notes
- One commit on the `feels-like-temp` branch has a message that doesn't match its contents (a README-style message is on the `Main.java` commit). The code and README content in the repo are correct. The commit message for the README change was accidentally put on the Main.java commit.
- One push was made from my other GitHub account (`ckamjith-afk`) because I forgot to switch my git credentials on a new laptop before committing. All the work in this repo is mine.
