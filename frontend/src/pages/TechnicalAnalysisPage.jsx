import React, { useEffect, useState } from "react";
import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  Tooltip,
  CartesianGrid,
  ResponsiveContainer,
  Legend,
  ReferenceArea,
} from "recharts";
import TechnicalChartService from "../service/TechnicalChartService";
import { useNavigate } from "react-router-dom";

const TechnicalAnalysisPage = () => {
  const [symbol, setSymbol] = useState("BTC");
  const [timeframe, setTimeframe] = useState("daily"); 
  const [data, setData] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const [showSma20, setShowSma20] = useState(true);
  const [showSma50, setShowSma50] = useState(true);
  const [showEma20, setShowEma20] = useState(false);
  const [showEma50, setShowEma50] = useState(false);
  const [showWma20, setShowWma20] = useState(false);
  const [showBollinger, setShowBollinger] = useState(true);

  const [showRsi, setShowRsi] = useState(true);
  const [showStoch, setShowStoch] = useState(true);
  const [showMacd, setShowMacd] = useState(true);
  const [showAdx, setShowAdx] = useState(true);
  const [showCci, setShowCci] = useState(true);
  const [showVolumeMa, setShowVolumeMa] = useState(true);

  const [highlightRsiZones, setHighlightRsiZones] = useState(false);
  const [highlightStochZones, setHighlightStochZones] = useState(false);

  const navigate = useNavigate();

  const loadData = async () => {
    try {
      setLoading(true);
      setError(null);

      let response;
      if (timeframe === "daily") {
        response = await TechnicalChartService.getDaily(symbol);
      } else if (timeframe === "weekly") {
        response = await TechnicalChartService.getWeekly(symbol);
      } else {
        response = await TechnicalChartService.getMonthly(symbol);
      }

      setData(response || []);
    } catch (e) {
      console.error(e);
      setError("Failed to load technical analysis data.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadData();
  }, [symbol, timeframe]);

  const titleTimeframe =
    timeframe === "daily"
      ? "Daily"
      : timeframe === "weekly"
      ? "Weekly"
      : "Monthly";

  const fmt = (v) => {
    if (v === null || v === undefined) return "-";
    if (typeof v !== "number") return v;
    return v.toFixed(2);
  };

  const lastRows =
    data.length > 20 ? data.slice(data.length - 20, data.length) : data;

  const getSignalColor = (signal) => {
    if (!signal) return "#666";
    switch (signal) {
      case "BUY":
        return "#2e7d32"; 
      case "SELL":
        return "#c62828"; 
      case "HOLD":
      default:
        return "#757575"; 
    }
  };

  return (
    <div style={{ padding: "2rem", maxWidth: "1200px", margin: "0 auto" }}>
      <div
        style={{
          display: "flex",
          justifyContent: "space-between",
          gap: "1rem",
          alignItems: "center",
          marginBottom: "1.5rem",
        }}
      >
        <h2 style={{ margin: 0 }}>
          Technical analysis – {symbol} ({titleTimeframe})
        </h2>

        <button
          onClick={() => navigate("/chart")}
          style={{
            padding: "0.5rem 1rem",
            borderRadius: "999px",
            border: "1px solid #ccc",
            background: "white",
            cursor: "pointer",
          }}
        >
          ← Back to main chart
        </button>
      </div>

      <div
        style={{
          display: "flex",
          flexWrap: "wrap",
          gap: "1.5rem",
          marginBottom: "1.5rem",
        }}
      >
        <div>
          <label style={{ fontSize: 14, display: "block", marginBottom: 4 }}>
            Symbol
          </label>
          <input
            value={symbol}
            onChange={(e) => setSymbol(e.target.value.toUpperCase())}
            style={{
              padding: "0.4rem 0.6rem",
              borderRadius: 4,
              border: "1px solid #ccc",
            }}
          />
        </div>

        <div>
          <label style={{ fontSize: 14, display: "block", marginBottom: 4 }}>
            Timeframe
          </label>
          <div
            style={{
              display: "inline-flex",
              borderRadius: "999px",
              border: "1px solid #ccc",
              overflow: "hidden",
            }}
          >
            <button
              onClick={() => setTimeframe("daily")}
              style={{
                padding: "0.5rem 1.2rem",
                border: "none",
                cursor: "pointer",
                backgroundColor:
                  timeframe === "daily" ? "#00792e" : "transparent",
                color: timeframe === "daily" ? "white" : "black",
              }}
            >
              Daily
            </button>
            <button
              onClick={() => setTimeframe("weekly")}
              style={{
                padding: "0.5rem 1.2rem",
                borderLeft: "1px solid #ccc",
                borderRight: "1px solid #ccc",
                cursor: "pointer",
                backgroundColor:
                  timeframe === "weekly" ? "#00792e" : "transparent",
                color: timeframe === "weekly" ? "white" : "black",
              }}
            >
              Weekly
            </button>
            <button
              onClick={() => setTimeframe("monthly")}
              style={{
                padding: "0.5rem 1.2rem",
                border: "none",
                cursor: "pointer",
                backgroundColor:
                  timeframe === "monthly" ? "#00792e" : "transparent",
                color: timeframe === "monthly" ? "white" : "black",
              }}
            >
              Monthly
            </button>
          </div>
        </div>
      </div>

      {/* Indicator toggles */}
      <div
        style={{
          display: "flex",
          flexWrap: "wrap",
          gap: "2rem",
          marginBottom: "1.5rem",
          fontSize: 14,
        }}
      >
        <div>
          <div style={{ fontWeight: 600, marginBottom: 4 }}>
            Price overlays (MA + Bands)
          </div>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showSma20}
              onChange={() => setShowSma20((v) => !v)}
            />{" "}
            SMA 20
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showSma50}
              onChange={() => setShowSma50((v) => !v)}
            />{" "}
            SMA 50
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showEma20}
              onChange={() => setShowEma20((v) => !v)}
            />{" "}
            EMA 20
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showEma50}
              onChange={() => setShowEma50((v) => !v)}
            />{" "}
            EMA 50
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showWma20}
              onChange={() => setShowWma20((v) => !v)}
            />{" "}
            WMA 20
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showBollinger}
              onChange={() => setShowBollinger((v) => !v)}
            />{" "}
            Bollinger Bands
          </label>
        </div>

        <div>
          <div style={{ fontWeight: 600, marginBottom: 4 }}>Oscillators</div>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showRsi}
              onChange={() => setShowRsi((v) => !v)}
            />{" "}
            RSI 14
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showStoch}
              onChange={() => setShowStoch((v) => !v)}
            />{" "}
            Stochastic (%K / %D)
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showMacd}
              onChange={() => setShowMacd((v) => !v)}
            />{" "}
            MACD (12,26,9)
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showAdx}
              onChange={() => setShowAdx((v) => !v)}
            />{" "}
            ADX 14
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showCci}
              onChange={() => setShowCci((v) => !v)}
            />{" "}
            CCI 20
          </label>
          <label style={{ display: "block" }}>
            <input
              type="checkbox"
              checked={showVolumeMa}
              onChange={() => setShowVolumeMa((v) => !v)}
            />{" "}
            Volume MA 20
          </label>
        </div>
      </div>

      {loading ? (
        <p>Loading technical data...</p>
      ) : error ? (
        <p style={{ color: "red" }}>{error}</p>
      ) : data.length === 0 ? (
        <p>No data available.</p>
      ) : (
        <>
          {/* === MAIN PRICE PANEL === */}
          <div
            style={{
              background: "white",
              borderRadius: 8,
              padding: "1rem",
              boxShadow: "0 2px 6px rgba(0,0,0,0.05)",
              marginBottom: "1.5rem",
            }}
          >
            <h3 style={{ marginTop: 0, marginBottom: "0.5rem" }}>
              Price & Moving Averages
            </h3>
            <ResponsiveContainer width="100%" height={350}>
              <LineChart data={data}>
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis dataKey="date" />
                <YAxis
                  tickFormatter={(v) =>
                    typeof v === "number" ? v.toFixed(2) : v
                  }
                />
                <Tooltip
                  formatter={(value) => {
                    const num = Number(value);
                    if (Number.isNaN(num)) return value;
                    return num.toFixed(2);
                  }}
                />
                <Legend />
                <Line
                  type="monotone"
                  dataKey="closePrice"
                  name="Close"
                  stroke="#111210"
                  dot={false}
                />
                {showSma20 && (
                  <Line
                    type="monotone"
                    dataKey="sma20"
                    name="SMA 20"
                    stroke="#00792e"
                    dot={false}
                  />
                )}
                {showSma50 && (
                  <Line
                    type="monotone"
                    dataKey="sma50"
                    name="SMA 50"
                    stroke="#c2185b"
                    dot={false}
                  />
                )}
                {showEma20 && (
                  <Line
                    type="monotone"
                    dataKey="ema20"
                    name="EMA 20"
                    stroke="#0288d1"
                    dot={false}
                  />
                )}
                {showEma50 && (
                  <Line
                    type="monotone"
                    dataKey="ema50"
                    name="EMA 50"
                    stroke="#7b1fa2"
                    dot={false}
                  />
                )}
                {showWma20 && (
                  <Line
                    type="monotone"
                    dataKey="wma20"
                    name="WMA 20"
                    stroke="#ff9800"
                    dot={false}
                  />
                )}
                {showBollinger && (
                  <>
                    <Line
                      type="monotone"
                      dataKey="bollingerUpper"
                      name="Bollinger Upper"
                      stroke="#9e9e9e"
                      dot={false}
                      strokeDasharray="4 4"
                    />
                    <Line
                      type="monotone"
                      dataKey="bollingerLower"
                      name="Bollinger Lower"
                      stroke="#9e9e9e"
                      dot={false}
                      strokeDasharray="4 4"
                    />
                  </>
                )}
              </LineChart>
            </ResponsiveContainer>
          </div>

          {/* === RSI + Stochastic PANEL === */}
          {(showRsi || showStoch) && (
            <div
              style={{
                background: "white",
                borderRadius: 8,
                padding: "1rem",
                boxShadow: "0 2px 6px rgba(0,0,0,0.05)",
                marginBottom: "1.5rem",
              }}
            >
              {/* HEADER + локални toggles за highlight */}
              <div
                style={{
                  display: "flex",
                  justifyContent: "space-between",
                  alignItems: "center",
                  marginBottom: "0.5rem",
                }}
              >
                <h3 style={{ margin: 0 }}>RSI & Stochastic</h3>

                <div
                  style={{
                    display: "flex",
                    gap: "1rem",
                    alignItems: "center",
                    fontSize: 14,
                  }}
                >
                  <label style={{ cursor: "pointer" }}>
                    <input
                      type="checkbox"
                      checked={highlightRsiZones}
                      onChange={() => setHighlightRsiZones((v) => !v)}
                      style={{ marginRight: 6 }}
                    />
                    Highlight RSI (30 / 70)
                  </label>

                  <label style={{ cursor: "pointer" }}>
                    <input
                      type="checkbox"
                      checked={highlightStochZones}
                      onChange={() => setHighlightStochZones((v) => !v)}
                      style={{ marginRight: 6 }}
                    />
                    Highlight Stoch (20 / 80)
                  </label>
                </div>
              </div>

              <ResponsiveContainer width="100%" height={220}>
                <LineChart data={data}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="date" />
                  <YAxis domain={[0, 100]} />
                  <Tooltip
                    formatter={(value) => {
                      const num = Number(value);
                      if (Number.isNaN(num)) return value;
                      return num.toFixed(2);
                    }}
                  />
                  <Legend />

                  {/* RSI зони (0–30 и 70–100) */}
                  {highlightRsiZones && (
                    <>
                      <ReferenceArea
                        y1={0}
                        y2={30}
                        fill="#4caf50"
                        fillOpacity={0.12}
                      />
                      <ReferenceArea
                        y1={70}
                        y2={100}
                        fill="#f44336"
                        fillOpacity={0.12}
                      />
                    </>
                  )}

                  {/* Stoch зони (0–20 и 80–100) */}
                  {highlightStochZones && (
                    <>
                      <ReferenceArea
                        y1={0}
                        y2={20}
                        fill="#66bb6a"
                        fillOpacity={0.1}
                      />
                      <ReferenceArea
                        y1={80}
                        y2={100}
                        fill="#ef5350"
                        fillOpacity={0.1}
                      />
                    </>
                  )}

                  {showRsi && (
                    <Line
                      type="monotone"
                      dataKey="rsi14"
                      name="RSI 14"
                      stroke="#00792e"
                      dot={false}
                    />
                  )}

                  {showStoch && (
                    <>
                      <Line
                        type="monotone"
                        dataKey="stochasticK"
                        name="%K"
                        stroke="#ff9800"
                        dot={false}
                      />
                      <Line
                        type="monotone"
                        dataKey="stochasticD"
                        name="%D"
                        stroke="#0288d1"
                        dot={false}
                      />
                    </>
                  )}
                </LineChart>
              </ResponsiveContainer>
            </div>
          )}

          {/* === MACD PANEL === */}
          {showMacd && (
            <div
              style={{
                background: "white",
                borderRadius: 8,
                padding: "1rem",
                boxShadow: "0 2px 6px rgba(0,0,0,0.05)",
                marginBottom: "1.5rem",
              }}
            >
              <h3 style={{ marginTop: 0, marginBottom: "0.5rem" }}>MACD</h3>
              <ResponsiveContainer width="100%" height={220}>
                <LineChart data={data}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="date" />
                  <YAxis />
                  <Tooltip
                    formatter={(value) => {
                      const num = Number(value);
                      if (Number.isNaN(num)) return value;
                      return num.toFixed(2);
                    }}
                  />
                  <Legend />
                  <Line
                    type="monotone"
                    dataKey="macd"
                    name="MACD"
                    stroke="#00792e"
                    dot={false}
                  />
                  <Line
                    type="monotone"
                    dataKey="macdSignal"
                    name="Signal"
                    stroke="#c2185b"
                    dot={false}
                  />
                </LineChart>
              </ResponsiveContainer>
            </div>
          )}

          {/* === ADX PANEL === */}
          {showAdx && (
            <div
              style={{
                background: "white",
                borderRadius: 8,
                padding: "1rem",
                boxShadow: "0 2px 6px rgba(0,0,0,0.05)",
                marginBottom: "1.5rem",
              }}
            >
              <h3 style={{ marginTop: 0, marginBottom: "0.5rem" }}>ADX 14</h3>
              <ResponsiveContainer width="100%" height={200}>
                <LineChart data={data}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="date" />
                  <YAxis />
                  <Tooltip
                    formatter={(value) => {
                      const num = Number(value);
                      if (Number.isNaN(num)) return value;
                      return num.toFixed(2);
                    }}
                  />
                  <Legend />
                  <Line
                    type="monotone"
                    dataKey="adx14"
                    name="ADX 14"
                    stroke="#7b1fa2"
                    dot={false}
                  />
                </LineChart>
              </ResponsiveContainer>
            </div>
          )}

          {/* === CCI + Volume MA PANEL === */}
          {(showCci || showVolumeMa) && (
            <div
              style={{
                background: "white",
                borderRadius: 8,
                padding: "1rem",
                boxShadow: "0 2px 6px rgba(0,0,0,0.05)",
                marginBottom: "1.5rem",
              }}
            >
              <h3 style={{ marginTop: 0, marginBottom: "0.5rem" }}>
                CCI & Volume MA
              </h3>
              <ResponsiveContainer width="100%" height={220}>
                <LineChart data={data}>
                  <CartesianGrid strokeDasharray="3 3" />
                  <XAxis dataKey="date" />
                  <YAxis yAxisId="left" />
                  <YAxis yAxisId="right" orientation="right" />
                  <Tooltip
                    formatter={(value) => {
                      const num = Number(value);
                      if (Number.isNaN(num)) return value;
                      return num.toFixed(2);
                    }}
                  />
                  <Legend />
                  {showCci && (
                    <Line
                      yAxisId="left"
                      type="monotone"
                      dataKey="cci"
                      name="CCI 20"
                      stroke="#c2185b"
                      dot={false}
                    />
                  )}
                  {showVolumeMa && (
                    <Line
                      yAxisId="right"
                      type="monotone"
                      dataKey="volumeMa20"
                      name="Volume MA 20"
                      stroke="#0288d1"
                      dot={false}
                    />
                  )}
                </LineChart>
              </ResponsiveContainer>
            </div>
          )}

          {/* === SIGNALS TABLE – само Date + Signal === */}
          <div
            style={{
              background: "white",
              borderRadius: 8,
              padding: "1rem",
              boxShadow: "0 2px 6px rgba(0,0,0,0.05)",
              marginBottom: "1.5rem",
            }}
          >
            <h3 style={{ marginTop: 0, marginBottom: "0.75rem" }}>
              Latest signals (last {lastRows.length} rows)
            </h3>
            <div style={{ overflowX: "auto" }}>
              <table
                style={{
                  width: "100%",
                  borderCollapse: "collapse",
                  fontSize: 13,
                }}
              >
                <thead>
                  <tr
                    style={{
                      borderBottom: "1px solid #e0e0e0",
                      background: "#fafafa",
                    }}
                  >
                    <th style={{ padding: "0.5rem", textAlign: "left" }}>
                      Date
                    </th>
                    <th style={{ padding: "0.5rem", textAlign: "right" }}>
                      Signal
                    </th>
                  </tr>
                </thead>
                <tbody>
                  {lastRows.map((row, idx) => (
                    <tr
                      key={`${row.date}-${idx}`}
                      style={{
                        borderBottom: "1px solid #f0f0f0",
                      }}
                    >
                      <td style={{ padding: "0.4rem" }}>{row.date}</td>
                      <td
                        style={{
                          padding: "0.4rem",
                          textAlign: "right",
                          fontWeight: 600,
                          color: getSignalColor(row.signal),
                        }}
                      >
                        {row.signal || "-"}
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>
        </>
      )}
    </div>
  );
};

export default TechnicalAnalysisPage;
