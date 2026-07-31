import { Navigate } from "react-router-dom";
import { getCurrentUser } from "../services/authService";


function ProtectedRoute({ children }) {


  const user = localStorage.getItem("user");
  const user = getCurrentUser();



  if (!user) {

    return <Navigate to="/login" />;

  }


  return children;


}


export default ProtectedRoute;