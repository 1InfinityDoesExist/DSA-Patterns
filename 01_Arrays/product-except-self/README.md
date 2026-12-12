# product-except-self

For each index, the product of every other element — without division and without a zero
special-case. A prefix pass fills each slot with the product to its left, then a suffix
sweep multiplies in the product to its right.

- Time: O(n)
- Space: O(1) extra (the output array does not count)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.arrays.product.ProductExceptSelf
```
