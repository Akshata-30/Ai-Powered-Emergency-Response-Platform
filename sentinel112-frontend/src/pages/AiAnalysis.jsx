import { useState } from "react";
import api from "../api/axiosConfig";

function AiAnalysis() {
  const [transcript, setTranscript] = useState("");
  const [result, setResult] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const analyzeCall = async (event) => {
    event.preventDefault();
    setError("");
    setResult(null);
    setLoading(true);

    try {
      const response = await api.post("/ai/analyze-call", {
        transcript,
      });

      setResult(response.data);
    } catch (error) {
    console.log("AI API error status:", error.response?.status);
    console.log("AI API error data:", error.response?.data);
    console.log("Stored role:", localStorage.getItem("role"));
    console.log("Stored token:", localStorage.getItem("token"));
    setError(error.response?.data?.message || "AI analysis failed");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen bg-slate-100">
      <header className="bg-white border-b border-slate-200 px-6 py-4 flex justify-between items-center">
        <div>
          <h1 className="text-xl font-bold text-slate-900">AI Call Analysis</h1>
          <p className="text-sm text-slate-500">
            Analyze emergency call transcripts using Gemini AI
          </p>
        </div>

        <a href="/dashboard" className="text-blue-700 font-medium">
          Back to Dashboard
        </a>
      </header>

      <main className="p-6 grid grid-cols-1 lg:grid-cols-2 gap-6">
        <section className="bg-white rounded-lg shadow p-5">
          <h2 className="text-lg font-semibold text-slate-900 mb-4">
            Emergency Call Transcript
          </h2>

          {error && (
            <div className="mb-4 rounded bg-red-50 text-red-700 px-3 py-2 text-sm">
              {error}
            </div>
          )}

          <form onSubmit={analyzeCall} className="space-y-4">
            <textarea
              value={transcript}
              onChange={(event) => setTranscript(event.target.value)}
              rows="12"
              placeholder="Paste emergency call transcript here..."
              className="w-full border border-slate-300 rounded px-3 py-2 outline-none focus:ring-2 focus:ring-blue-500"
              required
            />

            <button
              type="submit"
              disabled={loading}
              className="bg-blue-700 text-white px-5 py-2 rounded font-medium hover:bg-blue-800 disabled:bg-slate-400"
            >
              {loading ? "Analyzing..." : "Analyze Call"}
            </button>
          </form>
        </section>

        <section className="bg-white rounded-lg shadow p-5">
          <h2 className="text-lg font-semibold text-slate-900 mb-4">
            AI Result
          </h2>

          {!result && (
            <p className="text-slate-500 text-sm">
              Submit a transcript to generate incident type, priority, risk flags,
              summary, and SOP actions.
            </p>
          )}

          {result && (
            <div className="space-y-5">
              <div className="grid grid-cols-2 gap-4">
                <div className="bg-slate-50 rounded p-4">
                  <p className="text-sm text-slate-500">Incident Type</p>
                  <p className="font-bold text-slate-900">{result.incidentType}</p>
                </div>

                <div className="bg-slate-50 rounded p-4">
                  <p className="text-sm text-slate-500">Priority</p>
                  <p className="font-bold text-red-600">{result.priority}</p>
                </div>
              </div>

              <div>
                <h3 className="font-semibold text-slate-900 mb-1">Summary</h3>
                <p className="text-slate-700">{result.summary}</p>
              </div>

              <div>
                <h3 className="font-semibold text-slate-900 mb-2">Risk Flags</h3>
                <ul className="list-disc pl-5 text-slate-700 space-y-1">
                  {result.riskFlags?.map((flag, index) => (
                    <li key={index}>{flag}</li>
                  ))}
                </ul>
              </div>

              <div>
                <h3 className="font-semibold text-slate-900 mb-2">SOP Actions</h3>
                <ul className="list-disc pl-5 text-slate-700 space-y-1">
                  {result.sopActions?.map((action, index) => (
                    <li key={index}>{action}</li>
                  ))}
                </ul>
              </div>
            </div>
          )}
        </section>
      </main>
    </div>
  );
}

export default AiAnalysis;