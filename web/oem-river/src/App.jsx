import Login from "./components/Login/Login.tsx";
import Home from "./components/Home.tsx";
import LoginFailure from "./components/Login/LoginFailure.tsx";
import UserCreation from "./components/UserCreation/UserCreation.tsx";
import Lead from "./components/Lead/Lead.tsx";
import { BrowserRouter, Routes, Route } from "react-router-dom";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Login />} />
        <Route path="/login/failed" element={<LoginFailure />} />
        <Route path="/home" element={<Home />} />

        <Route path="/userCreation" element={<UserCreation />} />
        <Route path="/leadCreation" element={<Lead />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
