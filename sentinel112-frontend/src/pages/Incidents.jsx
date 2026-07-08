import { useEffect, useState } from "react";
import api from "../api/axiosConfig";

const initialForm = {
  callerName: "",
  phoneNumber: "",
  incidentType: "THEFT",
  description: "",
  location: "",
  latitude: "",
  longitude: "",
  policeStation: "",
  priority: "MEDIUM",
};

function Incidents() {
  const [incidents, setIncidents] = useState([]);
  const [formData, setFormData] = useState(initialForm);
  const [message, setMessage] = useState("");

  useEffect(() => {
    fetchIncidents();
  }, []);

  const fetchIncidents = async () => {
    const response = await api.get("/incidents");
    setIncidents(response.data);
  };

  const handleChange = (event) => {
    setFormData({
      ...formData,
      [event.target.name]: event.target.value,
    });
  };

  const handleCreateIncident = async (event) => {
    event.preventDefault();
    setMessage("");

    const payload = {
      ...formData,
      latitude: formData.latitude ? Number(formData.latitude) : null,
      longitude: formData.longitude ? Number(formData.longitude) : null,
    };

    try {
      await api.post("/incidents", payload);
      setFormData(initialForm);
      setMessage("Incident created successfully");
      fetchIncidents();
    } catch (error) {
      setMessage(error.response?.data?.message || "Failed to create incident");
    }
  };

  const updateStatus = async (id, status) => {
    try {
      await api.put(`/incidents/${id}/status?status=${status}`);
      fetchIncidents();
    } catch (error) {
      alert(error.response?.data?.message || "Failed to update status");
    }
  };

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-white border-b border-slate-200 px-6 py-4 flex justify-between items-center">
        <div>
          <h1 className="text-xl font-bold text-slate-900">Incident Management</h1>
          <p className="text-sm text-slate-500">Create and track emergency incidents</p>
        </div>

        <a href="/dashboard" className="text-blue-700 font-medium">
          Back to Dashboard
        </a>
      </header>

      <main className="p-6 grid grid-cols-1 lg:grid-cols-3 gap-6">
        <section className="bg-white rounded-lg shadow p-5">
          <h2 className="text-lg font-semibold text-slate-900 mb-4">
            Create Incident
          </h2>

          {message && (
            <div className="mb-4 rounded bg-blue-50 text-blue-700 px-3 py-2 text-sm">
              {message}
            </div>
          )}

          <form onSubmit={handleCreateIncident} className="space-y-3">
            <input
              name="callerName"
              value={formData.callerName}
              onChange={handleChange}
              placeholder="Caller name"
              className="w-full border rounded px-3 py-2"
              required
            />

            <input
              name="phoneNumber"
              value={formData.phoneNumber}
              onChange={handleChange}
              placeholder="Phone number"
              className="w-full border rounded px-3 py-2"
              required
            />

            <select
              name="incidentType"
              value={formData.incidentType}
              onChange={handleChange}
              className="w-full border rounded px-3 py-2"
            >
              <option>THEFT</option>
              <option>ACCIDENT</option>
              <option>FIRE</option>
              <option>MEDICAL</option>
              <option>WOMEN_SAFETY</option>
              <option>CYBER_CRIME</option>
              <option>DOMESTIC_VIOLENCE</option>
              <option>MISSING_PERSON</option>
              <option>TRAFFIC_VIOLATION</option>
              <option>ASSAULT</option>
              <option>OTHER</option>
            </select>

            <textarea
              name="description"
              value={formData.description}
              onChange={handleChange}
              placeholder="Description"
              className="w-full border rounded px-3 py-2"
              required
            />

            <input
              name="location"
              value={formData.location}
              onChange={handleChange}
              placeholder="Location"
              className="w-full border rounded px-3 py-2"
              required
            />

            <div className="grid grid-cols-2 gap-2">
              <input
                name="latitude"
                value={formData.latitude}
                onChange={handleChange}
                placeholder="Latitude"
                className="w-full border rounded px-3 py-2"
              />

              <input
                name="longitude"
                value={formData.longitude}
                onChange={handleChange}
                placeholder="Longitude"
                className="w-full border rounded px-3 py-2"
              />
            </div>

            <input
              name="policeStation"
              value={formData.policeStation}
              onChange={handleChange}
              placeholder="Police station"
              className="w-full border rounded px-3 py-2"
              required
            />

            <select
              name="priority"
              value={formData.priority}
              onChange={handleChange}
              className="w-full border rounded px-3 py-2"
            >
              <option>LOW</option>
              <option>MEDIUM</option>
              <option>HIGH</option>
              <option>CRITICAL</option>
            </select>

            <button
              type="submit"
              className="w-full bg-blue-700 text-white rounded py-2 font-medium hover:bg-blue-800"
            >
              Create Incident
            </button>
          </form>
        </section>

        <section className="lg:col-span-2 bg-white rounded-lg shadow">
          <div className="px-5 py-4 border-b">
            <h2 className="text-lg font-semibold text-slate-900">All Incidents</h2>
          </div>

          <div className="overflow-x-auto">
            <table className="w-full text-sm">
              <thead className="bg-slate-50">
                <tr>
                  <th className="text-left px-4 py-3">ID</th>
                  <th className="text-left px-4 py-3">Caller</th>
                  <th className="text-left px-4 py-3">Type</th>
                  <th className="text-left px-4 py-3">Priority</th>
                  <th className="text-left px-4 py-3">Status</th>
                  <th className="text-left px-4 py-3">Action</th>
                </tr>
              </thead>
              <tbody>
                {incidents.map((incident) => (
                  <tr key={incident.id} className="border-t">
                    <td className="px-4 py-3">{incident.id}</td>
                    <td className="px-4 py-3">{incident.callerName}</td>
                    <td className="px-4 py-3">{incident.incidentType}</td>
                    <td className="px-4 py-3">{incident.priority}</td>
                    <td className="px-4 py-3">{incident.status}</td>
                    <td className="px-4 py-3">
                      <select
                        value={incident.status}
                        onChange={(event) =>
                          updateStatus(incident.id, event.target.value)
                        }
                        className="border rounded px-2 py-1"
                      >
                        <option>OPEN</option>
                        <option>IN_PROGRESS</option>
                        <option>RESOLVED</option>
                        <option>CLOSED</option>
                      </select>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </section>
      </main>
    </div>
  );
}

export default Incidents;