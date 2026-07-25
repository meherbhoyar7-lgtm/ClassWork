import { useCallback } from 'react'

export const useStockUpdates = (products, updateStock) => {
  const autoUpdateStock = useCallback(() => {
    let intervalId

    const startSimulation = () => {
      intervalId = setInterval(() => {
        if (products.length > 0) {
          const randomProductIndex = Math.floor(Math.random() * products.length)
          const productId = products[randomProductIndex].id
          const stockChange = Math.floor(Math.random() * -2) - 1 // -1 or -2
          
          updateStock(productId, stockChange)
        }
      }, 3000) // Every 3 seconds
    }

    startSimulation()

    return () => {
      if (intervalId) {
        clearInterval(intervalId)
      }
    }
  }, [products, updateStock])

  return { autoUpdateStock }
}
