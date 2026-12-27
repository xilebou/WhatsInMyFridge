import Appbar from "./appbar/Appbar.tsx";
import Footer from "./Footer.tsx";
import {Outlet, useNavigate} from "react-router";
import {useEffect} from "react";

export default function MainLayout() {
    const navigate = useNavigate();

    useEffect(() => {
        if (!localStorage.getItem("authToken")) navigate("/login")
    }, []);

    return (
        <>
            <Appbar/>
            <Outlet/>
            <Footer/>
        </>
    );
}