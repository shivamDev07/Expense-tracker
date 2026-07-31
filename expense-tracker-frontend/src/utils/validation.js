export function validateLogin(email, password) {
  if (!email || !password) {
    return "Please fill all fields";
  }

  return "";
}

export function validateRegister(name, email, password, confirmPassword) {
  if (!name || !email || !password || !confirmPassword) {
    return "Please fill all fields";
  }

  if (password !== confirmPassword) {
    return "Passwords do not match";
  }

  return "";
}