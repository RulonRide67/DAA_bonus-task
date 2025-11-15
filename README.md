# KMP String Matching Algorithm

Implementation of the Knuth-Morris-Pratt (KMP) string matching algorithm in Java.

## Overview

The KMP algorithm efficiently searches for pattern occurrences in a text string using a preprocessing step that builds an LPS (Longest Proper Prefix which is also Suffix) array.

## Time Complexity

- Preprocessing: O(m) where m = pattern length
- Search: O(n) where n = text length
- **Total: O(n + m)** - Linear time complexity

## Space Complexity

- O(m) for LPS array
- O(k) for storing matches where k = number of matches

## Project Structure
```
String_algorithm/
├── src/
│   ├── main/
│   │   ├── java/org/example/
│   │   │   ├── KMP.java          # KMP algorithm implementation
│   │   │   └── Main.java         # Main runner
│   │   └── resources/
│   │       ├── input.json        # Test cases
│   │       └── output.json       # Results and metrics
│   └── test/
│       └── java/org/example/
│           └── KMPTest.java      # Unit tests
├── pom.xml
└── README.md
```

## How to Run

### Prerequisites
- Java 11 or higher
- Maven

### Compile
```bash
mvn clean compile
```

### Run
```bash
mvn exec:java -Dexec.mainClass="org.example.Main"
```

### Run Tests
```bash
mvn test
```

## Input Format

The `input.json` file contains test cases:
```json
{
  "tests": [
    {
      "name": "Test Name",
      "text": "text to search in",
      "pattern": "pattern to find"
    }
  ]
}
```

## Output Format

The `output.json` contains results and metrics:
- Text and pattern lengths
- Number of matches and positions
- Execution times (preprocessing, search, total)
- Number of comparisons
- LPS array

## Algorithm Explanation

### LPS Array
The LPS array stores the length of the longest proper prefix which is also a suffix for each position in the pattern.

### Search Process
1. Build LPS array (preprocessing)
2. Use LPS array to skip unnecessary comparisons during search
3. Never backtrack in the text string

## Test Cases

The project includes three test cases:
- **Short String**: Simple pattern matching demonstration
- **Medium String**: Multiple occurrences in natural text
- **Long String**: Performance testing with realistic content

## Key Features

- Efficient linear time complexity O(n+m)
- No backtracking in text
- Detailed performance metrics collection
- Comprehensive unit tests

## Author

[Your Name]

## License

MIT License