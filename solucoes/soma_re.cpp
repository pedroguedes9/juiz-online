#include <iostream>

int main() {
    int a, b;
    std::cin >> a >> b;

    // Divisão inteira por zero: o zero vem da entrada (a - a),
    // então o compilador não consegue descobrir nem eliminar a conta.
    int zero = a - a;
    std::cout << (a + b) / zero << "\n";
    return 0;
}
