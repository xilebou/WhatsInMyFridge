import {Route, Routes} from "react-router";
import Pantry from "./pages/Pantry.tsx";
import MainLayout from "./layouts/MainLayout.tsx";

function App() {
    return (
        <>
            <Routes>
                <Route element={<MainLayout/>}>
                    <Route path={"/"} index element/>
                    <Route path={"/pantry"} index element={<Pantry/>}/>
                </Route>

            </Routes>
        </>
    )
}

export default App;
