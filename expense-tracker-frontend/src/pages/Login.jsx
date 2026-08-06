const handleSubmit = async (e) => {

    e.preventDefault();

    setError("");

    if (!email || !password) {
        setError("Please fill all fields");
        return;
    }

    try {

        await loginUser(email, password);

        navigate("/dashboard");

    } catch (error) {

        setError(
            error.response?.data?.message ||
            "Invalid email or password"
        );

    }

};