/**
 * Partitions an array using the first element as the pivot.
 *
 * All values smaller than the pivot will precede it in the array,
 * and all values larger than or equal to the pivot will follow it.
 *
 * @param value the array to partition (nullable)
 * @return the index of the pivot value after partitioning, or -1 if array is null or empty
 */
fun partition(value: IntArray?): Int {
    // Return -1 if array is null or empty
    if (value == null || value.isEmpty()) {
        return -1
    }

    // If array has only one element, it's already partitioned
    if (value.size == 1) {
        return 0
    }

    val pivot = value[0]
    var left = 1
    var right = value.size - 1

    // Partition the array
    while (left <= right) {
        // Find element from left that should be on right (>= pivot)
        while (left <= right && value[left] < pivot) {
            left++
        }

        // Find element from right that should be on left (< pivot)
        while (left <= right && value[right] >= pivot) {
            right--
        }

        // Swap if we found elements to swap
        if (left < right) {
            val temp = value[left]
            value[left] = value[right]
            value[right] = temp
            left++
            right--
        }
    }

    // Place pivot in its final position
    // right is now pointing to the last element that is < pivot
    value[0] = value[right]
    value[right] = pivot

    return right
}
