#include <iostream>
#include <vector>
#include <iomanip>
using namespace std;

int main1() {
	// variable declaration
	double total = 0, maxTemp, minTemp;
	
	vector <double> temps = { 30.5, 32.0, 29.8, 31.2, 33.1, 30.0, 28.4 };

	maxTemp = temps[0];
	minTemp = temps[0];
	for (double t : temps) {
		total += t;

		if (t > maxTemp) {
			maxTemp = t;
		}

		if (t < minTemp) {
			minTemp = t;
		}
	}

	double avg = total / temps.size();

	// display to the user and set precision to 1
	cout << fixed << setprecision(1);
	cout << "Highest Temperature : " << maxTemp << " C" << endl;
	cout << "Lowest Temperature : " << minTemp << " C" << endl;
	cout << "Average Temperatre : " << avg << " C";

	return 0;
}
