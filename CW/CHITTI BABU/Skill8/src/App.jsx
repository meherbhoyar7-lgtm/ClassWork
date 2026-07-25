import "./App.css";

import Header from "/Users/meherbhoyar/Desktop/CHITTI BABU/Skill8/src/components/Header.jsx";
import Footer from "/Users/meherbhoyar/Desktop/CHITTI BABU/Skill8/src/components/Footer.jsx";
import Dashboard from "/Users/meherbhoyar/Desktop/CHITTI BABU/Skill8/src/pages/Dashboard.jsx";

const App = () => {
    return (
        <div className="app">
            <Header />
            <Dashboard />
            <Footer />
        </div>
    );
};

export default App;