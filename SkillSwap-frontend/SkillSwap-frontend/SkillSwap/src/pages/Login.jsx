// src/pages/Login.jsx
import { useState } from "react";
import { useNavigate, Link } from "react-router-dom";
import { loginApi } from "../api/auth";

const Login = () => {
  const navigate = useNavigate();
  const [error, setError] = useState("");

  const handleLogin = async (e) => {
    e.preventDefault();
    setError("");

    const email = e.target.email.value;
    const password = e.target.password.value;

    try {
      const res = await loginApi({ email, password });
      const authData = res.data;

      // Save token + role + anything else from backend
      localStorage.setItem("auth", JSON.stringify(authData));

      navigate("/users"); // go to home page
    } catch (err) {
      console.error(err);
      setError(
        err?.response?.data?.message ||
          "Invalid email or password. Please try again."
      );
    }
  };

  return (
    <div className="auth-page">
      <div className="auth-card">
        <h2 className="auth-title">Welcome back</h2>
        <p className="auth-subtitle">Login to continue to your dashboard</p>

        <form className="auth-form" onSubmit={handleLogin}>
          <input
            name="email"
            type="email"
            placeholder="Email"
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
            Login
          </button>
        </form>

        {error && <div className="auth-error">{error}</div>}

        <div className="auth-footer">
          New here?{" "}
          <Link to="/register" className="auth-link">
            Create an account
          </Link>
        </div>
      </div>
    </div>
  );
};

export default Login;
