#include <iostream>
#include <regex>
using namespace std;

int main() {
	//variable declaration here
	string sentence = "The product is damn useless!";

	regex badWord("\\bdamn\\b");

	string cleanReview = regex_replace(sentence, badWord, "****");

	// display to the user
	cout << "Original Review: " << sentence << endl;
	cout << "Clean Review: " << cleanReview;

	return 0;
}
