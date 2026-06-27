#include <iostream>
#include <vector>
#include <iomanip>
using namespace std;

int main() {

	// variables declaration
	int input;
	int total = 0, fiveStarCount = 0;
	double average;

	vector <int> ratings;

	// get ratings from user
	cout << "Enter movie ratings (1 to 5) [0 to stop] : ";
	cin >> input;

	while (input != 0) {
		if (input >= 1 && input <= 5) {
			ratings.push_back(input);
		}
		else {
			cout << "Invalid rating. Please enter rating between 1 to 5.\n";
		}

		cout << "Enter movie ratings (1 to 5) [0 to stop] : ";
		cin >> input;
	}

	//If no ratings were entered, display "No ratings were entered" to the user
	if (ratings.size() == 0) {
		cout << "No ratings were entered\n";
	}

	//Calculate total and average
	cout << "\n--- Ratings Summary ---" << endl;
	cout << "Total Ratings Collected: ";
	for (int r : ratings) {
		total += r;
		if (r == 5)
		{
			//keep track how many 5 star ratings
			fiveStarCount++;
		}
	}

	average = (double) total / ratings.size();
	double percent5 = (double) fiveStarCount / ratings.size()* 100.0;

	//Display to the user
	cout << fixed << setprecision(2);
	cout << "\nAverage Rating : " << average;
	cout << "\nPercentage of 5-Star Ratings: " << percent5 << "%";

	return 0;
}
