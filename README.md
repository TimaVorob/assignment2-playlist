PROJECT: PLAYLIST

PROJECT OVERVIEW
Description:
-The assignment consists of Java object-oriented program implementation, unit testing, a UML class diagram, a report on the project, and an upload to a public GitHub repository.

Purpose:
-The Playlist project has a purpose of assessing the skill of encapsulating data with private fields, using final fields for immutability, modeling object relationships (association and aggregation), and managing fixed-size arrays without dynamic collections.

Functionality summary:
-The program models a music app core using immutable Artist objects, Song objects that belong to one artist and track plays and likes, and Playlist objects that keep songs in a fixed order. The same Song object can be shared across multiple playlists at once, so plays and likes stay synchronized everywhere it appears. Main.java demonstrates reports, shared song behavior, reordering, removal, and defensive copying, while LabTests.java runs 12 automated checks.

UML Class Diagram:
![classes](docs/screenshots/classes.png)

Environment and program structure

-Development environment used is standard Java SE (JDK 17 or newer) compiled manually from the command line using "javac" and executed with "java". No package declarations, external libraries, or dynamic collections (such as ArrayList) were used.

-Program structure is divided into five source files inside the "src" folder:
"Artist.java" -> models an immutable artist with name, genre, and debut year.
"Song.java" -> models a track belonging to one Artist, validating duration and tracking plays and likes.
"Playlist.java" -> manages a fixed-size array of Song references with ordering, lookup, removal, and reporting.
"Main.java" -> serves as the entry point demonstrating artists, songs, invalid inputs, shared songs across playlists, moveUp, remove, mostPlayed, and defensive copying.
"LabTests.java" -> serves as a standalone verification suite with 12 normal, boundary, invalid, and copy checks.

Instructions to Compile and Run

Environment configuration:
-Language: Java (JDK 17+)
-Source folder: src/
-Compiled output folder: out/

How to compile and run:
1-Open a terminal in the root directory of the repository.
2-Compile all source files into the "out" directory:
javac -d out src/*.java
3-Run the main demonstration program:
java -cp out Main
4-Run the automated test suite:
java -cp out LabTests

SCREENSHOTS
![Main1](docs/screenshots/Main1.png)
![Main2](docs/screenshots/Main1.png)
![LabTests](docs/screenshots/Tests.png)

Design Questions and Bug Fix

Why may getArtist() return the object itself, while getSongs() must return a new array?
-Artist is completely immutable: all of its fields (name, genre, debutYear) are private and final, and there are no setters. Returning the Artist reference directly is safe because outside code cannot change the artist's internal state.
-In contrast, a Java array is mutable even if the field "songs" is marked final—the final keyword only prevents reassigning the array variable, not overwriting its elements. If getSongs() returned the internal array directly, external code could do something like "copy[0] = null" and corrupt the playlist. Returning a new array copy protects the playlist's internal structure while still referencing the same Song objects.

Why is the link between Playlist and Song an aggregation?
-Aggregation represents a "has-a" relationship where the contained objects can exist independently of the container. A Song is created outside the Playlist, can be added to multiple playlists at the same time (such as s3 being in both Morning and Evening), and continues to exist even if it is removed from a playlist or the playlist is no longer used.

AI Usage Disclosure

-AI tool used: Gemini.
-What it was used for: Reviewing assignment requirements against the finished Java files.
-Parts of the code assisted: None.

Reflection:

I learned how encapsulation and immutability work together in Java, especially the difference between protecting a single immutable object reference versus returning a defensive copy of a mutable array. Working with fixed-size arrays in Playlist also gave good practice with shifting elements on remove(), swapping elements safely in moveUp(), and checking duplicates using "==" so the exact same Song instance cannot be added twice.