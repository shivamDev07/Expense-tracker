import { FaWallet, FaArrowDown, FaArrowUp, FaExchangeAlt } from "react-icons/fa";

const SummaryCards = () => {

    const summary = {
        income: 50000,
        expense: 32000,
        balance: 18000,
        transactions: 27
    };

    const cards = [
        {
            title: "Total Income",
            value: `₹${summary.income}`,
            icon: <FaArrowUp />,
            color: "success"
        },
        {
            title: "Total Expense",
            value: `₹${summary.expense}`,
            icon: <FaArrowDown />,
            color: "danger"
        },
        {
            title: "Current Balance",
            value: `₹${summary.balance}`,
            icon: <FaWallet />,
            color: "primary"
        },
        {
            title: "Transactions",
            value: summary.transactions,
            icon: <FaExchangeAlt />,
            color: "warning"
        }
    ];

    return (

        <div className="row">

            {cards.map((card, index) => (

                <div className="col-lg-3 col-md-6 mb-4" key={index}>

                    <div className={`card border-0 shadow h-100 bg-${card.color} text-white`}>

                        <div className="card-body d-flex justify-content-between align-items-center">

                            <div>

                                <h6>{card.title}</h6>

                                <h3>{card.value}</h3>

                            </div>

                            <div style={{fontSize:"35px"}}>

                                {card.icon}

                            </div>

                        </div>

                    </div>

                </div>

            ))}

        </div>

    );

};

export default SummaryCards;