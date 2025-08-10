const API_URL = "http://localhost:8080/api/user";

export async function login(email, password) {
  try {
    const response = await fetch(`${API_URL}/login`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ email, password }),
    });

    if (!response.ok) {
      let errorMessage = "Invalid credentials";
      try {
        const errorData = await response.json();
        if (errorData.message) errorMessage = errorData.message;
      } catch {}
      throw new Error(errorMessage);
    }

    const user = await response.json();
    try {
      localStorage.setItem("currentUser", JSON.stringify(user));
    } catch (e) {
      console.warn("Could not store user in localStorage", e);
    }
    return user;

  } catch (error) {
    console.error("Login error:", error);
    throw error;
  }
}

export function getCurrentUser() {
  try {
    const user = localStorage.getItem("currentUser");
    return user ? JSON.parse(user) : null;
  } catch {
    return null;
  }
}

export function logout() {
    try {
      localStorage.removeItem("currentUser");
    } catch (e) {
      console.warn("Failed to clear user session:", e);
    }
    window.location.href = '../Auth/signin.html';
  }
  
