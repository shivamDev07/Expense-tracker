import Navbar from "../components/Navbar";
import Sidebar from "../components/Slidebar";
import SummaryCards from "../components/dashboard/SummaryCards";
import ExpenseChart from "../components/dashboard/ExpenseChart";
import CategoryChart from "../components/dashboard/CategoryChart";
import RecentTransactions from "../components/dashboard/RecentTransactions";
import AnalyticsCard from "../components/dashboard/AnalyticsCard";


function Dashboard() {


  return (

    <div>


      <Navbar />


      <div className="dashboard-layout">


        <Sidebar />


        <main className="dashboard-content">


          <h1>
            Dashboard
          </h1>


          <SummaryCards />

            <div className="row mt-4">

                <div className="col-lg-8">

                    <ExpenseChart />

                </div>

                <div className="col-lg-4">

                    <CategoryChart />

                </div>

            </div>

            <div className="mt-4">

                <RecentTransactions />

            </div>

            <div className="mt-4">

                <AnalyticsCard />

          </div>


        </main>


      </div>


    </div>

  );


}


export default Dashboard;