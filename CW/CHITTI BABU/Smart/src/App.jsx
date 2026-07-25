import { useState, useEffect } from 'react'
import ProductCard from './components/ProductCard'
import { products } from './data/products'
import { useStockUpdates } from './hooks/useStockUpdates'
import './App.css'

function App() {
  const [productList, setProductList] = useState(products)

  const updateStock = (productId, change) => {
    setProductList(prevProducts =>
      prevProducts.map(product =>
        product.id === productId
          ? { ...product, stock: Math.max(0, product.stock + change) }
          : product
      )
    )
  }

  const { autoUpdateStock } = useStockUpdates(productList, updateStock)

  useEffect(() => {
    const cleanup = autoUpdateStock()
    return cleanup
  }, [autoUpdateStock])

  return (
    <div className="app">
      <header className="app-header">
        <h1>🛒 Smart Product Display</h1>
        <p>Real-time stock updates with React functional components</p>
      </header>
      
      <main className="products-container">
        <div className="products-grid">
          {productList.map(product => (
            <ProductCard
              key={product.id}
              product={product}
              onStockChange={updateStock}
            />
          ))}
        </div>
      </main>
    </div>
  )
}

export default App
