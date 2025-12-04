// src/pages/Register.jsx
import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { registerApi, loginApi } from "../api/auth";
import "../App.css";

const Register = () => {
  const navigate = useNavigate();
  const [error, setError] = useState("");

  const handleRegister = async (e) => {
    e.preventDefault();
    setError("");

    const name = e.target.name.value;
    const email = e.target.email.value;
    const password = e.target.password.value;

    const payload = {
      name,
      email,
      password,
      role: "USER", // this field will be ignored, your backend sets role
    };

    try {
      console.log("STEP 1: calling /api/auth/register with", payload);
      const regRes = await registerApi(payload);
      console.log("Register OK:", regRes.data);

      console.log("STEP 2: auto login /api/auth/login");
      const loginRes = await loginApi({ email, password });
      const authData = loginRes.data;
      console.log("Login OK:", authData);

      // save token + user details
      localStorage.setItem("auth", JSON.stringify(authData));

      // ✅ DIRECTLY go to /users (no /api/users POST)
      navigate("/users");
    } catch (err) {
      console.error(
        "REGISTER FLOW ERROR:",
        err?.response?.data || err
      );

      const backendMsg =
        err?.response?.data?.message ||
        err?.response?.data?.error ||
        err?.response?.data ||
        err.message;

      setError(backendMsg || "Registration failed. Please try again.");
    }
  };

  return (
    <div className="auth-page">
      <div className="auth-card">
        <h2 className="auth-title">Create your account</h2>
        <p className="auth-subtitle">Sign up to access the Student Portal</p>

        <form className="auth-form" onSubmit={handleRegister}>
          <input
            name="name"
            type="text"
            placeholder="Full Name"
            className="auth-input"
            required
          />
          <input
            name="email"
            type="email"
            placeholder="College Email"
            className="auth-input"
            required
          />
          <input
            name="password"
            type="password"
            placeholder="Password"
            className="auth-input"
            required
          />

          <button type="submit" className="auth-btn">
            Register
          </button>
        </form>

        {error && <div className="auth-error">{error}</div>}

        <div className="auth-footer">
          Already have an account?{" "}
          <Link to="/login" className="auth-link">
            Login
          </Link>
        </div>
      </div>
    </div>
  );
};

export default Register;
