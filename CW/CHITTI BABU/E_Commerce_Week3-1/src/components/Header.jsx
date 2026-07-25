import '../App.css';
import logo from '/images/logo.png';  
import styles from "./Headermodule.css"

function Header() {
    return (
        <div className="header-common">
            <img src={logo} alt="KLU Store Logo" />
            <span>KLU Store</span> 
        </div>
    );
}
export default Header;
