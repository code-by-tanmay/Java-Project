// src/components/Store.jsx

import React from 'react';
import './Store.css';

function Store() {
  return (
    <div className="store-dashboard">
      <h1>Store Owner Dashboard</h1>

      <h2>Average Rating: ⭐ 4.4</h2>

      <div className="ratings-list">
        <h3>Users who rated your store:</h3>
        <ul>
          <li>Tanmay - ⭐ 5</li>
          <li>Iswari - ⭐ 4</li>
          <li>Shivam - ⭐ 4</li>
        </ul>
      </div>
    </div>
  );
}

export default Store;
