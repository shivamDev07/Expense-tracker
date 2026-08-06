import { useEffect, useState } from "react";
import { getRecentExpenses } from "../../service/dashboardService";

function RecentTransactions() {

    const [expenses, setExpenses] = useState([]);
    const [loading,setLoading]=useState(true);

    useEffect(() => {

        getRecentExpenses()
            .then((response)=>{
                setExpenses(response.data);
            })
            .finally(()=>{
                setLoading(false);
        });

    }, []);

    if(loading){
        return <h5>Loading Transactions...</h5>;
    }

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

                        expenses.length === 0 ? (

<tr>

<td colSpan="3" className="text-center">
No Expenses Found
</td>

</tr>

) : (

expenses.map(expense => (

                    <tr key={expense.id}>

                    <td>{expense.title}</td>

                    <td>₹ {expense.amount}</td>

                    <td>{new Date(expense.expenseDate).toLocaleDateString()}</td>

                    </tr>

                    ))

                    )

                    ))

                }

                </tbody>

            </table>

        </div>

    );

}

export default RecentTransactions;