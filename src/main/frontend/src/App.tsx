import {Route, Routes} from "react-router";
import Pantry from "./pages/Pantry.tsx";

function App() {
    return (
        <>
            <Routes>
                <Route path={"/"} index element={"/"}/>
                <Route path={"/pantry"} index element={<Pantry/>}/>
            </Routes>
        </>
    )
}

export default App;
