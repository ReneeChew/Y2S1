#include <iostream>
#include <string>
using namespace std;

int main3() {
	// variable declartion here
	string name = "John A. Doe";

	char firstSpace = name.find_first_of(" ");
	char lastSpace = name.find_last_of(" ");

	string firstName = name.substr(0, firstSpace);
	string lastName = name.substr(lastSpace + 1);

	// display to the user
	cout << "First Name: " << firstName;
	cout << ", Last Name: " << lastName << endl;

	return 0;
}

