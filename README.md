# Java_Game

<b>Project goal:</b>
<br>-The aim of the semester work is to create a 2D game. The user will have to save the dog against robot vacuum cleaners that have gone crazy and want to beat up their owner. The game was created based on the episode of the series "Love, Death and Robots".

<b>Story:</b>
<br>-In the distant future, robots are an integral part of our lives. In one house where the dog "Rudolf" lives, the software of the robots has been compromised and now their main goal is to destroy all life and take over the house. Help Rudolph escape the robots and escape to freedom.

<b>Role:</b>
<br>-player

<b>Features:</b>
<br>-moving the dog
<br>-acceptance of subjects
<br>-opening the door

<b>Technology:</b>
<br>-Java MVC
<br>-Java swing
  

<b>Application structure:</b>

  1. Model
<br>-The model describes all the entities we have in the game. What are their attributes, methods and location.

  2. View
<br>-Describes the appearance of the game window.

  3. Controllers
<br>-Realization of the main functionalities of the game - taking over objects on the map, moving characters, killing robots, etc.

<b>USER MANUAL</b>
<br>Launching the game (JDK 25 and Maven): `mvn package`, then `java -jar target/PJV-Game-1.0-SNAPSHOT.jar`
<br>Keys: arrows move, E uses the item in hand, 1 takes the weapon, 2 takes the key, R writes `save_game.txt`.

<br>Help the dog escape from the robots and run away from home. For this you need the key to the door that hides the robots. You have to kill all the robots to find the key. You do this with an ax and a banana, which restores your health units.

<br>-Use the arrows on the keyboard to change the position of the dog.
<br>-There are several robots on the map that will try to kill you. Avoid colliding with robots until you find and collect the ax on the map.
<br>-If you already have an ax - attack the robots (just approach them and press the E key on the keyboard until the robot dies and disappears from the map)
<br>-In the game menu (located at the top) you will find information about the map and your health. If your health drops, find fruits on the map that will restore health units.
<br>-The moment you kill all the robots - a key will appear on the map.
<br>-Open the door with the key and run out.

