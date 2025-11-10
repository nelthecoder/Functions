package com.epam.rd.autotasks;


class FunctionsTask1 {
    /**
     * Determines if the given array is sorted according to the specified order.
     * If the array or order is null, or the array is empty, an IllegalArgumentException is thrown.
     *
     * @param array the array of integers to check
     * @param order the order in which to check if the array is sorted (ASC or DESC)
     * @return true if the array is sorted according to the specified order, false otherwise
     * @throws IllegalArgumentException if the array or order is null, or the array is empty
     */
    public static boolean isSorted(int[] array, SortOrder order) {
        if (array == null || order == null || array.length == 0) {
            throw new IllegalArgumentException();
        }
        if (array.length == 1) {
            return true;
        }
        switch (order) {
            case ASC:
                for (int i = 1; i < array.length; i++) {
                    if (array[i] < array[i - 1]) {
                        return false;
                    }
                }
                break;
            case DESC:
                for (int i = 1; i < array.length; i++) {
                    if (array[i] > array[i - 1]) {
                        return false;
                    }
                }
                break;
            default:
                throw new IllegalArgumentException();
        }
        return true;
    }




}
