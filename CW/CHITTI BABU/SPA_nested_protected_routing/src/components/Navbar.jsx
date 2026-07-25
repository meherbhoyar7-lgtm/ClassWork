import {Link} from 'react-router-dom';

import React from 'react'

function Navbar() {
  return (
    <nav style={{padding:"10px", backgroundColor:"lightblue"}}>
        <Link to="/">Home</Link>
        <Link to="/products">Products</Link>
            <Link to="/contact">Contact</Link>
    </nav>
  );
}
export default Navbar;