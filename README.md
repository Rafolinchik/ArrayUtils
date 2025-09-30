# ArrayUtils

Small utility library for int arrays: `indexOf`, `count`, `reverse`.

## How to Run (demo)
```bash
javac -d out src/org/example/ArrayUtils.java src/org/example/ArrayUtilsDemo.java
java -cp out org.example.ArrayUtilsDemo
```

## Acceptance
```text
indexOf({3,1,4,1,5}, 4) == 2
count({3,1,4,1,5}, 1) == 2
reverse({3,1,4,1,5}) → {5,1,4,1,3}
null/empty → no crash (returns input for reverse, -1/0 for others)
```

## Notes
- In-place reverse with two pointers
- Null/empty handled safely
