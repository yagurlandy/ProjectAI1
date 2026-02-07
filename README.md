# Interpreter Assignment

* Author: Andy Lopez-Martinez
* Class: CS354 Section 002
* Semester: Spring 2026

## Overview

This project implements the lexical analysis phase of an interpreter for a simple programming 
language. The lexer scans an input program string and converts it into a sequence of tokens 
representing identifiers, numbers, operators, and end-of-file. The lexer also handles 
whitespace, ignores comments, and reports illegal characters while continuing execution.

## Reflection

### Part 1: Lexical Analysis

Working on the lexical analysis portion helped solidify my understanding of how a source 
program is broken down into meaningful components before parsing. Implementing the next() 
method and handling different token types such as identifiers, numbers, and operators worked 
well once the control flow was clearly structured. Writing unit tests alongside development 
was especially helpful, since it allowed me to immediately verify that the lexer produced the 
correct sequence of tokens for various inputs.

One of the more challenging parts of this assignment was configuring and running JUnit tests 
correctly, particularly understanding how the testing framework interacts with the project structure. 
Another challenge was ensuring that comments and illegal characters were handled gracefully without 
disrupting tokenization. Overall, I enjoyed seeing how small design decisions in the lexer directly 
affected the correctness of later stages, and while setup issues were occasionally frustrating, 
they reinforced the importance of tooling and testing in software development.

## Results

All required JUnit tests pass successfully. The lexer correctly recognizes identifiers, integers, 
floating-point numbers, operators, and EOF tokens, and it ignores comments as expected. 
More tests were added for verification of multi-token programs, floating-point numbers, and 
comment handling.

### Part 1: Lexical Analysis

## Sources used

NONE OUTSIDE COURSE MATERIAL

----------

## Notes

NONE