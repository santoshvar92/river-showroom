import { API_BASE_URL } from "../../config/config";
import { LeadDetail } from "./lead";

const getHeaders = () => ({
  "Content-Type": "application/json",
  Authorization: `Bearer ${localStorage.getItem("token")}`,
});

export async function registerLead(request: LeadDetail) {
  const response = await fetch(`${API_BASE_URL}/service/v1/oem/leads`, {
    method: "POST",
    headers: getHeaders(),
    body: JSON.stringify(request),
  });

  if (!response.ok) throw new Error("Unable to add lead");
}
