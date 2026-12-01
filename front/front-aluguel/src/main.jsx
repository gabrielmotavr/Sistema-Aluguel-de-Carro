import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import { BrowserRouter, createBrowserRouter, Route, RouterProvider, Routes } from 'react-router-dom'
import HomeAdmin from './components/admin/home-admin.jsx'
import HomeCliente from './components/cliente/home-cliente.jsx'

let router = createBrowserRouter([
  {
    path: "/admin",
    Component: HomeAdmin
  }
])

const root = document.getElementById("root");

createRoot(root).render(
  <BrowserRouter>
    <Routes>
      <Route path="/" element={<App/>} />
      <Route path="/cliente/home" element={<HomeCliente/>} />
      <Route path="/admin/home" element={<HomeAdmin/>} />
    </Routes>
  </BrowserRouter>
)
