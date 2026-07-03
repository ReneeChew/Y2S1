#include <iostream>
#include <string>
#include <regex>
using namespace std;

int main1() {
	string email;
	regex emailPattern(R"((\w+)(\.{1}\w+)*@(\w+)(\.\w+)+)");

	cout << "Enter an email address to validate: ";
	cin >> email;

	if (regex_match(email, emailPattern)) {
		cout << "Resul: The email is VALID.\n\n";
	}
	else {
		cout << "Result: The email is INVALID.\n\n";
	}

	return 0;
}