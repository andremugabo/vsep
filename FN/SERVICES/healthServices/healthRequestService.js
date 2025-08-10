const API_BASE_URL = 'http://localhost:8080/api/health-requests';

export async function getHealthRequestsByUser(userId) {
  const res = await fetch(`${API_BASE_URL}/user/${userId}`);
//   console.log(res)
  if (!res.ok) throw new Error("Failed to fetch health requests");
  return res.json();
}

export async function submitHealthRequest(userId) {
    const payload = userId
  const res = await fetch(`${API_BASE_URL}`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(payload)
  });

  if (!res.ok) throw new Error("Failed to submit health request");
  return res.json();
}
