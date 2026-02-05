// src/components/User.jsx

import React from 'react';
import './User.css';

function User() {
  return (
    <div className="user-dashboard">
      <h1>User Dashboard</h1>

      <input type="text" placeholder="Search store by name or address..." className="search-box" />

      <div className="store-list">
        <div className="store-card">
          <h3>ABC Supermarket</h3>
          <p>Address: Pune</p>
          <p>Overall Rating: 4.5</p>
          <p>Your Rating: 4</p>
          <select>
            <option value="">Rate Store</option>
            {[1,2,3,4,5].map(n => (
              <option key={n}>{n}</option>
            ))}
          </select>
          <button>Submit/Update Rating</button>
        </div>

        <div className="store-card">
          <h3>XYZ Mart</h3>
          <p>Address: Mumbai</p>
          <p>Overall Rating: 4.0</p>
          <p>Your Rating: 3</p>
          <select>
            <option value="">Rate Store</option>
            {[1,2,3,4,5].map(n => (
              <option key={n}>{n}</option>
            ))}
          </select>
          <button>Submit/Update Rating</button>
        </div>
      </div>
    </div>
  );
}

export default User;
