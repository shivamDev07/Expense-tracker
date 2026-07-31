import Navbar from "../components/Navbar";
import Sidebar from "../components/Slidebar";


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


          <div className="card-container">


            <div className="card">

              <h3>
                Total Expense
              </h3>

              <p>
                ₹0
              </p>

            </div>



            <div className="card">

              <h3>
                Total Income
              </h3>

              <p>
                ₹0
              </p>

            </div>



            <div className="card">

              <h3>
                Balance
              </h3>

              <p>
                ₹0
              </p>

            </div>


          </div>


        </main>


      </div>


    </div>

  );


}


export default Dashboard;