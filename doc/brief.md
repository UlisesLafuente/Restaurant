Exercise 1 — HashSet without exact duplicates

Create a class called Restaurant with two attributes: nom (String) and puntuació (int). Implements the necessary methods ( equals() and hashCode()) so that objects cannot be entered Restaurant with the same name and same score within a HashSet.

Important

There may be restaurants with the same name if the score is different, but there can be no exact duplicates (same name and same score).

Exercise 2 — Multiple ordering

From the class Restaurant of the previous program, implements the necessary functionality so that objects can be ordered alphabetically by name and, if they match, by punctuation in descending order.

You can do this by implementing the interface Comparableor through a Comparator, as you consider more appropriate.

Example of order:


nom: Restaurant A, puntuació: 9  
nom: Restaurant A, puntuació: 7  
nom: Restaurant B, puntuació: 8  
