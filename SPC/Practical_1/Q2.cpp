#include <iostream>
#include <iomanip>
using namespace std;

int main2() {
    int hours[8][7] = {
        {2, 4, 3, 4, 5, 8, 8},
        {7, 3, 4, 3, 3, 4, 4},
        {3, 3, 4, 3, 3, 2, 2},
        {9, 3, 4, 7, 3, 4, 1},
        {3, 5, 4, 3, 6, 3, 8},
        {3, 4, 4, 6, 3, 4, 4},
        {3, 7, 4, 8, 3, 8, 4},
        {6, 3, 5, 9, 2, 7, 9}
    };
	int totalHours[8] = { 0 };

    cout << "\t\tSun Mon Tue Wed Thu Fri Sat\tTotal Hour" << endl;
    for (int i = 0; i < 8; i++) {
        cout << "Employee " << i << "\t";

        for (int j = 0;j < 7; j++) {
			totalHours[i] += hours[i][j];
            cout << setw(3) << hours[i][j] << " ";
        }
		cout << "\t\t" << totalHours[i] << endl;
    }



    return 0;

}
