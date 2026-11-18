Star Catcher
A simple Java Swing arcade game. Move the catcher to collect falling stars, avoid bombs, and try to set a new high score.

How to Play
Enter a player name between 2 and 15 characters.
Click Start / Restart.
Use the left and right arrow keys to move the catcher.
Catch stars to earn 10 points each.
Avoid bombs. Each bomb you hit costs one life.
The game ends when you lose all 3 lives.
The game gradually increases object speed as your score grows.

Requirements
Java 11 or later
A graphical environment that can display Java Swing applications
Run the Game
From the project’s root directory, compile the Java files:

javac -d out src/*.java
Then launch the game:

java -cp out Main
If you use an IDE, open the project, mark src as the source folder, and run Main.java.

High Scores
The game saves a new high score to highscores.txt in the directory where you launch it. The file is created automatically when a score beats the saved high score.

Project Structure
StarCatcher/
├── src/
│   ├── Main.java
│   ├── CatchGameFrame.java
│   ├── GamePanel.java
│   ├── FallingObject.java
│   ├── Star.java
│   ├── Bomb.java
│   ├── Movable.java
│   ├── Player.java
│   ├── InvalidPlayerNameException.java
│   └── ScoreStore.java
└── README.md
Concepts Demonstrated
Swing GUI components and layout managers
Multiple classes, inheritance, and method overriding
An interface implemented by multiple classes
Overloaded constructors
A custom exception that is caught and handled
File input and output for high scores
A LinkedList for managing falling objects
A Swing Timer for animation and game updates