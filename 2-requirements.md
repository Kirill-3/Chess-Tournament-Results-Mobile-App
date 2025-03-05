**Mobile Development 2024/25 Portfolio**
# Requirements

Student ID: `23024404`

# Functional Requirements

1. The app should contain a home page.
2. The home page should display a list of ongoing high-level tournaments.
3. The home page should display a list of previous high-level tournaments.
4. The home page should allow selection of a specific tournament e.g. clicking on a tournament name.

5. The user should be able to view the results of every game for every round of the tournament.
6. The name of the tournament should be displayed.
7. Each result should display the name of the players.
8. Each result should display both player's current rating.
9. Each result should display the result of the match in a 1/0.5/0 (win/draw/loss) format.
10. A leaderboard containing each particpant's name, their standing, and their score should be displayed.

11. The user should be able to view a player's profile when clicking on their name on any page.
12. The user should be able to view the profile of each player that is currently participating in a tournament.
13. The user should be able to view the profile of each player that has participated in a previous tournament.
14. A player's profile page should display their name.
15. A player's profile page should display their FIDE rating.
16. A player's profile page should display their nationality.
17. A player's profile page should display a profile picture (if one exists).
18. A player's profile should display the results of their last 5 matches in a win/loss/draw format.

19. All pages should contain a navigation bar/navigation elements.



# Non-Functional Requirements

1. Scalability - The app should be able to handle an increasing number of tournaments and player profiles over time. About 10-15 major global tournaments occur each year, with 8-20 players each, so we probably want the app to be able to handle as many as 30 tournaments and a couple of hundred player profiles.

2. Reliability - Tournament results and player information should be updated in as close to real-time as possible - within 15 seconds of availability from the API.

3. Compatability - The app should support various screen sizes (i.e. Android phones and tablets).

4. Compatability - The app should be supported on older Android devices - running at least Android 12.0. 

5. Maintainability - The codebase should be modular and well-documented with inline comments or KDocs where appropriate.

6. Usability - User Interface should be easy to navigate - perhaps follow Google's Material Design guidelines.

7. Security - Secure API communications to protect user data such as IP addresses - using HTTPS with encryption (TLS 1.2/1.3).

8. Usability - Dark mode support can increase the user experience by reducing eye strain, improving battery life and can help the content to stand out.

9. Usability/User Experience - The home page should only display previous high-level tournaments from a reasonable period (e.g. from the start of 2025)



# Optional Functional Requirements (If there is sufficient time)

1. The app could allow users to replay games on a chessboard where the moves are displayed in sequence as they happend in the game.
    a. External library needed (Chessboard.js)?

2. Users should be able to track ongoing games - the app should send a notification when a tracked game concludes, with the notification informing the user of the result.
    a. Users should be able to customise notification preferences e.g. through a settings page.
    b. Use of WebSockets required?

3. Users should be able to search and filter for players (e.g. by name, country, and title) 

4. Users should be able to search and filter for tournaments (e.g. by time format, year, and location)


<!-- 

An excellent list. I really appreciate the level of organisation here – made it easy for me to parse. I can imagine how this is going to look should it be implemented, and I think if you gave it someone else to implement you'd get something pretty close back.

The 'tagging' of your NF requirements is good. I wonder if you could be even more specific here for some of them. In terms of scalability, what is going to be a good rule of thumb here? It's not going to need to scale to millions, right? What's the kind of limit you imagine, and where are the bottlenecks going to be? Otherwise I think your NF requirements are really well specified.

Nice to see documented code. We can look at some scholarship marks for this, but note that it's not a requirement for the project to document code.

Can you be clear that the optional ones are functional requirements please (at least I'd say they were)?

In some places I think there is scope to further refine the separation between functional and non-functional could enforced a little more. For instance, I agree that displaying alist of previous tournaments if definitely a functional requirement, but I'd probably argue that the period that this shows is really a non-functional requirement (it could be a date, it could be a number, it's more about user experience than a particular functional demand). This can sometimes be arguable – is dark mode a functional or non-functional requirement? Personally I'd argue that it's the latter in that it has no influence on the core functions of the app. But I can see how it could be arguable!

Happy building!

-->