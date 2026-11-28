/* 2. Vector Operations: Write a C++ program to create a vector of integers, insert five
elements using push_back(), remove the last element using pop_back(), and display the
remaining elements.*/

#include <iostream>
#include <vector>
using namespace std;

int main() {

    // Create a vector
    vector<int> v;

    // Insert five elements
    v.push_back(10);
    v.push_back(20);
    v.push_back(30);
    v.push_back(40);
    v.push_back(50);

    // Remove the last element
    v.pop_back();

    // Display remaining elements
    cout << "Vector elements: ";

    for(int i = 0; i < v.size(); i++) {
        cout << v[i] << " ";
    }

    return 0;
}

