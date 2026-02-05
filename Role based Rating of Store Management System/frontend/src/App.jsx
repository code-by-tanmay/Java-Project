import React from 'react';
import { Routes, Route } from 'react-router-dom';
import Login from './Login';
import Signup from './Signup';
import Admin from './Admin';
import User from './User';
import Store from './Store';

function App() {
  return (
    <Routes>
      <Route path="/" element={<Login />} />
      <Route path="/signup" element={<Signup />} />
      <Route path="/admin-dashboard" element={<Admin />} />
      <Route path="/user-dashboard" element={<User />} />
      <Route path="/store-dashboard" element={<Store />} />
    </Routes>
  );
}

export default App;
