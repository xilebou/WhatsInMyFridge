import {Container, Grid, Typography} from "@mui/material";
import PantryIngredient from "../components/PantryIngredient"
import {usePantryIngredients} from "../hooks/ingredientHooks.ts";


export default function Pantry() {
    const ingredients = usePantryIngredients();
    console.log(ingredients);

    return (
        <Container>
            <Typography variant="h2" sx={{mb: 5}}>Mon Garde-manger</Typography>

            <Grid container spacing={5}>
                    {ingredients.map(i => {
                        return (<>
                                <PantryIngredient {...i}/>
                            </>
                        );
                    })}
            </Grid>
        </Container>
    );
}