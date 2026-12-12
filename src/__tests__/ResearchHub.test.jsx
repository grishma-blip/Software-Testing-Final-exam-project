import { describe, it, expect, beforeEach } from "vitest";
import { render, screen, fireEvent } from "@testing-library/react";
import App from "../App";

describe("Grishma - ResearchHub Test Cases", () => {
  beforeEach(() => {
    document.documentElement.removeAttribute("data-theme");
  });

  it("1. Login with valid email and password", () => {
    render(<App />);

    const emailInput = screen.getByPlaceholderText("you@university.edu");
    const passwordInput = screen.getByPlaceholderText("••••••••");

    fireEvent.change(emailInput, { target: { value: "grishma@uni.edu" } });
    fireEvent.change(passwordInput, { target: { value: "securePass123" } });

    fireEvent.submit(emailInput.closest("form"));

    // After login, the dashboard is rendered and WelcomeView login form is gone
    expect(screen.queryByPlaceholderText("you@university.edu")).not.toBeInTheDocument();
    expect(screen.getByText(/Logged in successfully as grishma/i)).toBeInTheDocument();
  });

  it("2. Login validation with empty fields", () => {
    render(<App />);

    const emailInput = screen.getByPlaceholderText("you@university.edu");
    fireEvent.submit(emailInput.closest("form"));

    expect(screen.getByText(/Please fill in all required fields\./i)).toBeInTheDocument();
    // User remains on the login page
    expect(screen.getByPlaceholderText("you@university.edu")).toBeInTheDocument();
  });

  it("3. Switch between Sign In and Sign Up form", () => {
    render(<App />);

    // Initially in Sign In mode: Full Name field is not shown
    expect(screen.queryByPlaceholderText("e.g. Dr. Connor")).not.toBeInTheDocument();

    // Switch to Sign Up (Create Account tab)
    const signUpTab = screen.getByRole("button", { name: /^Create Account$/i });
    fireEvent.click(signUpTab);

    expect(screen.getByPlaceholderText("e.g. Dr. Connor")).toBeInTheDocument();

    // Switch back to Sign In tab
    const signInTabs = screen.getAllByRole("button", { name: /^Sign In$/i });
    fireEvent.click(signInTabs[signInTabs.length - 1]);

    expect(screen.queryByPlaceholderText("e.g. Dr. Connor")).not.toBeInTheDocument();
  });

  it("4. One-click Quick Login using demo roles", () => {
    render(<App />);

    const quickLoginBtn = screen.getByRole("button", { name: /Research Fellow/i });
    fireEvent.click(quickLoginBtn);

    // Dashboard loads immediately without entering credentials
    expect(screen.queryByPlaceholderText("you@university.edu")).not.toBeInTheDocument();
  });

  it("5. Toggle Dark and Light mode", () => {
    render(<App />);

    // Default theme is light
    expect(document.documentElement.getAttribute("data-theme")).toBe("light");

    const themeToggle = screen.getByText(/Theme:/i);
    fireEvent.click(themeToggle);

    expect(document.documentElement.getAttribute("data-theme")).toBe("dark");

    fireEvent.click(screen.getByText(/Theme:/i));

    expect(document.documentElement.getAttribute("data-theme")).toBe("light");
  });

  it("6. User logout from the dashboard", () => {
    render(<App />);

    // Log in first via Quick Login
    const quickLoginBtn = screen.getByRole("button", { name: /Research Fellow/i });
    fireEvent.click(quickLoginBtn);

    expect(screen.queryByPlaceholderText("you@university.edu")).not.toBeInTheDocument();

    // Click Logout in TopBar
    const logoutBtn = screen.getByTitle(/Sign Out/i);
    fireEvent.click(logoutBtn);

    // Returned to WelcomeView login form with logout confirmation
    expect(screen.getByPlaceholderText("you@university.edu")).toBeInTheDocument();
    expect(screen.getByText(/Successfully logged out\./i)).toBeInTheDocument();
  });
});
