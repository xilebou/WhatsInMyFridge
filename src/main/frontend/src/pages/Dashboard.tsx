import {useRecipes} from "../hooks/recipeHooks.ts";
import type {Recipe} from "../models/Recipe.ts";
import {Container} from "@mui/material";
import RecipeComponent from "../components/RecipeComponent.tsx";

export default function Dashboard() {
    const recipes: Recipe[] = useRecipes();

    return (<Container>
        {recipes.map((r) => {
           return <RecipeComponent {...r} key={r.uuid}/>
        })}
    </Container>);
}