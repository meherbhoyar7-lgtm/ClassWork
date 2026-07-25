 import UserCard from "../components/UserCard";

const Dashboard = () => {
    const users = [
         {id : 1 , name :"Ahaan" , email:"ahaanpandey7@gmail.com" , role : "Lead Actor"} ,
         {id : 2 , name :"Ananya" , email :"pandeyananya6@gmail.com" , role : "Lead Actress"},
         {id : 3 , name :"Disha" , email : "dishapatni@talwinder.com" , role : "Vilan"},
    ];

    return (
        <main className="dashboard">
            <h3>User List</h3>
            {users.map(({ id, name, email, role }) => (
                <UserCard 
                key={id} 
                name={name} 
                email={email} 
                role={role} 
            />
            ))}
        </main>
    );
}

export default Dashboard;