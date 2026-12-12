# Defect Report — Grishma - ResearchHub

| Defect ID | Summary | Module | Severity | Priority | Steps to Reproduce | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **DEF-001** | Hero "Sign In to Console" button throws `scrollIntoView` error in non-DOM/older environments if target missing | WelcomeView | Low | P3 | 1. Open Welcome page<br>2. Click hero "Sign In to Console" button | Smoothly scrolls to `#sso-portal` without console errors | Throws `TypeError` in JSDOM when `scrollIntoView` is not polyfilled | Open |
| **DEF-002** | Multiple "Sign In" buttons on WelcomeView cause ambiguity in automated selectors | WelcomeView | Low | P3 | 1. Open Welcome page<br>2. Locate `Sign In` button in header and tab bar | Unique accessible labels or `data-testid` attributes on header vs form tab | Both header and form tab share exact text `"Sign In"` | Open |
| **DEF-003** | Empty password or email shows generic error instead of field-specific inline highlight | Auth Form | Medium | P2 | 1. Leave Email/Password empty<br>2. Submit form | Field-specific validation highlight (e.g., red border on missing field) | Displays single generic banner `"Please fill in all required fields."` | Open |
| **DEF-004** | Session state is not persisted across browser page refresh | App State | Medium | P2 | 1. Log in via Quick Access<br>2. Refresh browser (`F5`) | User remains logged into Dashboard | User is logged out and returned to WelcomeView | Open |
