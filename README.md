# Recipe Scaler

A Java command-line program that automatically rescales a recipe based on the desired servings.

## The Problem

When baking or cooking, there could an scarce ingredient that forces people to guess the rest of the recipe. 
There could also be times when a person wants to scale their recipe up or down, though human error can lead those
recipes to failed dishes. 

## How It Works
<img width="1960" height="871" alt=" System Diagram" src="https://github.com/user-attachments/assets/ac20ef8f-5254-4c72-9ce7-c8a0251b736c" />


## Tech Stack

- **Language:** Java.
- **Libraries:** Java's Scanner
- **Development tools:** Git and Bash

## Setup

```bash
git clone https://github.com/AniTn/recipe-scaler
cd recipe-scaler
javac RecipeConverter.java
```

## Usage
```bash
java RecipeConverter
```
Example:

Enter original recipe text split with //:

2 cups flour//1 cup sugar//1/2 tsp salt

Enter Original Serving Size (enter a number):

10

Enter Desired Serving Size (enter a number):

5

--- Rescaled Recipe (Scaled to 0.5) ---
- 1 cups flour
- 1/2 cup sugar
- 1/4 tsp salt

## Roadmap

- [ ] Graphical User Interface

## Video Walkthrough
https://www.youtube.com/watch?v=Rmfsn0wa5wQ


## Author


Annie Tran, https://github.com/AniTn
