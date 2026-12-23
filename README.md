# Assignment 2 — Playlist

## 1) What the program actually does?
This project includes classes showing a music playlist system. Every `Artist` has their own name, genre and debut year, and every `Song` has a title, artist, duration in seconds, plays and likes. You can play a song, like it (only if it was already played and likes are not higher than plays), check `likeRate()` and format its duration like `m:ss` (or `-:--` if invalid). File named `Playlist.java` stores songs in an array with capacity clamped from `1` to `100`, rejects `null` and duplicates, shifts elements when removing, moves songs up with `moveUp()`, calculates `totalSeconds()`, finds `mostPlayed()` and protects internal array using a defensive copy in `getSongs()`.

## 2) How to compile and run
    javac -d out src/*.java
    java -cp out Main
    java -cp out LabTests

## 3) Screenshots
![Main output](docs/screenshots/main-output.png)
![Tests passing](docs/screenshots/tests-passing.png)
![Class diagram](docs/classes.png)

## 4. My own words
## Why there are no setters for plays, likes, count, or songs?
Setters in Java allow changing private fields directly from outside, and in this program `plays`, `likes`, `count` and the `songs` array have strict rules. Without setters, nobody can set negative plays, make likes higher than plays, or put `null`/duplicates into the playlist array. Values change only through controlled methods like `play()`, `like()`, `add()`, `remove()` and `moveUp()`.

## Why does getSongs() return a defensive copy?
If `getSongs()` returned the original `songs` array, anyone in `Main` or tests could write `copy[0] = null` and break the playlist from outside. By returning a new copied array of length `count`, the internal array inside `Playlist` stays safe.

## Bugs?
While writing `LabTests.java`, there were a couple of typos and syntax errors: extra closing braces `}` at the end of the file, wrong letter case in `isActivein(2000)` instead of `isActiveIn(2000)`, and mixing `int` and `boolean` in `VAQAR.getLikes() && firstLike == 1`. Also, `Main.java` had to be recompiled after clearing `out/` because of an old compiled file without the `main` method.

## AI use
I wrote and structured my code and UML diagram myself. During testing, debugging and putting together the repository, I asked Gemini for help with fixing syntax errors, checking `LabTests.java` and `Main.java`, and double-checking the UML diagram and README requirements.
