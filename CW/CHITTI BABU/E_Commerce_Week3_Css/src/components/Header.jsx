import styles from "./Header.module.css";
import logo from '/images/logo.png';  

function Header() {
    return (
        <div className={styles.header}>
            <img src={logo} alt="KLU Store Logo" className={styles.logo}/>
            <span>KLU Store</span> 
        </div>
    );
}
export default Header;
