# Assignment 2. Playlist

A simple music app with three classes: Artist, Song and Playlist. Songs count plays and likes.
Playlists keep songs in order and can share them. You can add, remove, move and play songs.

![Class diagram](docs/classes.png)

## Compile and run

    javac -d out src/*.java
    java -cp out Main
    java -cp out LabTests

![Main output](docs/screenshots/main.png)
![Tests](docs/screenshots/tests.png)

## Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**

Artist cannot change, so sharing it is safe. An array can change, so we return a copy
to protect the playlist.

**Why is the link between Playlist and Song an aggregation?**

A playlist does not own songs. A song exists without it and can be in several playlists.

**One bug I met and how I fixed it.**

In remove(), the condition i < count crashed on a full playlist
(ArrayIndexOutOfBoundsException). I changed it to i < count - 1.

## AI use

Claude: code of all classes and tests, diagram draft, README draft, defense preparation.
