import './App.css';
import Header from './components/Header.jsx';
import Footer from './components/Footer.jsx';
import Content from './components/Content.jsx';
import Feedback from './components/Feedback.jsx';
function App() {
    return (
        <div>
            <Header />
            <Content />
            <Feedback />
            <Footer />
        </div>
    );
}

export default App;