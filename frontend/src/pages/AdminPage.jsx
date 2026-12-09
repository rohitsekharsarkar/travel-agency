function AdminPage() {
    console.log("Hii Rohit");
    return (
        <div>
            <h1>Admin</h1>
            <p>This is and Admin page</p>
            <p>Will modify this page later.</p>
            <p>Will add one list page</p>
        </div>
    );
}
let obj = {
    r: 34,
    m: 26,
    func: function myFunc(number){
        console.log("the number is: "+number); 
    }
}

export default AdminPage;