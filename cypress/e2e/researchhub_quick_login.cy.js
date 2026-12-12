describe("ResearchHub Cypress E2E - Quick Login & Logout Flow", () => {
  it("should log in using Research Fellow quick access and log out from dashboard", () => {
    cy.visit("/");

    // Verify login page is loaded
    cy.get('input[placeholder="you@university.edu"]').should("be.visible");

    // Click one-click Quick Login for Research Fellow
    cy.contains("button", "Research Fellow").click();

    // Verify dashboard is loaded
    cy.get('button[title*="Sign Out"]').should("be.visible");
    cy.contains("Logged in successfully").should("be.visible");

    // Log out from dashboard
    cy.get('button[title*="Sign Out"]').click();

    // Verify return to login screen
    cy.get('input[placeholder="you@university.edu"]').should("be.visible");
    cy.contains("Successfully logged out.").should("be.visible");
  });
});
