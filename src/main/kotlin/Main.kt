fun main() {
    // Test case 1: Normal array
    val arr1 = intArrayOf(5, 2, 8, 1, 9, 3, 7)
    println("Original array: ${arr1.contentToString()}")
    val pivotIndex1 = partition(arr1)
    println("Partitioned array: ${arr1.contentToString()}")
    println("Pivot index: $pivotIndex1")
    println("Pivot value: ${arr1[pivotIndex1]}")
    println()

    // Test case 2: Array with duplicates
    val arr2 = intArrayOf(4, 2, 4, 1, 4, 6)
    println("Original array: ${arr2.contentToString()}")
    val pivotIndex2 = partition(arr2)
    println("Partitioned array: ${arr2.contentToString()}")
    println("Pivot index: $pivotIndex2")
    println("Pivot value: ${arr2[pivotIndex2]}")
    println()

    // Test case 3: Already sorted
    val arr3 = intArrayOf(1, 2, 3, 4, 5)
    println("Original array: ${arr3.contentToString()}")
    val pivotIndex3 = partition(arr3)
    println("Partitioned array: ${arr3.contentToString()}")
    println("Pivot index: $pivotIndex3")
    println("Pivot value: ${arr3[pivotIndex3]}")
    println()

    // Test case 4: Reverse sorted
    val arr4 = intArrayOf(5, 4, 3, 2, 1)
    println("Original array: ${arr4.contentToString()}")
    val pivotIndex4 = partition(arr4)
    println("Partitioned array: ${arr4.contentToString()}")
    println("Pivot index: $pivotIndex4")
    println("Pivot value: ${arr4[pivotIndex4]}")
    println()

    // Test case 5: Single element
    val arr5 = intArrayOf(42)
    println("Original array: ${arr5.contentToString()}")
    val pivotIndex5 = partition(arr5)
    println("Partitioned array: ${arr5.contentToString()}")
    println("Pivot index: $pivotIndex5")
    println()

    // Test case 6: Null array
    val arr6: IntArray? = null
    val pivotIndex6 = partition(arr6)
    println("Null array - Pivot index: $pivotIndex6")
    println()

    // Test case 7: Empty array
    val arr7 = intArrayOf()
    val pivotIndex7 = partition(arr7)
    println("Empty array - Pivot index: $pivotIndex7")
}
