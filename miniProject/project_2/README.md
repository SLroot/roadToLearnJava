# Java Strings: Project

---

# Project: Text Analyzer (Console)

A menu-driven program that reads a text from the user and runs several analyses on it. Use only Strings, loops, conditionals and `ArrayList`.

## Step 1: Menu and input

Show the menu below using a `while` loop and `Scanner`. Option 1 reads a sentence or text and stores it in a `static String text` variable. Until a text has been entered, every other option should print "enter a text first".

```
1) Enter new text
2) Basic counts
3) Reverse & palindrome check
4) Capitalize each word
5) Word frequency
6) Find & replace
0) Exit
```

## Step 2: Counts

Count the characters (with and without spaces), the words (using `split`), the vowels, and the uppercase letters.

## Step 3: Reverse and palindrome

Print the text reversed. Then check whether it is a palindrome, ignoring case and spaces.

## Step 4: Capitalize

Capitalize the first letter of every word: `hello big world` becomes `Hello Big World`.

## Step 5: Word frequency

How many times does each unique word appear? Use two parallel `ArrayList`s (`words` and `counts`), without `HashMap`, which you have not learned yet. Then print the most frequent word.

## Step 6: Find and replace

Read a word and report how many times it appears and at which indexes (use `indexOf` inside a loop). Then replace it with another word and print the new text.

## Step 7 (Challenge, no solution)

- Encrypt and decrypt the text with a Caesar cipher (shift of 3).
- Find the longest word in the text.

