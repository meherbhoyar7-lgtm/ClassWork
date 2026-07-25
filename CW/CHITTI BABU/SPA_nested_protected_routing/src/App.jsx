import React from 'react';
import {Routes, Route} from 'react-router-dom';
import Navbar from './components/Navbar';
import Home from './pages/Home';
import Products from './pages/Products';
import Contact from './pages/Contact';
import ProductDetails from './pages/ProductDetails';
import Reviews from './pages/Reviews';
import ProtectedRoute from './components/ProtectedRoute';

function App() {
  const isLoggedin = true; // login simulation
  return (
    <div>
      <Navbar />
      <Routes>
        <Route path="/" element={<Home />} />
        <Route path="/products" element={<Products />} />
        <Route path="/products/:id" element={<ProductDetails />} />
        <Route path="/reviews" element={<Reviews />} />
        <Route path="/contact" element={<ProtectedRoute isLoggedin={isLoggedin}><Contact /></ProtectedRoute>} />
      </Routes>
    </div>
  )
}
export default App;