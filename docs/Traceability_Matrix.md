# Requirements Traceability Matrix (RTM) — Grishma - ResearchHub

| Req ID | Requirement Description | Test Case ID | Test Case Title | Selenium POM Method | Cypress Spec | Vitest Unit/UI | Status |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| **REQ-01** | User must be able to log in with valid email and password | **TC-01** | Login with valid email and password | `ResearchHubTests.testValidLogin` | — | `ResearchHub.test.jsx` #1 | Covered & Passed |
| **REQ-02** | System must validate empty email/password fields on submit | **TC-02** | Login validation with empty fields | `ResearchHubTests.testEmptyFieldValidation` | — | `ResearchHub.test.jsx` #2 | Covered & Passed |
| **REQ-03** | User must be able to switch between Sign In and Create Account (Sign Up) forms | **TC-03** | Switch between Sign In and Sign Up form | `ResearchHubTests.testSwitchBetweenSignInAndSignUp` | — | `ResearchHub.test.jsx` #3 | Covered & Passed |
| **REQ-04** | Evaluator must be able to use one-click Quick Login for demo roles | **TC-04** | One-click Quick Login using demo roles | `ResearchHubTests.testQuickLoginDemoRole` | `researchhub_quick_login.cy.js` | `ResearchHub.test.jsx` #4 | Covered & Passed |
| **REQ-05** | User must be able to toggle between Light and Dark mode | **TC-05** | Toggle Dark and Light mode | `ResearchHubTests.testToggleDarkAndLightMode` | — | `ResearchHub.test.jsx` #5 | Covered & Passed |
| **REQ-06** | Authenticated user must be able to log out from the dashboard | **TC-06** | User logout from the dashboard | `ResearchHubTests.testUserLogoutFromDashboard` | `researchhub_quick_login.cy.js` | `ResearchHub.test.jsx` #6 | Covered & Passed |
