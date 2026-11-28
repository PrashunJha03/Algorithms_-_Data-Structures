
#include <iostream>
using namespace std;

class Complex {
public:
    int real, imag;

    void getData() {
        cout << "Enter real and imaginary parts: ";
        cin >> real >> imag;
    }

    void display() {
        cout << real;
        if (imag >= 0)
            cout << " + " << imag << "i";
        else
            cout << " - " << -imag << "i";
        cout << endl;
    }
};

// Function to add two complex numbers
Complex add(Complex a, Complex b) {
    Complex c;
    c.real = a.real + b.real;
    c.imag = a.imag + b.imag;
    return c;
}

// Function to subtract two complex numbers
Complex sub(Complex a, Complex b) {
    Complex c;
    c.real = a.real - b.real;
    c.imag = a.imag - b.imag;
    return c;
}

// Function to multiply two complex numbers
Complex mul(Complex a, Complex b) {
    Complex c;
    c.real = (a.real * b.real) - (a.imag * b.imag);
    c.imag = (a.real * b.imag) + (a.imag * b.real);
    return c;
}

int main() {
    Complex n1, n2, result;

    cout << "Enter first complex number:\n";
    n1.getData();

    cout << "Enter second complex number:\n";
    n2.getData();

    cout << "\nAddition: ";
    result = add(n1, n2);
    result.display();

    cout << "Subtraction: ";
    result = sub(n1, n2);
    result.display();

    cout << "Multiplication: ";
    result = mul(n1, n2);
    result.display();

    return 0;
}
