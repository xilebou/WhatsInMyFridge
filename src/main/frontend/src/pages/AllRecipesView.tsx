import AllItemsView from "./AllItemsView.tsx";
import {useAvailableRecipes, useRecipes} from "../hooks/recipeHooks.ts";
import {useState} from "react";
import RecipeComponent from "../components/RecipeComponent.tsx";
import {Button, Checkbox, Container, Divider, FormControlLabel, Stack, Typography} from "@mui/material";
import Box from "@mui/material/Box";
import {useNavigate} from "react-router";

export default function AllRecipesView() {
    const [useOnlyAvailableRecipes, setUseOnlyAvailableRecipes] = useState(false);
    const navigate = useNavigate();

    return (
        <Container>
            <Stack>
                <Typography variant="h2" sx={{mt:2}}>Mes recettes</Typography>
                <Divider/>
                <Box
                    sx={{display: "flex",
                        flexDirection: "row-reverse",
                        backgroundColor: "lightgray",
                        border: "1px solid black"
                    }}>
                    <FormControlLabel control={<Checkbox
                        onClick={() => setUseOnlyAvailableRecipes(v => !v)}
                    />} label="Voir seulement les recettes possibles" />
                </Box>
                {useOnlyAvailableRecipes &&
                    <AllItemsView hook={useAvailableRecipes} itemComponent={RecipeComponent}/>}
                {!useOnlyAvailableRecipes &&
                    <AllItemsView hook={useRecipes} itemComponent={RecipeComponent}/>
                }
                <Button
                    onClick={() => navigate("add")}
                    sx={{mt: 5}}
                    variant="contained" color="success">+ Ajouter une recette</Button>
            </Stack>
        </Container>

    )
        ;
}