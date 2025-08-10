import { getCurrentUser } from './authService.js';

export function protectPage(allowedRoles = []) {
  const user = getCurrentUser();

  if (!user) {
    window.location.href = '../Auth/Signin.html';
    return false;
  }

  if (allowedRoles.length > 0 && !allowedRoles.includes(user.role)) {
    alert("You don't have permission to view this page.");
    window.location.href = '../Auth/Signin.html'; 
    return false;
  }

  return true; 
}
