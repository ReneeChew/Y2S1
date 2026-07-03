#include <iostream>
#include <string>
#include <sstream>
#include <iomanip>
using namespace std;

int main(){
	// variable declaration here
	string input, productName, priceStr;

	// get user input in string type
	cout << "Enter the product name and price: ";
	getline(cin, input);

	size_t rmPos = input.find("RM");
	if (rmPos == string::npos) {
		cout << "Error! Price need RM";
		return 1;
	}

	productName = input.substr(0, rmPos - 1); // -1 to remove trailing space
	priceStr = input.substr(rmPos + 2); // +2 to skip "RM"

	// convert to double
	double price;
	stringstream(priceStr) >> price;

	// calculate price after 6% tax
	double priceAfterTax = price * 1.06;

	// convert to string with 2 decimal points
	stringstream ss;
	ss << fixed << setprecision(2) << priceAfterTax;
	string priceAfterTaxStr = ss.str();

	// Create string to display
	string msg = "The product " + productName + " price is RM" + priceAfterTaxStr + " each after 6% tax";

	// Display to the user
	cout << msg;

	return 0;
}