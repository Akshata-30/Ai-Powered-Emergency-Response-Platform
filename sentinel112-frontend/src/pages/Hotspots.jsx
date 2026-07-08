import { useEffect, useState } from "react";
import api from "../api/axiosConfig";
import { MapContainer, TileLayer, Marker, Popup } from "react-leaflet";
import "leaflet/dist/leaflet.css";
import L from "leaflet";

const markerIcon = new L.Icon({
  iconUrl: "https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.9.4/images/marker-icon.png",
  iconRetinaUrl: "https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.9.4/images/marker-icon-2x.png",
  shadowUrl: "https://cdnjs.cloudflare.com/ajax/libs/leaflet/1.9.4/images/marker-shadow.png",
  iconSize: [25, 41],
  iconAnchor: [12, 41],
  popupAnchor: [1, -34],
  shadowSize: [41, 41],
});

function Hotspots() {
  const [hotspots, setHotspots] = useState([]);

  useEffect(() => {
    fetchHotspots();
  }, []);

  const fetchHotspots = async () => {
    const response = await api.get("/analytics/hotspots");
    setHotspots(response.data);
    console.log(response.data);
  };

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-white border-b border-slate-200 px-6 py-4 flex justify-between items-center">
        <div>
          <h1 className="text-xl font-bold text-slate-900">Crime Hotspots</h1>
          <p className="text-sm text-slate-500">
            Location-based incident clustering using latitude and longitude
          </p>
        </div>

        <a href="/dashboard" className="text-blue-700 font-medium">
          Back to Dashboard
        </a>
      </header>

      <main className="p-6 grid grid-cols-1 lg:grid-cols-3 gap-6">
        <section className="lg:col-span-2 bg-white rounded-lg shadow p-4">
          <div className="h-[520px] rounded overflow-hidden">
            <MapContainer
              center={[15.4909, 73.8278]}
              zoom={11}
              className="h-full w-full"
            >
              <TileLayer
                attribution="&copy; OpenStreetMap contributors"
                url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
              />

              {hotspots.map((spot, index) => (
                <Marker
                  key={`${spot.location}-${index}`}
                  position={[spot.latitude, spot.longitude]}
                  icon={markerIcon}
                >
                  <Popup>
                    <strong>{spot.location}</strong>
                    <br />
                    Incidents: {spot.incidentCount}
                  </Popup>
                </Marker>
              ))}
            </MapContainer>
          </div>
        </section>

        <section className="bg-white rounded-lg shadow">
          <div className="px-5 py-4 border-b">
            <h2 className="font-semibold text-slate-900">Top Hotspots</h2>
          </div>

          <div className="divide-y">
            {hotspots.map((spot, index) => (
              <div key={`${spot.location}-list-${index}`} className="p-4">
                <p className="font-medium text-slate-900">{spot.location}</p>
                <p className="text-sm text-slate-500">
                  {spot.latitude}, {spot.longitude}
                </p>
                <p className="text-sm font-semibold text-red-600">
                  {spot.incidentCount} incidents
                </p>
              </div>
            ))}
          </div>
        </section>
      </main>
    </div>
  );
}

export default Hotspots;