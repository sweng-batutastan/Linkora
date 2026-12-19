# Design guide

Linkora's look is inspired by Apple's design language: calm, spacious, and clear. This is inspiration only. We do not copy Apple's logos, icons, or fonts.

## Principles

- **Clarity**: one main thing per screen, plenty of whitespace.
- **Deference**: content comes first, controls stay quiet.
- **Depth**: soft layers and gentle motion.

## Look

- **Typography**: clean sans-serif. Large bold titles (34 sp), headline 17 semibold, body 17, caption 13. Apple's SF font cannot be used on Android; Inter can be added later.
- **Color**: neutral background (light #F2F2F7, dark #000000), white or dark-gray cards (#FFFFFF / #1C1C1E), one blue accent (#007AFF light, #0A84FF dark). Light and dark mode from day one.
- **Shape**: rounded corners, 10 to 20 dp.
- **Layout**: grouped lists in rounded cards with thin inset dividers instead of heavy boxes. Bottom tab bar with 3 to 4 tabs later.
- **Controls (planned)**: iOS-style switches, segmented controls, bottom sheets with a drag handle.

## Motion and feel (planned)

- Spring animations, no abrupt jumps.
- Light haptic feedback on taps, toggles, and completed transfers.
- Subtle press-fade instead of the Material ripple.

## Implementation

- `LinkoraTheme` in `ui/theme/Theme.kt` overrides Material 3 colors, shapes, and typography.
- Reusable pieces live in `ui/components/`: `LargeTitle`, `SectionHeader`, `GroupedList`, `ListRow`, `EmptyCard`.

## Screens

1. **Devices** (done): large title, nearby devices in a grouped list with a status dot.
2. **Device detail** (v0.2): name, status, Send File button.
3. **Transfer** (v0.2): progress and accept/decline sheet.
4. **Settings**: device name, appearance, privacy.
