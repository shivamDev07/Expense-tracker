import { Link, useNavigate } from "react-router-dom";
// import { logoutUser } from "../services/authService";

import { logoutUser } from "../service/authService";



function Navbar() {


  const navigate = useNavigate();



  function logout() {


    logoutUser();


    navigate("/login");


  }



  return (

    <nav className="navbar">


      <h2>
        Expense Tracker
      </h2>


      <div className="nav-links">


        <Link to="/dashboard">
          Dashboard
        </Link>


        <button onClick={logout}>
          Logout
        </button>


      </div>


    </nav>

  );


}


export default Navbar;