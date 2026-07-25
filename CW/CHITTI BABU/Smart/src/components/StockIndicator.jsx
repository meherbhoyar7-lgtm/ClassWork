import React from 'react';

const StockIndicator = ({ stock, lowStockThreshold = 5 }) => {
  const getStockStatus = () => {
    if (stock === 0) {
      return { text: 'Out of Stock', class: 'out-of-stock' };
    }
    if (stock <= lowStockThreshold) {
      return { text: 'Low Stock', class: 'low-stock' };
    }
    return { text: 'In Stock', class: 'in-stock' };
  };

  const status = getStockStatus();

  return (
    <span className={`stock-indicator ${status.class}`} role="status">
      {status.text} ({stock})
    </span>
  );
};

export default StockIndicator;
