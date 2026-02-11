import Footer from "./components/Footer"
import Header from "./components/Header"
import ListEmployeeComponent from "./components/ListEmployeeComponent"
import { BrowserRouter, Routes, Route } from 'react-router-dom'
import './App.css'
import Employee from "./components/Employee"


function App() {
  return (
    <>
      <BrowserRouter>
        <Header />
        <Routes>
          {/* //http://localhost:3030 */}
          <Route path="/" element={<ListEmployeeComponent />}></Route>
          {/* //http://localhost:3030/employees */}
          <Route path="/employees" element={<ListEmployeeComponent />}></Route>
          {/* //http://localhost:3030/add-employee */}
          <Route path="/add-employee" element={<Employee />}></Route>
          {/* //http://localhost:3030/edit-employee/1 */}
          <Route path="/edit-employee/:id" element={<Employee />}></Route>
        </Routes>
        <Footer />
      </BrowserRouter>
    </>
  )
}

export default App
