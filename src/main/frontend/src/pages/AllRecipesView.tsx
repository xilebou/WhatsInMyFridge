import AllItemsView from "./AllItemsView.tsx";
import {useAvailableRecipes, useRecipes} from "../hooks/recipeHooks.ts";
import {useState} from "react";
import RecipeComponent from "../components/RecipeComponent.tsx";
import {Checkbox, Container, FormControlLabel, Typography} from "@mui/material";

export default function AllRecipesView() {
    const [useOnlyAvailableRecipes, setUseOnlyAvailableRecipes] = useState(false);

    return (
        <Container>
            <Typography variant="h2">Mes recettes</Typography>
            <FormControlLabel control={<Checkbox
                onClick={() => setUseOnlyAvailableRecipes(v => !v)}
            />} label="Voir seulement les recettes possibles" />
            {useOnlyAvailableRecipes &&
                <AllItemsView hook={useAvailableRecipes} itemComponent={RecipeComponent}/>}
            {!useOnlyAvailableRecipes &&
                <AllItemsView hook={useRecipes} itemComponent={RecipeComponent}/>
            }
        </Container>

    )
        ;
}