# Soccer Scouting System

## Introduction

**What will the application do?**  
The **Soccer Scouting System** is an application that allows users to organize and keep track of soccer players' statistics. It focuses on key metrics such as **goals, assists, and matches played**, making it simple to evaluate and compare players. The goal of the system is to provide a clear and efficient way to manage player data and identify standout performers.

**Who will use it?**  
The system is designed for **soccer scouts, coaches, and fans** who want to organize and compare different players.

**Why is this project of interest to you?**  
I’m passionate about soccer and want to build a system that tracks players in real life. I'm also a stat nerd who likes to keep track of the stats of players and teams, so I think I'll have fun making this project.

## User Stories

**REQUIRED**
- As a user, I want to be able to add a player to my system (list of players)
- As a user, I want to be able to view a list of all players currently in my system
- As a user, I want to be able to update a player's stats
- As a user, I want to be able to view all stats for a specific player
- As a user, I want to be able to save my list of players (playertracker) to file (if I so choose)
- As a user, I want to be able to load my list of players (playertracker) from file (if I so choose)

**ADDITIONAL**
- As a user, I want to be able to sort players by their positions, goals, assists, and other stats

## Instructions for End User

- You can view the panel that displays the players that have already been added to the player tracker in the middle of the GUI
- You can add a player to the player tracker by pressing "Add Player" button
- You can remove a player from the player tracker by selecting a player and pressing "Remove Player" button
- You can update a player's stats by selecting a player and pressing "Update Player Stats" button
- You can view all the stats of a player by selecting a player and pressing "View Player Stats" button
- You can locate my visual component in the top left corner of the GUI which displays a soccer ball
- You can locate my other visual component by pressing "View Player Stats", which displays an image of a soccer player based on the position of the player
- You can save the state of my player tracker by pressing "Save" button
- You can reload the state of my player tracker by pressing "Load" button

## Phase 4: Task 2

Thu Nov 27 16:56:02 PST 2025  
Added player: Son  
Thu Nov 27 16:56:17 PST 2025  
Added player: Messi  
Thu Nov 27 16:56:29 PST 2025  
Added player: Allison  
Thu Nov 27 16:56:45 PST 2025  
Updated player: [name: Messi, position: Forward, matches: 2, goals: 4, assists: 3, rating: 10.0]  
Thu Nov 27 16:56:55 PST 2025  
Removed player: Allison  
Thu Nov 27 16:57:29 PST 2025  
Updated player: [name: Son, position: Forward, matches: 3, goals: 3, assists: 3, rating: 9.0]  

## Phase 4: Task 3

### Refactoring

If I had more time to work on the project, I would refactor the SoccerScoutingGUI class to improve the cohesion of the program. Currently, the GUI is responsible for multiple tasks like managing the PlayerTracker, saving and loading data, and handling display and user inputs. This violates the Single Responsibility Principle and makes the class harder to maintain.

To improve the design, I would refactor each components in the GUI to a new class, so that each class is responsible for one task. The GUI would then only handle visual components and user inputs. This refactoring would improve readability and make future feature additions easier without increasing the complexity of the GUI class.