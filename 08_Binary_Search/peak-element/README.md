# peak-element

Find a peak element (LC 162): an index whose value is greater than both neighbours, with
off-ends treated as negative infinity so a peak always exists. No target comparison — just
read the local slope `a[mid]` vs `a[mid+1]`: uphill means climb right, downhill means the
peak is at mid or to the left.

- Time: O(log n)
- Space: O(1)

## Run

```bash
mvn -q -o compile
java -cp target/classes com.codivora.education.binarysearch.peak.PeakElement
```
