import { useEffect, useState } from "react";
import { getRecentExpenses } from "../../service/dashboardService";

function RecentTransactions() {

    const [expenses, setExpenses] = useState([]);

    useEffect(() => {

        const userId = localStorage.getItem("userId");

        getRecentExpenses(userId)
            .then((response) => {
                setExpenses(response.data);
            });

    }, []);

    return (

        <div className="card shadow-sm p-3">

            <h5>Recent Transactions</h5>

            <table className="table">

                <thead>

                <tr>
                    <th>Title</th>
                    <th>Amount</th>
                    <th>Date</th>
                </tr>

                </thead>

                <tbody>

                {

                    expenses.map(expense => (

                        <tr key={expense.id}>

                            <td>{expense.title}</td>

                            <td>₹ {expense.amount}</td>

                            <td>
                                {
                                    new Date(expense.expenseDate)
                                        .toLocaleDateString()
                                }
                            </td>

                        </tr>

                    ))

                }

                </tbody>

            </table>

        </div>

    );

}

export default RecentTransactions;