#pragma once
#include <string>
#include <vector>

bool load_pgm(const std::string& path, int& n, std::vector<short>& pixels, std::string& error);
bool save_pgm(const std::string& path, int n, const std::vector<short>& pixels, std::string& error);

bool save_png(const std::string& path, int n, const std::vector<short>& pixels, std::string& error);
