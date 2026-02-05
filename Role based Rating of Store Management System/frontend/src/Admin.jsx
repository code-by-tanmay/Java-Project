// ✅ Admin.jsx – Full Working Version

import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './Admin.css';
import { useNavigate } from 'react-router-dom';

function Admin() {
  const [usersCount, setUsersCount] = useState(0);
  const [storesCount, setStoresCount] = useState(0);
  const [ratingsCount, setRatingsCount] = useState(0);
  const [form, setForm] = useState({
    name: '', email: '', address: '', role: '', password: ''
  });
  const [stores, setStores] = useState([]);
  const [search, setSearch] = useState('');

  const navigate = useNavigate();

  useEffect(() => {
    fetchStats();
    fetchStores();
  }, []);

  const fetchStats = async () => {
    try {
      const res = await axios.get('/api/stats');
      setUsersCount(res.data.users);
      setStoresCount(res.data.stores);
      setRatingsCount(res.data.ratings);
    } catch (err) {
      console.error('Error fetching stats:', err);
    }
  };

  const fetchStores = async () => {
    try {
      const res = await axios.get('/api/stores');
      setStores(res.data);
    } catch (err) {
      console.error('Error fetching stores:', err);
    }
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await axios.post('/api/signup', form);
      alert('User/Store added successfully');
      setForm({ name: '', email: '', address: '', role: '', password: '' });
      fetchStats();
      fetchStores();
    } catch (err) {
      console.error('Error adding user:', err);
      alert('Error occurred while adding user.');
    }
  };

  const filteredStores = stores.filter(store =>
    store.name.toLowerCase().includes(search.toLowerCase()) ||
    store.email.toLowerCase().includes(search.toLowerCase()) ||
    store.address.toLowerCase().includes(search.toLowerCase()) ||
    (store.role && store.role.toLowerCase().includes(search.toLowerCase()))
  );

  return (
    <div className="admin-dashboard">
      <h1>Admin Dashboard</h1>

      <div className="stats">
        <div className="stat-card">Total Users: <strong>{usersCount}</strong></div>
        <div className="stat-card">Total Stores: <strong>{storesCount}</strong></div>
        <div className="stat-card">Total Ratings: <strong>{ratingsCount}</strong></div>
      </div>

      <div className="admin-section">
        <h2>Add New User / Store</h2>
        <form onSubmit={handleSubmit}>
          <input type="text" name="name" placeholder="Name" value={form.name} onChange={handleChange} required />
          <input type="email" name="email" placeholder="Email" value={form.email} onChange={handleChange} required />
          <input type="text" name="address" placeholder="Address" value={form.address} onChange={handleChange} />
          <select name="role" value={form.role} onChange={handleChange} required>
            <option value="">Select Role</option>
            <option value="user">Normal User</option>
            <option value="admin">Admin</option>
            <option value="store">Store Owner</option>
          </select>
          <input type="password" name="password" placeholder="Password" value={form.password} onChange={handleChange} required />
          <button type="submit">Add User</button>
        </form>
      </div>

      <div className="admin-section">
        <h2>Store List (With Filters)</h2>
        <input
          type="text"
          placeholder="Search by Name / Email / Address / Role"
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
        <table>
          <thead>
            <tr>
              <th>Name</th><th>Email</th><th>Address</th><th>Role</th>
            </tr>
          </thead>
          <tbody>
            {filteredStores.length > 0 ? (
              filteredStores.map((store, idx) => (
                <tr key={idx}>
                  <td>{store.name}</td>
                  <td>{store.email}</td>
                  <td>{store.address}</td>
                  <td>{store.role}</td>
                </tr>
              ))
            ) : (
              <tr><td colSpan="4">Store Not Found</td></tr>
            )}
          </tbody>
        </table>
      </div>

      <div className="admin-section">
        <button onClick={() => navigate('/')}>Logout and Go to Login</button>
      </div>
    </div>
  );
}

export default Admin;
