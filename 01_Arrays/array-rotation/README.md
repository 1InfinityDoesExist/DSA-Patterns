# array-rotation

Rotate an array right by k in O(1) space with three reversals: reverse the whole array,
reverse the first k, reverse the rest. Includes `k %= n` guard and the same trick applied
to reversing words in a sentence.

- Time: O(n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.rotation.ArrayRotation
```
