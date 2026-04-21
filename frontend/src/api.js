const API_BASE = "http://localhost:8080/api";

async function request(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    headers: { "Content-Type": "application/json" },
    ...options
  });

  if (!response.ok) {
    throw new Error(`请求失败: ${response.status}`);
  }

  if (response.status === 204) {
    return null;
  }

  return response.json();
}

export const api = {
  listDormitories: () => request("/dormitories"),
  addDormitory: (data) => request("/dormitories", { method: "POST", body: JSON.stringify(data) }),
  deleteDormitory: (id) => request(`/dormitories/${id}`, { method: "DELETE" }),

  listStudents: () => request("/students"),
  addStudent: (data) => request("/students", { method: "POST", body: JSON.stringify(data) }),
  deleteStudent: (id) => request(`/students/${id}`, { method: "DELETE" }),

  listRepairs: () => request("/repairs"),
  addRepair: (data) => request("/repairs", { method: "POST", body: JSON.stringify(data) }),
  updateRepairStatus: (id, status) => request(`/repairs/${id}`, { method: "PATCH", body: JSON.stringify({ status }) }),

  listLateOutRecords: () => request("/late-out-records"),
  addLateOutRecord: (data) => request("/late-out-records", { method: "POST", body: JSON.stringify(data) }),
  updateLateOutRecordClearStatus: (id, isCleared) => request(`/late-out-records/${id}`, { method: "PATCH", body: JSON.stringify({ isCleared }) })
};
