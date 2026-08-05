import { API_BASE_URL } from "../../config/config";

export interface Store {
  id: number;
  storeCode: string;
  storeName: string;
  address: string;
}

export async function getStores(): Promise<Store[]> {
  const response = await fetch(`${API_BASE_URL}/service/v1/oem/stores`, {
    headers: {
      Authorization: `Bearer ${localStorage.getItem("token")}`,
    },
  });

  if (!response.ok) {
    throw new Error("Unable to load stores");
  }

  return response.json();
}
