import {Route, Routes} from "react-router";
import Pantry from "./pages/Pantry.tsx";
import MainLayout from "./layouts/MainLayout.tsx";
import FullIngredientView from "./pages/FullIngredientView.tsx";

function App() {
    return (
        <>
            <Routes>
                <Route element={<MainLayout/>}>
                    <Route path={"/"} index element/>
                    <Route path={"/pantry"} element={<Pantry/>}/>
                    <Route path={"/ingredient/:ingredientUuid"} element={<FullIngredientView/>}/>
                </Route>

            </Routes>
        </>
    )
}

export default App;
