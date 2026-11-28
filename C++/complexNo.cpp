#include <iostream>
using namespace std;

class Complex 
{
    int real, imag;

    public:
    void getData()
    {
        cout << "Enter real and imaginary parts : ";
        cin >> real >> imag;
    }

    void display()
    {
        cout << real;
        if(imag >= 0)
        {
            cout << "+" << imag << "i";
        }
        else 
        {
            cout << "-" << -imag << "i";
        }
        cout << endl;
    }
    
    Complex add(Complex c)
    {
        Complex temp;
        temp.real = real + c.real;
        temp.imag = imag + c.imag;
        return temp;
    }
};

int main()
{
    Complex c1, c2, c3;
    cout << "Enter First Complex no. : \n";
    c1.getData();

    cout << "Enter Second Complex no. : \n";
    c2.getData();

    c3 = c1.add(c2);

    cout << "\n First Complex no. : ";
    c1.display();

    cout << "\n Second Complex no. : ";
    c2.display();

    cout << "\n Sum of Complex no. : ";
    c3.display();

    return 0;
}