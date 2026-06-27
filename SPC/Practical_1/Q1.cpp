#include <iostream>
#include <string>
#include <iomanip>
using namespace std;

int main1() {

    string studs[10][2];
    for (int i = 0; i < 10; i++) {
        studs[i][0] = " ";
        studs[i][1] = " ";
    }

    // b.
    int marks[10] = { 0 };

    // c.
    int numStudents = 0;
    char choice;

    do {
        if (numStudents >= 10) {
            cout << "Maximum 10 students reached!" << endl;
            break;
        }

        cout << "Enter Student Name: -> ";
        getline(cin, studs[numStudents][0]);

        cout << "Enter Student ID: -> ";
        getline(cin, studs[numStudents][1]);

        cout << "Enter Mark: -> ";
        cin >> marks[numStudents];

        numStudents++;

        if (numStudents < 10) {
            cout << "Press [Y] for more record, press [N] to stop" << endl;
            cout << "Option: -> ";
            cin >> choice;
            cin.ignore();
        }
        else {
            break;
        }
        
    } while (choice == 'Y' || choice == 'y');

    // d.
    cout << "\nNo.Student Name\t\tStudent ID\tMark\n";
    cout << "===============\t\t==========\t====" << endl;
    for (int i = 0; i < numStudents; i++) {
        cout << i + 1 << "  ";
        cout << left << setw(20) << studs[i][0] << " ";
        cout << left << setw(10) << studs[i][1] << " ";
        cout << "\t" << marks[i] << endl;
    }
    cout << "End of Data" << endl << endl;

    // e.
   if (numStudents > 0) {
        int highestMark = marks[0];
        int lowestMark = marks[0];
        string highestStudent = studs[0][0];
        string lowestStudent = studs[0][0];
        int sum = 0;

        for (int i = 0; i < numStudents; i++) {
            for (int j = i; j <= i; j++) {
                if (marks[j] > highestMark) {
                    highestMark = marks[j];
                    highestStudent = studs[j][0];
                }
                if (marks[j] < lowestMark) {
                    lowestMark = marks[j];
                    lowestStudent = studs[j][0];
                }
            }
            sum += marks[i];
        }

        cout << "Highest Mark: " << highestMark << " (Student: " << highestStudent << ")" << endl;
        cout << "Minimum Mark: " << lowestMark << " (Student: " << lowestStudent << ")" << endl;

        double average = static_cast<double>(sum) / numStudents;
        cout << "Average Marks: " << fixed << setprecision(2) << average << endl;
    }
    else {
        cout << "No student data entered!" << endl;
    }

    return 0;
}


