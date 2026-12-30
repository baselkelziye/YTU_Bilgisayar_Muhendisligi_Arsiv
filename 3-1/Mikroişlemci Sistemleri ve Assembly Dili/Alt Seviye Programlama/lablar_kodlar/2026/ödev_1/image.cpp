#include "image.h"
#include <cctype>
#include <fstream>
#include <limits>

static bool token(std::istream& in, std::string& result) {
    result.clear();
    char c;
    while (in.get(c)) {
        if (c == '#') { in.ignore(std::numeric_limits<std::streamsize>::max(), '\n'); continue; }
        if (!std::isspace(static_cast<unsigned char>(c))) { result += c; break; }
    }
    if (result.empty()) return false;
    while (in.get(c)) {
        if (c == '#') { in.ignore(std::numeric_limits<std::streamsize>::max(), '\n'); break; }
        if (std::isspace(static_cast<unsigned char>(c))) break;
        result += c;
    }
    return true;
}
static bool integer(const std::string& s, int& value) {
    try {
        size_t used = 0;
        const long v = std::stol(s, &used, 10);
        if (used != s.size() || v < 0 || v > 100000) return false;
        value = static_cast<int>(v); return true;
    } catch (...) { return false; }
}
bool load_pgm(const std::string& path, int& n, std::vector<short>& pixels, std::string& error) {
    std::ifstream in(path, std::ios::binary);
    if (!in) { error = "Cannot open input file: " + path; return false; }
    std::string t; int width, height, maxval;
    if (!token(in,t) || t != "P2" || !token(in,t) || !integer(t,width) ||
        !token(in,t) || !integer(t,height) || !token(in,t) || !integer(t,maxval)) {
        error = "Invalid P2 PGM header"; return false;
    }
    if (width != height || width < 3 || width > 2048 || maxval != 255) {
        error = "Expected square P2 PGM, 3 <= n <= 2048, maxval 255"; return false;
    }
    std::vector<short> temp; temp.reserve(static_cast<size_t>(width)*height);
    for (int i=0;i<width*height;++i) {
        int v;
        if (!token(in,t) || !integer(t,v) || v>255) { error = "Invalid or missing pixel"; return false; }
        temp.push_back(static_cast<short>(v));
    }
    if (token(in,t)) { error = "Too many pixel values"; return false; }
    n = width; pixels.swap(temp); return true;
}
bool save_pgm(const std::string& path, int n, const std::vector<short>& pixels, std::string& error) {
    if (n<3 || pixels.size()!=static_cast<size_t>(n)*n) { error="Invalid output size"; return false; }
    std::ofstream out(path, std::ios::binary);
    if (!out) { error="Cannot write file: " + path; return false; }
    out << "P2\n" << n << ' ' << n << "\n255\n";
    for (size_t i=0;i<pixels.size();++i) {
        if (pixels[i]<0 || pixels[i]>255) { error="Output pixel outside 0..255"; return false; }
        out << pixels[i] << ((i+1)%static_cast<size_t>(n)==0?'\n':' ');
    }
    if (!out) { error="Write failed"; return false; }
    return true;
}


// Grayscale PNG writer (8-bit, no external libraries).
static void append32(std::vector<unsigned char>& v, unsigned int x) {
    v.push_back(static_cast<unsigned char>(x >> 24));
    v.push_back(static_cast<unsigned char>(x >> 16));
    v.push_back(static_cast<unsigned char>(x >> 8));
    v.push_back(static_cast<unsigned char>(x));
}
static unsigned int crc32_png(const unsigned char* data, size_t n) {
    unsigned int crc = 0xffffffffu;
    for (size_t i=0; i<n; ++i) {
        crc ^= data[i];
        for (int k=0; k<8; ++k)
            crc = (crc >> 1) ^ (0xedb88320u & (0u - (crc & 1u)));
    }
    return ~crc;
}
static void chunk_png(std::vector<unsigned char>& png, const char type[4],
                      const std::vector<unsigned char>& data) {
    append32(png, static_cast<unsigned int>(data.size()));
    const size_t start=png.size();
    for (int i=0;i<4;++i) png.push_back(static_cast<unsigned char>(type[i]));
    png.insert(png.end(), data.begin(), data.end());
    append32(png, crc32_png(png.data()+start, png.size()-start));
}
bool save_png(const std::string& path, int n, const std::vector<short>& pixels, std::string& error) {
    if (n < 3 || n > 2048 || pixels.size() != static_cast<size_t>(n)*n) {
        error = "Invalid PNG image dimensions"; return false;
    }
    std::vector<unsigned char> raw;
    raw.reserve(static_cast<size_t>(n)*(n+1));
    for (int row=0;row<n;++row) {
        raw.push_back(0); // PNG filter type 0
        for (int col=0;col<n;++col) {
            short p=pixels[static_cast<size_t>(row)*n+col];
            if (p<0 || p>255) { error="PNG pixel outside 0..255"; return false; }
            raw.push_back(static_cast<unsigned char>(p));
        }
    }
    // Zlib stream with uncompressed DEFLATE blocks (RFC 1950/1951).
    std::vector<unsigned char> z;
    z.push_back(0x78); z.push_back(0x01);
    size_t pos=0;
    while (pos<raw.size()) {
        const size_t count=(std::min)(static_cast<size_t>(65535),raw.size()-pos);
        const unsigned int len=static_cast<unsigned int>(count);
        z.push_back(pos+count==raw.size()?1:0);
        z.push_back(static_cast<unsigned char>(len));
        z.push_back(static_cast<unsigned char>(len>>8));
        z.push_back(static_cast<unsigned char>(~len));
        z.push_back(static_cast<unsigned char>((~len)>>8));
        z.insert(z.end(),raw.begin()+pos,raw.begin()+pos+count);
        pos+=count;
    }
    unsigned int a=1,b=0;
    for (unsigned char value:raw) {
        a=(a+value)%65521u;
        b=(b+a)%65521u;
    }
    append32(z,(b<<16)|a);
    std::vector<unsigned char> png={137,80,78,71,13,10,26,10};
    std::vector<unsigned char> ihdr;
    append32(ihdr,static_cast<unsigned int>(n));
    append32(ihdr,static_cast<unsigned int>(n));
    ihdr.insert(ihdr.end(),{8,0,0,0,0}); // grayscale 8-bit
    chunk_png(png,"IHDR",ihdr);
    chunk_png(png,"IDAT",z);
    chunk_png(png,"IEND",{});
    std::ofstream out(path,std::ios::binary);
    if (!out) {error="Cannot write PNG: "+path;return false;}
    out.write(reinterpret_cast<const char*>(png.data()),static_cast<std::streamsize>(png.size()));
    if (!out) {error="PNG write failed";return false;}
    return true;
}
