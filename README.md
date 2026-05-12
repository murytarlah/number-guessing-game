# Number Guessing Game

A simple Java command-line game where the user tries to guess a randomly generated number.

## What I Learned

Building this project helped me practice:

- **Random Number Generation**: Generating and managing random numbers
- **Java Fundamentals**: Variables, loops, conditionals, and user input handling
- **User Interaction**: Reading user input and providing feedback

## How It Works

The application generates a random number between 1 and 100, then prompts the user to guess the number. It provides feedback indicating whether the guess is too high or too low until the correct number is guessed.

**Example Output:**
```
Welcome to the Number Guessing Game!
I'm thinking of a number between 1 and 100.
You have 5 chances to guess the correct number.
Please select the difficulty level:
1. Easy (10 chances)
2. Medium (5 chances)
3. Hard (3 chances)
Enter your choice: 2
Great! You have selected the Medium difficulty level.
Let's start the game!
Enter your guess: 50
Incorrect! The number is less than 50.
Enter your guess: 25
Incorrect! The number is greater than 25.
Enter your guess: 35
Incorrect! The number is less than 35.
Enter your guess: 30
Congratulations! You guessed the correct number in 4 attempts.
```

## Running the Project

**Prerequisites:**
- Java Runtime Environment (JRE) 11 or above

**Steps:**

1. Clone or download the project files
2. Navigate to the project directory in your terminal
3. Compile: 
```shell
javac -d bin src/*.java
```
4. Run: 
```shell
java -cp bin NumberGuessingGame
```

## Credits

This project is part of [roadmap.sh](https://roadmap.sh) - helping developers practice backend skills.

Here is the link to the project: [Number Guessing Game](https://roadmap.sh/projects/number-guessing-game)

## Let's Connect!🌟

- [LinkedIn](https://www.linkedin.com/in/murytarlah)
- [X](https://x.com/murytarlah)
