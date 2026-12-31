import {useAvailableRecipes, useRecipes} from "../hooks/recipeHooks.ts";
import type {Recipe} from "../models/Recipe.ts";
import {Container, Divider, List, ListItemButton, ListItemText, Stack, Typography} from "@mui/material";
import StatCard from "../components/StatCard.tsx";
import {usePantryIngredients} from "../hooks/ingredientHooks.ts";
import {useExpiringIngredients} from "../hooks/dashboardHooks.ts";
import dayjs from "dayjs";
import {useNavigate} from "react-router";

function expiryLabel(expiryDate: string) {
    const days = dayjs(expiryDate).diff(dayjs().startOf("day"), "day");
    if (days < 0) return `Expiré depuis ${-days} jour${-days > 1 ? "s" : ""}`;
    if (days === 0) return "Expire aujourd'hui";
    return `Expire dans ${days} jour${days > 1 ? "s" : ""}`;
}

export default function Dashboard() {
    const pantryIngredients = usePantryIngredients();
    const recipes: Recipe[] = useRecipes();
    const availableRecipes: Recipe[] = useAvailableRecipes();
    const expiringIngredients = useExpiringIngredients();
    const navigate = useNavigate();

    return (
        <Container>
            <Typography variant="h2">Tableau de bord</Typography>
            <Divider sx={{mb: 4}}/>
            <Stack direction={{xs: "column", sm: "row"}} spacing={2}>
                <StatCard label="Ingrédients dans le garde-manger" value={pantryIngredients.length}/>
                <StatCard label="Recettes enregistrées" value={recipes.length}/>
                <StatCard label="Recettes réalisables" value={availableRecipes.length}/>
            </Stack>
            <Typography variant="h4" sx={{mt: 6, mb: 1}}>À consommer bientôt</Typography>
            <Divider/>
            {expiringIngredients.length === 0 &&
                <Typography sx={{mt: 2, color: "text.secondary"}}>Aucun ingrédient n'expire bientôt.</Typography>}
            <List>
                {expiringIngredients.map(i => (
                    <ListItemButton key={i.uuid}
                                    onClick={() => navigate(`/ingredient/${i.uuid}`)}
                                    sx={{borderRadius: 0}}>
                        <ListItemText primary={i.name} secondary={i.expiryDate}/>
                        <Typography variant="body2" sx={{color: "text.secondary"}}>
                            {expiryLabel(i.expiryDate)}
                        </Typography>
                    </ListItemButton>
                ))}
            </List>
        </Container>
    );
}
