import "./App.css"
import Header from "./components/Header.jsx"
import Content from "./components/Content.jsx"
import Footer from "./components/Footer.jsx"

function App(){
  return (
    <div className="min-h-screen flex flex-col">
      <Header />
      <Content />
      <Footer />
    </div>
  );
}

export default App;