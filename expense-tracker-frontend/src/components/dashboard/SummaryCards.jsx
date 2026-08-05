import { useEffect, useState } from "react";
import { getDashboardSummary } from "../../service/dashboardService";

function SummaryCards() {

    const [summary, setSummary] = useState({
        totalExpense: 0,
        totalTransactions: 0,
        thisMonthExpense: 0,
        totalCategories: 0
    });

    useEffect(() => {

        const userId = localStorage.getItem("userId");

        getDashboardSummary(userId)
            .then((response) => {
                setSummary(response.data);
            })
            .catch((error) => {
                console.error(error);
            });

    }, []);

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