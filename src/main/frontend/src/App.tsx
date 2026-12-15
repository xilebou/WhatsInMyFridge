import {Route, Routes} from "react-router";
import Pantry from "./pages/Pantry.tsx";
import MainLayout from "./layouts/MainLayout.tsx";
import FullIngredientView from "./pages/FullIngredientView.tsx";
import ItemView from "./pages/ItemView.tsx";
import {useRecipes} from "./hooks/recipeHooks.ts";
import FullRecipeView from "./pages/FullRecipeView.tsx";
import RecipeComponent from "./components/RecipeComponent.tsx";
import AddIngredientPage from "./pages/AddIngredientPage.tsx";

function App() {
    return (
        <>
            <Routes>
                <Route element={<MainLayout/>}>
                    <Route path={"/"} index element/>
                    <Route path={"/pantry"} element={<Pantry/>}/>
                    <Route path={"/ingredient/:ingredientUuid"} element={<FullIngredientView/>}/>
                    <Route path={"/recipes"} element={<ItemView
                        hook={useRecipes}
                        itemComponent={RecipeComponent}
                        title={"Recettes"}/>}/>
                    <Route path={"recipes/:recipeUuid"} element={<FullRecipeView/>}/>
                    <Route path={"add-ingredients"} element={<AddIngredientPage/>}/>
                </Route>

            </Routes>
        </>
    )
}

export default App;
