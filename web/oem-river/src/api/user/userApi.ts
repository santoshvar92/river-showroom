import { API_BASE_URL } from "../../config/config";
import { RegisterRequest, UserRecord } from "./user";

const getHeaders = () => ({
  "Content-Type": "application/json",
  Authorization: `Bearer ${localStorage.getItem("token")}`,
});

export async function getExecutiveSalesUsers(): Promise<UserRecord[]> {
  const response = await fetch(`${API_BASE_URL}/auth/executive-users`, {
    headers: {
      Authorization: `Bearer ${localStorage.getItem("token")}`,
    },
  });

  if (!response.ok) {
    const error: any = new Error("Unable to load executive users");
    error.status = response.status;
    throw error;
  }

  return response.json();
}

export async function getParentUsers(): Promise<ParentUser[]> {
  const response = await fetch(`${API_BASE_URL}/auth/users`, {
    headers: {
      Authorization: `Bearer ${localStorage.getItem("token")}`,
    },
  });

  if (!response.ok) {
    throw new Error("Unable to load parent users");
  }

  return response.json();
}

export async function registerUser(request: RegisterRequest) {
  const response = await fetch(`${API_BASE_URL}/auth/register`, {
    method: "POST",
    headers: getHeaders(),
    body: JSON.stringify(request),
  });

  if (!response.ok) throw new Error("Unable to register user");
}
