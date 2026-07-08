import { useEffect, useState } from "react";
import api from "../api/axiosConfig";

function Dashboard() {
  const [incidents, setIncidents] = useState([]);
  const name = localStorage.getItem("name");
  const role = localStorage.getItem("role");

  useEffect(() => {
    fetchIncidents();
  }, []);

  const fetchIncidents = async () => {
    try {
      const response = await api.get("/incidents");
      setIncidents(response.data);
    } catch (error) {
      console.error("Failed to fetch incidents", error);
    }
  };

  const totalIncidents = incidents.length;
  const openIncidents = incidents.filter((item) => item.status === "OPEN").length;
  const highPriority = incidents.filter(
    (item) => item.priority === "HIGH" || item.priority === "CRITICAL"
  ).length;
  const resolvedIncidents = incidents.filter(
    (item) => item.status === "RESOLVED" || item.status === "CLOSED"
  ).length;

  const handleLogout = () => {
    localStorage.clear();
    window.location.href = "/login";
  };

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-white border-b border-slate-200 px-6 py-4 flex justify-between items-center">
        <div>
          <h1 className="text-xl font-bold text-slate-900">Sentinel 112</h1>
          <p className="text-sm text-slate-500">
            Welcome, {name} | Role: {role}
          </p>
        </div>

        <div className="flex gap-3">
          <a
            href="/incidents"
            className="bg-blue-700 text-white px-4 py-2 rounded hover:bg-blue-800"
          >
            Incidents
          </a>
            <a
            href="/analytics"
            className="bg-emerald-700 text-white px-4 py-2 rounded hover:bg-emerald-800"
            >
            Analytics
            </a>
            <a
            href="/hotspots"
            className="bg-red-700 text-white px-4 py-2 rounded hover:bg-red-800"
            >
            Hotspots
            </a>

            <a
            href="/ai-analysis"
            className="bg-purple-700 text-white px-4 py-2 rounded hover:bg-purple-800"
            >
            AI Analysis
            </a>

          <button
            onClick={handleLogout}
            className="bg-slate-900 text-white px-4 py-2 rounded hover:bg-slate-700"
          >
            Logout
          </button>
        </div>
      </header>

      <main className="p-6">
        <h2 className="text-2xl font-bold text-slate-900 mb-6">
          Emergency Response Dashboard
        </h2>

        <div className="grid grid-cols-1 md:grid-cols-4 gap-4 mb-8">
          <div className="bg-white rounded-lg shadow p-5">
            <p className="text-sm text-slate-500">Total Incidents</p>
            <h3 className="text-3xl font-bold text-slate-900">{totalIncidents}</h3>
          </div>

          <div className="bg-white rounded-lg shadow p-5">
            <p className="text-sm text-slate-500">Open Incidents</p>
            <h3 className="text-3xl font-bold text-orange-600">{openIncidents}</h3>
          </div>

          <div className="bg-white rounded-lg shadow p-5">
            <p className="text-sm text-slate-500">High Priority</p>
            <h3 className="text-3xl font-bold text-red-600">{highPriority}</h3>
          </div>

          <div className="bg-white rounded-lg shadow p-5">
            <p className="text-sm text-slate-500">Resolved/Closed</p>
            <h3 className="text-3xl font-bold text-green-600">{resolvedIncidents}</h3>
          </div>
        </div>

        <div className="bg-white rounded-lg shadow">
          <div className="px-5 py-4 border-b border-slate-200">
            <h3 className="font-semibold text-slate-900">Recent Incidents</h3>
          </div>

          <div className="overflow-x-auto">
            <table className="w-full text-sm">
              <thead className="bg-slate-50">
                <tr>
                  <th className="text-left px-5 py-3">ID</th>
                  <th className="text-left px-5 py-3">Caller</th>
                  <th className="text-left px-5 py-3">Type</th>
                  <th className="text-left px-5 py-3">Priority</th>
                  <th className="text-left px-5 py-3">Status</th>
                  <th className="text-left px-5 py-3">Station</th>
                </tr>
              </thead>

              <tbody>
                {incidents.slice(0, 8).map((incident) => (
                  <tr key={incident.id} className="border-t border-slate-100">
                    <td className="px-5 py-3">{incident.id}</td>
                    <td className="px-5 py-3">{incident.callerName}</td>
                    <td className="px-5 py-3">{incident.incidentType}</td>
                    <td className="px-5 py-3">{incident.priority}</td>
                    <td className="px-5 py-3">{incident.status}</td>
                    <td className="px-5 py-3">{incident.policeStation}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        </div>
      </main>
    </div>
  );
}

export default Dashboard;