import { useState } from "react";


function Register() {


  const [name, setName] = useState("");

  const [email, setEmail] = useState("");

  const [password, setPassword] = useState("");

  const [confirmPassword, setConfirmPassword] = useState("");

  const [error, setError] = useState("");



  function handleSubmit(e) {


    e.preventDefault();



    if (!name || !email || !password || !confirmPassword) {

      setError("Please fill all fields");

      return;

    }



    if (password !== confirmPassword) {

      setError("Passwords do not match");

      return;

    }



    setError("");



    console.log({

      name,

      email,

      password

    });



    alert("Registration Successful");


  }



  return (


    <div className="login-container">


      <form 
        className="login-form"
        onSubmit={handleSubmit}
      >


        <h1>
          Register
        </h1>



        {
          error && (

            <p className="error">
              {error}
            </p>

          )
        }



        <input

          type="text"

          placeholder="Enter Name"

          value={name}

          onChange={(e)=>setName(e.target.value)}

        />



        <input

          type="email"

          placeholder="Enter Email"

          value={email}

          onChange={(e)=>setEmail(e.target.value)}

        />



        <input

          type="password"

          placeholder="Enter Password"

          value={password}

          onChange={(e)=>setPassword(e.target.value)}

        />



        <input

          type="password"

          placeholder="Confirm Password"

          value={confirmPassword}

          onChange={(e)=>setConfirmPassword(e.target.value)}

        />



        <button type="submit">

          Register

        </button>



      </form>


    </div>


  );


}


export default Register;