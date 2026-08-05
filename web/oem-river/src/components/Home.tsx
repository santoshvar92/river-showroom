import { useNavigate } from "react-router-dom";
import { MenuItem } from "../../types/auth";

const Home = () => {
  const navigate = useNavigate();

  const menuItems: MenuItem[] = JSON.parse(
    localStorage.getItem("menuItems") || "[]",
  );

  return (
    <div>
      <h2>Welcome</h2>

      {menuItems.map((menu) => (
        <button key={menu.route} onClick={() => navigate(menu.route)}>
          {menu.title}
        </button>
      ))}
    </div>
  );
};

export default Home;
