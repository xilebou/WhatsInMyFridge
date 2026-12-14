import Appbar from "./appbar/Appbar.tsx";
import Footer from "./Footer.tsx";
import {Outlet} from "react-router";

export default function MainLayout() {
    return (
        <>
            <Appbar/>
            <Outlet/>
            <Footer/>
        </>
    );
}