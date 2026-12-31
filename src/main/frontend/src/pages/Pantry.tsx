import {Container, Divider, Grid, Typography} from "@mui/material";
import PantryIngredient from "../components/PantryIngredient"
import {usePantryIngredients} from "../hooks/ingredientHooks.ts";


export default function Pantry() {
    const ingredients = usePantryIngredients();

    return (
        <Container sx={{alignContent: "center"}}>
            <Typography variant="h2">Mon Garde-manger</Typography>
            <Divider sx={{mb: 4}}></Divider>

            <Grid container spacing={5} sx={{alignContent: "center"}}>
                {ingredients.map(i => {
                    return (
                        <PantryIngredient {...i} key={i.uuid}/>
                    );
                })}
            </Grid>
        </Container>
    );
}