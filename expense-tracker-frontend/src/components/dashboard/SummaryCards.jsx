import { useEffect, useState } from "react";
import { getDashboardSummary } from "../../service/dashboardService";

function SummaryCards() {

    const [summary, setSummary] = useState({
        totalExpense: 0,
        totalTransactions: 0,
        thisMonthExpense: 0,
        totalCategories: 0
    });

    const [loading, setLoading] = useState(true);

    useEffect(() => {

       getDashboardSummary()
            .then((response)=>{
                setSummary(response.data);
            })
            .finally(()=>{
                setLoading(false);
            });

        }, []);

        if (loading) {
            return <h4>Loading Dashboard...</h4>;
        }

    return (

        <div className="card-container">

            <div className="card">
                <h3>Total Expense</h3>
                <p>₹ {summary.totalExpense}</p>
            </div>

            <div className="card">
                <h3>Transactions</h3>
                <p>{summary.totalTransactions}</p>
            </div>

            <div className="card">
                <h3>This Month</h3>
                <p>₹ {summary.thisMonthExpense}</p>
            </div>

            <div className="card">
                <h3>Categories</h3>
                <p>{summary.totalCategories}</p>
            </div>

        </div>

    );

}

export default SummaryCards;