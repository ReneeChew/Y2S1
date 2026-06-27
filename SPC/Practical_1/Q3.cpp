#include <iostream>
#include <iomanip>
using namespace std;

int main() {
    double numbers[10] = { 0,0 };
    double avg, num = 0.0;
    int i;

	cout << "Enter 10 numbers: " << endl;
    for(i = 0; i < 10; i++) {
        cin >> numbers[i];
        num += numbers[i];
	}

	avg = num / 10;
    cout << endl << fixed << setprecision(2) << "The average of the array is : " << avg << endl;
	cout << endl << "Numbers above the average: " << endl;

    for (i = 0; i < 10; i++) {
        if(numbers[i] > avg) {
            cout << "Array[" << i << "] = " << numbers[i] << endl;
        }
	}

    return 0;
}
