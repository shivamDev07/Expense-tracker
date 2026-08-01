import {
  ResponsiveContainer,
  BarChart,
  Bar,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip
} from "recharts";

const data = [
  { month: "Jan", expense: 12000 },
  { month: "Feb", expense: 15000 },
  { month: "Mar", expense: 9000 },
  { month: "Apr", expense: 18000 },
  { month: "May", expense: 14000 },
  { month: "Jun", expense: 21000 }
];

const ExpenseChart = () => {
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