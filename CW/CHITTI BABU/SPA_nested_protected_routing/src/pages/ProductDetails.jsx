import React from "react";
import { useParams, Link, Outlet } from "react-router-dom";
function ProductDetails() {
    const { id } = useParams();
    return (
        <div>
            <h3>Product Details - ID: {id}</h3>
            <Link to="reviews">View Reviews</Link>
            <Outlet />
        </div>
    );
}
export default ProductDetails;