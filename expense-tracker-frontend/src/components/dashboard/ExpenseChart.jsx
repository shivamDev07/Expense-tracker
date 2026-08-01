import {
  ResponsiveContainer,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip
} from "recharts";

import { useState, useEffect } from "react";
import { getMonthlyExpenses } from "../../service/dashboardService";

const ExpenseChart = () => {

  // ✅ State yahan aayegi
  const [data, setData] = useState([]);

  // ✅ useEffect bhi component ke andar aayega
  useEffect(() => {
    getMonthlyExpenses()
      .then((response) => {
        setData(response.data);
      })
      .catch((error) => {
        console.error("Error fetching monthly expenses:", error);
      });
  }, []);

  return (
    <div className="card shadow-sm border-0 p-3">
      <h5 className="mb-4">Monthly Expenses</h5>

      <ResponsiveContainer width="100%" height={320}>
        <BarChart data={data}>
          <CartesianGrid strokeDasharray="3 3" />

          <XAxis dataKey="month" />

          <YAxis />

          <Tooltip />

          <Bar dataKey="expense" radius={[8, 8, 0, 0]} />
        </BarChart>
      </ResponsiveContainer>
    </div>
  );
};

export default ExpenseChart;