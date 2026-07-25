const ProductCard = ({ name , price }) => {
  return (
    <div className="product-card">
      <h3>{name}</h3>
      <p>Price : ₹ {price}</p>
    </div>
  );
}

export default ProductCard;