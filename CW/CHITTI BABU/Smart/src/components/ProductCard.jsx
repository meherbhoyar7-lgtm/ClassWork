import StockIndicator from './StockIndicator'

const ProductCard = ({ product, onStockChange }) => {
  const handleAddToCart = () => {
    if (product.stock > 0) {
      onStockChange(product.id, -1)
    }
  }

  return (
    <article className="product-card">
      <div className="product-image-container">
        <img 
          src={product.image} 
          alt={product.title}
          className="product-image"
          loading="lazy"
        />
      </div>
      
      <div className="product-details">
        <h3 className="product-title">{product.title}</h3>
        <div className="product-price">${product.price.toFixed(2)}</div>
        
        <StockIndicator stock={product.stock} />
        
        <button 
          className={`add-to-cart-btn ${product.stock === 0 ? 'disabled' : ''}`}
          onClick={handleAddToCart}
          disabled={product.stock === 0}
          aria-label={product.stock === 0 ? 'Out of stock' : 'Add to cart'}
        >
          {product.stock === 0 ? 'Sold Out' : `Add to Cart (${product.stock})`}
        </button>
      </div>
    </article>
  )
}

export default ProductCard
