import { Routes, Route } from "react-router-dom";
import Dashboard from "./pages/Dashboard.tsx";
import Leads from "./pages/Leads.tsx";
import LeadDetails from "./pages/LeadDetails.tsx";
import Login from "./pages/Login.tsx";
import PrivateRoute from "./components/PrivateRoute.jsx";
import UserPanel from "./pages/UserPanel.tsx";

export const App = () => {
  return (
    <Routes>
      <Route
        path="/users"
        element={
          <PrivateRoute>
            <UserPanel />
          </PrivateRoute>
        }
      />
      <Route
        path="/"
        element={
          <PrivateRoute>
            <Dashboard />
          </PrivateRoute>
        }
      />
      <Route
        path="/leads"
        element={
          <PrivateRoute>
            <Leads />
          </PrivateRoute>
        }
      />
      <Route
        path="/leads/:id"
        element={
          <PrivateRoute>
            <LeadDetails />
          </PrivateRoute>
        }
      />
      <Route path="/login" element={<Login />} />
    </Routes>
  );
};