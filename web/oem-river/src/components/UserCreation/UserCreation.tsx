import { useEffect, useState } from "react";
import "./UserCreation.css";
import { ParentUser, Store } from "../../api/user/user";
import { registerUser } from "../../api/user/userApi";
import { getRoles } from "../../api/user/roleApi";
import { getParentUsers } from "../../api/user/userApi";
import { getStores } from "../../api/user/storeApi";

const UserCreation = () => {
  const [roles, setRoles] = useState<string[]>([]);
  const [parents, setParents] = useState<ParentUser[]>([]);
  const [stores, setStores] = useState<Store[]>([]);

  const [username, setName] = useState("");
  const [phoneNumber, setPhoneNumber] = useState("");
  const [emailId, setEmailId] = useState("");
  const [password, setPassword] = useState("");

  const [role, setRole] = useState("");
  const [parentUserName, setParentUserName] = useState("");
  const [storeId, setStoreId] = useState<number | null>(null);

  const [status, setStatus] = useState("ACTIVE");
  useEffect(() => {
    const load = async () => {
      try {
        const [roles, parents, stores] = await Promise.all([
          getRoles(),
          getParentUsers(),
          getStores(),
        ]);
        setRoles(roles);
        setParents(parents);
        setStores(stores);
      } catch (e) {
        alert("Unable to load page");
      }
    };

    load();
  }, []);
  const save = async (
    e: React.SyntheticEvent<HTMLFormElement, SubmitEvent>,
  ) => {
    e.preventDefault();

    try {
      await registerUser({
        username,
        password,
        role,
        phoneNumber,
        parentUserName,
        storeId,
        emailId,
      });

      alert("User Created Successfully");
    } catch (err) {
      alert("Unable to create user" + err);
    }
  };

  return (
    <div className="user-page">
      <form className="user-card" onSubmit={save}>
        <h2>Create User</h2>

        <input
          placeholder="Name"
          value={username}
          onChange={(e) => setName(e.target.value)}
        />

        <input
          placeholder="Phone Number"
          value={phoneNumber}
          onChange={(e) => setPhoneNumber(e.target.value)}
        />

        <input
          type="email"
          placeholder="Email"
          value={emailId}
          onChange={(e) => setEmailId(e.target.value)}
        />

        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <select value={role} onChange={(e) => setRole(e.target.value)}>
          <option value="">Select Role</option>

          {roles.map((r) => (
            <option key={r} value={r}>
              {r}
            </option>
          ))}
        </select>

        <select
          value={parentUserName}
          onChange={(e) => setParentUserName(e.target.value)}
        >
          <option value="">Select Parent User</option>

          {parents.map((parent) => (
            <option key={parent.name} value={parent.name}>
              {parent.name}
            </option>
          ))}
        </select>
        <select
          value={storeId ?? ""}
          onChange={(e) =>
            setStoreId(e.target.value === "" ? null : Number(e.target.value))
          }
        >
          <option value="">Select Store</option>

          {stores.map((store) => (
            <option key={store.id} value={store.id}>
              {store.storeCode} - {store.storeName}
            </option>
          ))}
        </select>

        <button type="submit">Create User</button>
      </form>
    </div>
  );
};
export default UserCreation;
