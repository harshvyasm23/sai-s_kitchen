import SwiftUI

struct AppTheme {
    let primary = Color(hex: 0xFF5A1F)     // chili
    let primaryDark = Color(hex: 0xE04812)
    let secondary = Color(hex: 0x8E1B3D)   // maroon
    let success = Color(hex: 0x178A4A)     // leaf green
    let warning = Color(hex: 0xFFC72C)     // haldi
    let error = Color(hex: 0xD92D20)
    let info = Color(hex: 0x3B6FE0)
    let green = Color(hex: 0x178A4A)
    let ink = Color(hex: 0x1C1410)

    func background(_ scheme: ColorScheme) -> Color {
        scheme == .dark ? Color(hex: 0x15110E) : Color(hex: 0xFFF1D6)
    }

    func secondaryBackground(_ scheme: ColorScheme) -> Color {
        scheme == .dark ? Color(hex: 0x211B16) : Color(hex: 0xFFE3A3)
    }

    func surface(_ scheme: ColorScheme) -> Color {
        scheme == .dark ? Color(hex: 0x211B16) : Color(hex: 0xFFFBF2)
    }

    func elevatedSurface(_ scheme: ColorScheme) -> Color {
        scheme == .dark ? Color(hex: 0x332A22) : .white
    }

    func text(_ scheme: ColorScheme) -> Color {
        scheme == .dark ? Color(hex: 0xFFF1D6) : Color(hex: 0x1C1410)
    }

    func secondaryText(_ scheme: ColorScheme) -> Color {
        scheme == .dark ? Color(hex: 0xC9BBA6) : Color(hex: 0x5E5246)
    }

    func border(_ scheme: ColorScheme) -> Color {
        scheme == .dark ? Color(hex: 0x4A3F35) : Color(hex: 0xE6D6B8)
    }
}

extension Color {
    init(hex: UInt32, alpha: Double = 1) {
        let red = Double((hex >> 16) & 0xFF) / 255
        let green = Double((hex >> 8) & 0xFF) / 255
        let blue = Double(hex & 0xFF) / 255
        self.init(.sRGB, red: red, green: green, blue: blue, opacity: alpha)
    }
}

extension View {
    /// Sticker-style card: thick ink outline and a hard offset shadow.
    func appCardStyle(_ scheme: ColorScheme) -> some View {
        let theme = AppTheme()
        let line = theme.text(scheme)
        let shadow = scheme == .dark ? theme.primary.opacity(0.55) : line
        return self
            .background(theme.surface(scheme), in: .rect(cornerRadius: 22))
            .overlay(RoundedRectangle(cornerRadius: 22).stroke(line, lineWidth: 2))
            .background(RoundedRectangle(cornerRadius: 22).fill(shadow).offset(x: 4, y: 4))
            .padding(.trailing, 4).padding(.bottom, 4)
    }
}
