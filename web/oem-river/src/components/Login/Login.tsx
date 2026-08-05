import { useState } from "react";
import "./Login.css";
import { login } from "../../api/authApi";
import { useNavigate } from "react-router-dom";

const Login = () => {
  const [loginId, setUsername] = useState("");
  const [password, setPassword] = useState("");

  const navigate = useNavigate();

  const handleSubmit = async (
    e: React.SyntheticEvent<HTMLFormElement, SubmitEvent>,
  ) => {
    e.preventDefault();
    try {
      const response = await login({
        loginId: loginId,
        password,
      });

      localStorage.setItem("token", response.token);
      localStorage.setItem("username", response.loginId);
      localStorage.setItem("role", response.role);
      localStorage.setItem("menuItems", JSON.stringify(response.menuItems));

      navigate("/home");
    } catch (error) {
      console.error("Login failed:", error);
      navigate("/login/failed");
    }
  };

  return (
    <div className="login-page">
      <div className="login-card">
        <h1>River</h1>
        {/* <p>Sign in to continue</p> */}

        <form onSubmit={handleSubmit}>
          <div className="input-group">
            <label>Username</label>
            <input
              type="text"
              placeholder="Enter username"
              value={loginId}
              onChange={(e) => setUsername(e.target.value)}
            />
          </div>

          <div className="input-group">
            <label>Password</label>
            <input
              type="password"
              placeholder="Enter password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
          </div>

          <button type="submit">Sign In</button>
        </form>
      </div>
    </div>
  );
};

export default Login;
