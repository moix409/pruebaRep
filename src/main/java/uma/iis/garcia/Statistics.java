package uma.iis.garcia;

import org.apache.commons.math3.stat.StatUtils;

import java.util.List;


public class Statistics {
  /**
   * This method find the maximun value for the array of numbers
   * @param arrayOfNumbers The array that have all the numbers to check
   * @return The biggest number of the array
   * @throws if the array is empty return "Array must not be empty"
   */
  public double maximumValue(double[] arrayOfNumbers) {
    if (arrayOfNumbers.length == 0) {
      throw new IllegalArgumentException("Array must not be empty");
    }
    double max = arrayOfNumbers[0];
    for (int i = 1; i < arrayOfNumbers.length; i++) {
      if (arrayOfNumbers[i] > max) {
        max = arrayOfNumbers[i];
      }
    }
    return max;
  }

  /**
   * This method find the minimun value for array of numbers
   * @param arrayOfNumbers The array that have all the numbers to check
   * @return The smallest number of the array
   * @throws if the array is empty return length == 0
   */
  public double minimumValue(double[] arrayOfNumbers) {
    if (arrayOfNumbers.length == 0) {
      throw new IllegalArgumentException("Array must not be empty");
    }
    double min = arrayOfNumbers[0];
    for (int i = 1; i < arrayOfNumbers.length; i++) {
      if (arrayOfNumbers[i] < min) {
        min = arrayOfNumbers[i];
      }
    }
    return min;
  }

  /**
   *This method do the arithmetic mean for array of numbers
   * @param arrayOfNumbers the array with the numbers for the operation
   * @return the average of al elements in the array
   * @throws IllegalArgumentException if the array is empty to avoid division by zero
   */
  public double mean(double[] arrayOfNumbers) {
    if (arrayOfNumbers.length == 0) {
      throw new IllegalArgumentException("Array must not be empty");
    }
    double sum = 0.0;
    for (double num : arrayOfNumbers) {
      sum += num;
    }
    return sum / arrayOfNumbers.length;
  }

  /**
   *Calculates the median value of an array of numbers
   * The median is the middle value in a sorted list of numbers
   * @param arrayOfNumbers the array to process
   * @return The median value
   * @throws IllegalArgumentException if the array is empty
   */
  public double median (double[] arrayOfNumbers){
    if (arrayOfNumbers.length == 0){
      throw new IllegalArgumentException("Array must not be empty");
    }
    return StatUtils.percentile(arrayOfNumbers, 50.0);
  }
}
