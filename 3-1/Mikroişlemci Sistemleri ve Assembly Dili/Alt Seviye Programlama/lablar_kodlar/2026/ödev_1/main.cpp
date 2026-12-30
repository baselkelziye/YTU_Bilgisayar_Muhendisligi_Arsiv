#include "image.h"
#include <iostream>
#include <string>
#include <vector>

extern "C" void __cdecl sobel_asm(int n, const short* input, short* output);

void sobel_c(int n, const short* input, short* output) {
    // TODO: Sobel filtresini C++ ile tamamlayin.
    (void)n;
    (void)input;
    (void)output;
}

static bool same(const std::vector<short>& a, const std::vector<short>& b) {
    return a == b;
}

int main(int argc, char* argv[]) {
    const std::string path = argc > 1 ? argv[1] : "image.pgm";
    int n = 0; std::vector<short> input; std::string error;
    if (!load_pgm(path, n, input, error)) { std::cerr << error << '\n'; return 1; }
    std::vector<short> cpp(input.size(), -1), assembly(input.size(), -1);
    sobel_c(n, input.data(), cpp.data());
    sobel_asm(n, input.data(), assembly.data());
    for (size_t i = 0; i < cpp.size(); ++i) {
        if (cpp[i] < 0 || cpp[i] > 255 || assembly[i] < 0 || assembly[i] > 255) {
            std::cerr << "Incomplete or invalid output at index " << i << '\n'; return 2;
        }
    }
    if (!save_png("sobel_cpp.png", n, cpp, error) ||
        !save_png("sobel_asm.png", n, assembly, error)) {
        std::cerr << error << '\n'; return 3;
    }
    if (!same(cpp, assembly)) {
        for (size_t i = 0; i < cpp.size(); ++i) if (cpp[i] != assembly[i]) {
            std::cerr << "Mismatch at (" << i / n << ',' << i % n << "): C++=" << cpp[i]
                      << " ASM=" << assembly[i] << '\n'; break;
        }
        return 4;
    }
    std::cout << "Results match (" << n << " x " << n << ").\n"
              << "Files: sobel_cpp.png, sobel_asm.png\n";
    return 0;
}
