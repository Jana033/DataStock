import React, { useEffect, useState, useMemo } from "react";
import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  Tooltip,
  CartesianGrid,
  ResponsiveContainer,
} from "recharts";
import ChartService from "../service/ChartService";
import { useNavigate } from "react-router-dom";

const Chart = () => {
  const [data, setData] = useState([]);
  const [symbol, setSymbol] = useState("BTC");
  const [year, setYear] = useState(new Date().getFullYear());
  const [loading, setLoading] = useState(false);
  const [viewMode, setViewMode] = useState("daily");
  const [dataType, setDataType] = useState("price"); 

  const navigate = useNavigate();                 

  const fetchData = async () => {
    try {
      setLoading(true);

      if (dataType === "price") {
       
        if (viewMode === "yearly") {
          const currentYear = new Date().getFullYear();
          const firstYear = currentYear - 9;

          const promises = [];
          for (let y = firstYear; y <= currentYear; y++) {
            promises.push(ChartService.getCurrencyPricesForYear(symbol, y));
          }

          const results = await Promise.all(promises);
          const merged = results.flat();
          setData(merged);
        } else {
          const result = await ChartService.getCurrencyPricesForYear(
            symbol,
            year
          );
          setData(result);
        }
      } else if (dataType === "return") {
        
        const result = await ChartService.getDailyReturns(symbol);
        setData(result);
      }
    } catch (err) {
      console.error(err);
      alert("Error while loading chart data");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, [symbol, year, viewMode, dataType]);

  const aggregatedData = useMemo(() => {
    
    if (dataType === "return") {
      return data;
    }

    
    if (viewMode === "daily") {
      return data;
    }

    
    const map = new Map();

    data.forEach((item) => {
      const d = new Date(item.date);
      const y = d.getFullYear();
      const m = d.getMonth() + 1;

      const price = Number(item.closePrice);
      if (Number.isNaN(price)) return;

      let key;
      let label;

      if (viewMode === "monthly") {
        const mm = String(m).padStart(2, "0");
        key = `${y}-${mm}`;
        label = key;
      } else if (viewMode === "yearly") {
        key = `${y}`;
        label = `${y}`;
      }

      if (!key) return;

      const existing = map.get(key) || {
        date: label,
        sum: 0,
        count: 0,
      };

      existing.sum += price;
      existing.count += 1;
      map.set(key, existing);
    });

    const result = Array.from(map.values())
      .map((entry) => {
        const avg = entry.sum / entry.count;
        const rounded = Math.round(avg * 100) / 100;

        return {
          date: entry.date,
          closePrice: rounded,
        };
      })
      .sort((a, b) => (a.date > b.date ? 1 : -1));

    return result;
  }, [data, viewMode, dataType]);

  const titleYearPart =
    dataType === "price"
      ? viewMode === "yearly"
        ? "all years (last 10)"
        : year
      : "daily returns";

  const dataLabel = dataType === "price" ? "Price" : "Daily return (%)";

  return (
    <div style={{ padding: "2rem" }}>
      <h2>
        {dataLabel} chart for {symbol} – {titleYearPart}
      </h2>

      <div style={{ marginBottom: "1rem" }}>
      <button
        onClick={() => navigate("/TechnicalAnalysisPage")}
        style={{
          padding: "0.5rem 1rem",
          borderRadius: "999px",
          border: "1px solid #ccc",
          background: "white",
          cursor: "pointer",
        }}
      >
        Open technical analysis
      </button>
    </div>

      <div
        style={{
          marginBottom: "1rem",
          display: "flex",
          gap: "1rem",
          flexWrap: "wrap",
        }}
      >
        <div>
          <label>Value (symbol): </label>
          <input
            value={symbol}
            onChange={(e) => setSymbol(e.target.value.toUpperCase())}
          />
        </div>

        <div>
          <label>Year: </label>
          <input
            type="number"
            value={year}
            disabled={viewMode === "yearly" || dataType === "return"}
            onChange={(e) => setYear(Number(e.target.value))}
          />
        </div>

        <div>
          <label>Resolution: </label>
          <select
            value={viewMode}
            onChange={(e) => setViewMode(e.target.value)}
            disabled={dataType === "return"} 
          >
            <option value="daily">Daily</option>
            <option value="monthly">Monthly</option>
            <option value="yearly">Yearly</option>
          </select>
        </div>
      </div>

      {loading ? (
        <p>Loading...</p>
      ) : (
        <>
          <ResponsiveContainer width="100%" height={400}>
            <LineChart
              data={aggregatedData}
              key={`${symbol}-${year}-${viewMode}-${dataType}`}
            >
              <CartesianGrid strokeDasharray="3 3" />
              <XAxis dataKey="date" />
              <YAxis
                tickFormatter={(v) =>
                  typeof v === "number" ? v.toFixed(2) : v
                }
              />
              <Tooltip formatter={(value) => {
                const num = Number(value);
                if (Number.isNaN(num)) return value;

                return dataType === "price"
                  ? num.toFixed(2)
                  : `${num.toFixed(2)}%`;
              }} />
              <Line
                type="monotone"
                dataKey={dataType === "price" ? "closePrice" : "dailyReturn"}
                dot={false}
                strokeWidth={2}
                stroke="#00792eff"
              />
            </LineChart>
          </ResponsiveContainer>

          <div
            style={{
              display: "flex",
              justifyContent: "center",
              marginTop: "1.5rem",
            }}
          >
            <div
              style={{
                display: "inline-flex",
                borderRadius: "999px",
                border: "1px solid #ccc",
                overflow: "hidden",
              }}
            >
              <button
                onClick={() => setDataType("price")}
                style={{
                  padding: "0.5rem 1.5rem",
                  cursor: "pointer",
                  backgroundColor:
                    dataType === "price" ? "#00792eff" : "white",
                  color: dataType === "price" ? "white" : "black",
                  border: "none",
                }}
              >
                Prices
              </button>

              <button
                onClick={() => setDataType("return")}
                style={{
                  padding: "0.5rem 1.5rem",
                  cursor: "pointer",
                  borderLeft: "1px solid #ccc",
                  backgroundColor:
                    dataType === "return" ? "#00792eff" : "white",
                  color: dataType === "return" ? "white" : "black",
                  border: "none",
                }}
              >
                Daily returns
              </button>
            </div>
          </div>
        </>
      )}
    </div>
  );
};

export default Chart;
