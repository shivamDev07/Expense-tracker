import { useState } from "react";
import { useNavigate } from "react-router-dom";
// import { loginUser } from "../services/authService";

import { loginUser } from "../service/authService";



function Login() {

  const navigate = useNavigate();


  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const [showPassword, setShowPassword] = useState(false);

  const [error, setError] = useState("");


    function handleSubmit(e) {

    e.preventDefault();


    if (!email || !password) {

      setError("Please fill all fields");

      return;

    }


    const user = {

      email: email

    };

    loginUser(user);

    // localStorage.setItem(
    //   "user",
    //   JSON.stringify(user)
    // );


    navigate("/dashboard");


  }


  return (

    <div className="login-container">


      <form 
        className="login-form"
        onSubmit={handleSubmit}
      >

        <h1>
          Login
        </h1>


        {
          error && (
            <p className="error">
              {error}
            </p>
          )
        }


        <input

          type="email"

          placeholder="Enter Email"

          value={email}

          onChange={(e)=>setEmail(e.target.value)}

        />



        <input

          type={showPassword ? "text" : "password"}

          placeholder="Enter Password"

          value={password}

          onChange={(e)=>setPassword(e.target.value)}

        />



        <button

          type="button"

          onClick={() => setShowPassword(!showPassword)}

        >

          {
            showPassword 
            ? "Hide Password" 
            : "Show Password"
          }


        </button>



        <button type="submit">

          Login

        </button>



      </form>


    </div>

  );

}


export default Login;