import { API_BASE_URL } from "../../config/config";

export async function getRoles(): Promise<string[]> {
  const response = await fetch(`${API_BASE_URL}/auth/roles`, {
    headers: {
      Authorization: `Bearer ${localStorage.getItem("token")}`,
    },
  });

  if (!response.ok) {
    throw new Error("Unable to load roles");
  }

  return response.json();
}
