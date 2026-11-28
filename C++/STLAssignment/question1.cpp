/* 1. STL Array Operations: Write a C++ program to create an array of 5 integers, display its
elements, modify the third element, sort the array in ascending order, and display the first
and last elements*/
#include <iostream>
#include <array>
#include <algorithm>
using namespace std;

int main() {

    // Create an array of 5 integers
    array<int, 5> arr = {50, 20, 40, 10, 30};

    // Display array elements
    cout << "Array elements: ";
    for(int i = 0; i < 5; i++) {
        cout << arr[i] << " ";
    }

    // Modify the third element
    arr[2] = 60;

    cout << "\nAfter modification: ";
    for(int i = 0; i < 5; i++) {
        cout << arr[i] << " ";
    }

    // Sort array in ascending order
    sort(arr.begin(), arr.end());

    cout << "\nAfter sorting: ";
    for(int i = 0; i < 5; i++) {
        cout << arr[i] << " ";
    }

    // Display first and last elements
    cout << "\nFirst element: " << arr.front();
    cout << "\nLast element: " << arr.back();

    return 0;
}
