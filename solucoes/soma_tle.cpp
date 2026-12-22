#include <iostream>

int main() {
    int a, b;
    std::cin >> a >> b;

    // Laço infinito: o volatile impede o compilador de remover o laço.
    volatile long long contador = 0;
    while (true) {
        contador = contador + 1;
    }

    std::cout << a + b << "\n";
    return 0;
}
