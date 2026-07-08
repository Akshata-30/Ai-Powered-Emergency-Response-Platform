import { useEffect, useState } from "react";
import api from "../api/axiosConfig";
import {
  BarChart,
  Bar,
  XAxis,
  YAxis,
  Tooltip,
  ResponsiveContainer,
  PieChart,
  Pie,
  Cell,
} from "recharts";

const COLORS = ["#2563eb", "#dc2626", "#16a34a", "#f97316", "#7c3aed"];

function Analytics() {
  const [typeData, setTypeData] = useState([]);
  const [statusData, setStatusData] = useState([]);
  const [priorityData, setPriorityData] = useState([]);
  const [stationData, setStationData] = useState([]);

  useEffect(() => {
    fetchAnalytics();
  }, []);

  const fetchAnalytics = async () => {
    const [typeRes, statusRes, priorityRes, stationRes] = await Promise.all([
      api.get("/analytics/count-by-type"),
      api.get("/analytics/count-by-status"),
      api.get("/analytics/count-by-priority"),
      api.get("/analytics/station-workload"),
    ]);

    setTypeData(typeRes.data);
    setStatusData(statusRes.data);
    setPriorityData(priorityRes.data);
    setStationData(stationRes.data);
  };

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-white border-b border-slate-200 px-6 py-4 flex justify-between items-center">
        <div>
          <h1 className="text-xl font-bold text-slate-900">Analytics</h1>
          <p className="text-sm text-slate-500">
            Crime trends, workload, priority and status analysis
          </p>
        </div>

        <a href="/dashboard" className="text-blue-700 font-medium">
          Back to Dashboard
        </a>
      </header>

      <main className="p-6 grid grid-cols-1 lg:grid-cols-2 gap-6">
        <section className="bg-white rounded-lg shadow p-5">
          <h2 className="font-semibold text-slate-900 mb-4">
            Incidents By Type
          </h2>
          <div className="h-72">
            <ResponsiveContainer width="100%" height="100%">
              <BarChart data={typeData}>
                <XAxis dataKey="label" />
                <YAxis />
                <Tooltip />
                <Bar dataKey="count" fill="#2563eb" />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </section>

        <section className="bg-white rounded-lg shadow p-5">
          <h2 className="font-semibold text-slate-900 mb-4">
            Incidents By Status
          </h2>
          <div className="h-72">
            <ResponsiveContainer width="100%" height="100%">
              <PieChart>
                <Pie
                  data={statusData}
                  dataKey="count"
                  nameKey="label"
                  outerRadius={100}
                  label
                >
                  {statusData.map((entry, index) => (
                    <Cell
                      key={entry.label}
                      fill={COLORS[index % COLORS.length]}
                    />
                  ))}
                </Pie>
                <Tooltip />
              </PieChart>
            </ResponsiveContainer>
          </div>
        </section>

        <section className="bg-white rounded-lg shadow p-5">
          <h2 className="font-semibold text-slate-900 mb-4">
            Incidents By Priority
          </h2>
          <div className="h-72">
            <ResponsiveContainer width="100%" height="100%">
              <BarChart data={priorityData}>
                <XAxis dataKey="label" />
                <YAxis />
                <Tooltip />
                <Bar dataKey="count" fill="#dc2626" />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </section>

        <section className="bg-white rounded-lg shadow p-5">
          <h2 className="font-semibold text-slate-900 mb-4">
            Station Workload
          </h2>
          <div className="h-72">
            <ResponsiveContainer width="100%" height="100%">
              <BarChart data={stationData}>
                <XAxis dataKey="label" />
                <YAxis />
                <Tooltip />
                <Bar dataKey="count" fill="#16a34a" />
              </BarChart>
            </ResponsiveContainer>
          </div>
        </section>
      </main>
    </div>
  );
}

export default Analytics;