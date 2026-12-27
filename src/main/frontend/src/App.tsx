import {Route, Routes} from "react-router";
import Pantry from "./pages/Pantry.tsx";
import MainLayout from "./layouts/MainLayout.tsx";
import FullIngredientView from "./pages/FullIngredientView.tsx";
import FullRecipeView from "./pages/FullRecipeView.tsx";
import AddIngredientPage from "./pages/AddIngredientPage.tsx";
import AllRecipesView from "./pages/AllRecipesView.tsx";
import AddRecipePage from "./pages/AddRecipePage.tsx";
import Dashboard from "./pages/Dashboard.tsx";
import LoginPage from "./pages/LoginPage.tsx";
import Profile from "./pages/Profile.tsx";

function App() {
    return (
        <>
            <Routes>
                <Route path={"/login"} element={<LoginPage/>}/>
                <Route path={"/logout"} element={<LoginPage/>}/>
                <Route element={<MainLayout/>}>
                    <Route path={"/"} index element={<Dashboard/>}/>
                    <Route path={"/pantry"} element={<Pantry/>}/>
                    <Route path={"/ingredient/:ingredientUuid"} element={<FullIngredientView/>}/>
                    <Route path={"/recipes"} element={<AllRecipesView/>}/>
                    <Route path={"/recipes/:recipeUuid"} element={<FullRecipeView/>}/>
                    <Route path={"/add-ingredients"} element={<AddIngredientPage/>}/>
                    <Route path={"/recipes/add"} element={<AddRecipePage/>}/>
                    <Route path={"/my-account"} element={<Profile/>}/>
                </Route>

            </Routes>
        </>
    )
}

export default App;
