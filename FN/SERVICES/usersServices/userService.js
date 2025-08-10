const BASE_URL = "http://localhost:8080/api/user";

// Get all users
export async function getAllUsers() {
  try {
    const response = await fetch(`${BASE_URL}`, {
      headers: {
        "Content-Type": "application/json",
      },
    });

    if (!response.ok) {
      throw new Error("Failed to fetch users.");
    }

    return await response.json();
  } catch (error) {
    console.error("getAllUsers error:", error);
    throw error;
  }
}

// Get user by ID
export async function getUserById(id) {
  try {
    const response = await fetch(`${BASE_URL}/${id}`, {
      headers: {
        "Content-Type": "application/json",
      },
    });

    if (!response.ok) {
      throw new Error("User not found.");
    }

    return await response.json();
  } catch (error) {
    console.error("getUserById error:", error);
    throw error;
  }
}

// Create user
export async function createUser(userData) {
  try {
    const response = await fetch(`${BASE_URL}/create`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(userData),
    });

    if (!response.ok) {
      throw new Error("Failed to create user.");
    }

    return await response.json();
  } catch (error) {
    console.error("createUser error:", error);
    throw error;
  }
}

// Update full user details
export async function updateUser(id, userData) {
  try {
    const response = await fetch(`${BASE_URL}/update/${id}`, {
      method: "PUT",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(userData),
    });

    if (!response.ok) {
      throw new Error("Failed to update user.");
    }

    return await response.json();
  } catch (error) {
    console.error("updateUser error:", error);
    throw error;
  }
}

// Soft delete or activate user (just update 'active' field)
export async function updateUserActiveStatus(id, isActive) {
  try {
    const response = await fetch(`${BASE_URL}/active/${id}`, {
      method: "PUT",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ active: isActive }),
    });

    if (!response.ok) {
      throw new Error("Failed to update user active status.");
    }

    return await response.json();
  } catch (error) {
    console.error("updateUserActiveStatus error:", error);
    throw error;
  }
}
