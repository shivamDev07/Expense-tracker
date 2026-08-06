import {
  PieChart,
  Pie,
  Cell,
  Tooltip,
  Legend,
  ResponsiveContainer
} from "recharts";

import { useState, useEffect } from "react";
import { getCategoryExpenses } from "../../service/dashboardService";

const COLORS = [
  "#0088FE",
  "#00C49F",
  "#FFBB28",
  "#FF8042"
];

function CategoryChart() {

  const [loading,setLoading]=useState(true);

  useEffect(() => {

    getCategoryExpenses()
        .then((response) => {
            setData(response.data);
        })
        .finally(()=>{
          setLoading(false);
        });

    }, []);

    if(loading){
      return <h5>Loading Chart...</h5>;
    }

  return (

    <div className="card shadow-sm border-0 p-3">

      <h5>Expense By Category</h5>

      <ResponsiveContainer width="100%" height={320}>

        <PieChart>

          <Pie
            data={data}
            cx="50%"
            cy="50%"
            outerRadius={100}
            dataKey="value"
            label
          >

            {
              data.map((entry, index) => (

                <Cell
                  key={index}
                  fill={COLORS[index % COLORS.length]}
                />

              ))
            }

          </Pie>

          <Tooltip />

          <Legend />

        </PieChart>

      </ResponsiveContainer>

    </div>

  );

}

export default CategoryChart;