# Pattern Generator

A simple menu-driven Java program that prints different star and number
patterns in the console.

## Features

The program supports four patterns:

1.  **Right Triangle** -- prints a left-aligned triangle of stars.
2.  **Pyramid** -- prints a centered pyramid of stars.
3.  **Inverted Pyramid** -- prints an upside-down centered pyramid of
    stars.
4.  **Number Pyramid** -- prints rows of increasing numbers.

The program also: - Uses a menu so the user can choose a pattern. -
Accepts a row count from 1 to 20. - Checks for invalid menu choices and
row counts. - Exits when the user selects option `5`.

## Requirements

-   Java Development Kit (JDK) installed.
-   A terminal or command prompt.

## How to Run

1.  Save the source code as `PatternGenerator.java`.

2.  Open a terminal in the folder containing the file.

3.  Compile the program:

    ``` bash
    javac PatternGenerator.java
    ```

4.  Run the program:

    ``` bash
    java PatternGenerator
    ```

## How to Use

1.  Choose a pattern by entering a number from `1` to `4`.
2.  Enter the number of rows (between `1` and `20`).
3.  The selected pattern will be printed.
4.  Choose another pattern or enter `5` to exit.

## Menu Options

  Option   Pattern
  -------- ------------------
  1        Right Triangle
  2        Pyramid
  3        Inverted Pyramid
  4        Number Pyramid
  5        Exit

## Example

For a row count of `4`, the **Pyramid** pattern is:

``` text
   *
  ***
 *****
*******
```

For a row count of `4`, the **Number Pyramid** pattern is:

``` text
   1
  1 2
 1 2 3
1 2 3 4
```

## Source File

-   `PatternGenerator.java`

## Author

Add your name here.
