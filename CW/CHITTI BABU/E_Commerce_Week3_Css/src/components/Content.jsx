import { useState, useEffect } from 'react';  
import Listout from './Listout.jsx';
import ProductTemplate from './ProductTemplate.jsx';

function Content() {
    const [fetchData, setFetchData] = useState(null);  
    
    useEffect(() => {  
        fetch("https://fakestoreapi.com/products")
        .then(res => res.json())
        .then(json => setFetchData(json));
    }, []);

   return (
        <div>
            {fetchData ? <Listout fd={fetchData} /> : <ProductTemplate />}
        </div>
    );
}

export default Content;
