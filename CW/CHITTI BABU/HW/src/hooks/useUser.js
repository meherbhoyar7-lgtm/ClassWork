import { useState, useEffect } from "react";
import { getUser } from "../services/userService";

export function useUser() {
  const [user, setUser] = useState(null);

  useEffect(() => {
    const u = getUser();
    setUser(u);
  }, []);

  return user;
}
