#include <iostream>
#include <string>
#include <cctype>
using namespace std;

int main() {

    string countries[10][2] = {
        {"AUSTRALIA", "canberra"},
        {"VIETNAM", "hanoi"},
        {"JAPAN", "tokyo"},
        {"INDIA", "new delhi"},
        {"CHINA", "beijing"},
        {"THAILAND", "bangkok"},
        {"SINGAPORE", "singapore"},
        {"MALAYSIA", "kuala lumpur"},
        {"INDONESIA", "jakarta"},
        {"PHILIPPINES", "manila"}
    };

    char choice;
    int correctCount = 0;
    string answer;
    int countryIndex = 0;

    do {
        cout << "What is the capital of " << countries[countryIndex][0] << " : ";
        getline(cin, answer);

        for (int i = 0; i < answer.length(); i++) {
            answer[i] = tolower(answer[i]);
        }

        if (answer == countries[countryIndex][1]) {
            cout << "Your answer is correct" << endl;
            correctCount++;
        }
        else {
            cout << "Your answer is incorrect" << endl;
            cout << "The correct answer is: " << countries[countryIndex][1] << endl;
        }

        countryIndex++;

        if (countryIndex < 10) {
            cout << "\nDo you want to continue (Y/N) : ";
            cin >> choice;
            cin.ignore();
        }

    } while (choice == 'Y' || choice == 'y');

    cout << "\nYou have " << correctCount << " correct answers" << endl;

    return 0;
}
