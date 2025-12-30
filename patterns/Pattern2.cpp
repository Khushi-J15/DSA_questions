#include <iostream>
using namespace std;

int main() {
    int n = 4;

    // Outer loop for rows
    for (int i = 1; i <= n; i++) {

        // First loop for printing stars on the left
        for (int j = 0; j < i; j++) {
            cout << "*";
        }

        // Second loop for printing spaces in between
        for (int j = 2 * (n - i); j > 0; j--) {
            cout << " ";
        }

        // Third loop for printing stars on the right
        for (int j = 0; j < i; j++) {
            cout << "*";
        }

        // Move to the next line after each row
        cout << endl;
    }

    return 0;
}

// *      *
// **    **
// ***  ***
// ********