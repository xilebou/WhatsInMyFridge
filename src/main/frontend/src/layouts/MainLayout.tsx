import Appbar from "./appbar/Appbar.tsx";
import Footer from "./Footer.tsx";

export default function MainLayout({children}: any) {
    return (
        <>
            <Appbar/>
            {children}
            <Footer/>
        </>
    );
}