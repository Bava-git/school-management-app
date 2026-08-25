import { jwtDecode } from "jwt-decode";
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { toast } from "sonner";
import { baseApi } from "../../utilities/ApiHub";

const Login = () => {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [attempts, setAttempts] = useState(0);
  const [lockoutUntil, setLockoutUntil] = useState(null);
  const Navigate = useNavigate();

  // NOTE: this lockout is cosmetic only (R16). Real throttling now happens server-side.
  const resetLoginState = () => {
    setAttempts(0);
    setLockoutUntil(null);
  };

  const handleInputChange = (setter) => (event) => {
    setter(event.target.value);

    if (!lockoutUntil) {
      setAttempts(0);
    }
  };

  const fetchData = async () => {
    const isLockedOut = lockoutUntil && Date.now() < lockoutUntil;

    if (isLockedOut) {
      const remainingSeconds = Math.ceil((lockoutUntil - Date.now()) / 1000);
      toast.error(
        `Too many failed attempts! Try again in ${remainingSeconds}s.`,
        { duration: 2000 },
      );
      return;
    }

    const userData = {
      username,
      password,
    };

    const hasErrors = Object.keys(userData).some((key) => userData[key] === "");
    if (hasErrors) {
      toast.error("Please fill the form correctly");
      return;
    }

    try {
      // R2: use the shared instance (interceptors + env-configured base URL).
      const response = await baseApi.post(`/user/login`, userData);

      // Backend returns { token, refreshToken }
      const { token, refreshToken } = response.data || {};

      if (token) {
        sessionStorage.setItem("authtoken", token);
        sessionStorage.setItem("refreshToken", refreshToken || "");
        const decoded = jwtDecode(token);
        sessionStorage.setItem(
          "role",
          Array.isArray(decoded.roles)
            ? decoded.roles.join(",")
            : decoded.roles || "",
        );
        sessionStorage.setItem("Id", decoded.userId);
        sessionStorage.setItem("leftsliter", true);
        toast.success("Welcome user", { duration: 2000 });
        resetLoginState();
        Navigate("/");
      } else {
        toast.error("Invaild credentials", { duration: 2000 });
      }
    } catch (err) {
      if (
        err.response &&
        err.response.status === 400 &&
        typeof err.response.data?.displayMessage === "string" &&
        err.response.data.displayMessage.startsWith("Too many failed attempts")
      ) {
        // Server-side lockout (R16): mirror it in the UI countdown.
        setLockoutUntil(Date.now() + 180000);
        toast.error(err.response.data.displayMessage, { duration: 3000 });
        return;
      }

      const nextAttempts = attempts + 1;
      setAttempts(nextAttempts);

      if (nextAttempts >= 3) {
        const lockDuration = 180000;
        setLockoutUntil(Date.now() + lockDuration);
        toast.error("Too many failed attempts! Try again later.", {
          duration: 2000,
        });

        setTimeout(() => {
          resetLoginState();
        }, lockDuration);
      } else {
        toast.error("Invaild credentials", { duration: 2000 });
      }
    }
  };

  return (
    <div className="Out-Frame">
      <div className="In-Frame">
        <h1 className="login-title">Log in</h1>
        <div className="fieldDiv">
          <label htmlFor="userid">Username:</label>
          <input
            type="text"
            id="userid"
            name="userid"
            onChange={handleInputChange(setUsername)}
          />
        </div>
        <div className="fieldDiv">
          <label htmlFor="password">Password:</label>
          <input
            type="password"
            id="password"
            name="password"
            onChange={handleInputChange(setPassword)}
          />
        </div>
        <div className="buttonDiv">
          <button className="submitBn" onClick={fetchData}>
            Submit
          </button>
        </div>
      </div>
    </div>
  );
};

export default Login;
