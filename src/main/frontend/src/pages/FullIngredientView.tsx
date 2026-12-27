import {useEffect, useState} from "react";
import {emptyIngredient, type Ingredient} from "../models/Ingredient.ts";
import {
    useIngredientAdder,
    useIngredientModifier,
    useIngredientRemover,
    usePantryIngredient
} from "../hooks/ingredientHooks.ts";
import {Button, Container, Divider, Stack, Typography} from "@mui/material";
import {useParams} from "react-router";
import AllItemsView from "./AllItemsView.tsx";
import {useRecipesContainingIngredient} from "../hooks/recipeHooks.ts";
import RecipeComponent from "../components/RecipeComponent.tsx";
import {IngredientEdit} from "../components/IngredientEdit.tsx";

export default function FullIngredientView() {
    const {ingredientUuid} = useParams();
    const ingredientData = usePantryIngredient(ingredientUuid);
    const ingredient: [Ingredient | null, any] = useState(null);
    const i = ingredient[0];
    const [itemEditOpen, setItemEditOpen] = useState(false);
    const ingredientAdder = useIngredientAdder();
    const ingredientModifier = useIngredientModifier();
    const ingredientRemover = useIngredientRemover();
    useEffect(() => {
        if (ingredientData) {
            ingredient[1](ingredientData);
        }
    }, [ingredientData]);
    const recipeFunction = () => {
        return useRecipesContainingIngredient([i?.genericUuid]);
    }


    return (
        <Container sx={{mt: 4}}>
            <Stack direction={{xs: "column", md: "row"}} spacing={4}
                   sx={{alignItems: "center", border: "2px solid blue", padding: 2, backgroundColor: "lightgrey"}}>
                <img
                    srcSet={`${i?.imageURL}?w=164&h=164&fit=crop&auto=format&dpr=2 2x`}
                    src={`${i?.imageURL}?w=600h=600&fit=crop&auto=format`}
                    alt={i?.name}
                    loading="lazy"
                    style={{maxWidth: "100%", height: "auto", objectFit: "cover"}}
                    height={600}
                    width={600}
                />
                <Stack sx={{flex: 1}}>
                    <Typography variant="h3">{ingredient[0]?.name ?? "Sans nom"}</Typography>
                    <Divider component="div" sx={{mb: 5}}/>
                    <Typography variant="body1" color="text.secondary">{ingredient[0]?.description}</Typography>
                    <Typography variant="body2">{"Code barre: " + (ingredient[0]?.barcode ?? "-")}</Typography>
                    <Typography variant="h6" sx={{textDecoration: "underline"}}>
                        {"Vous avez: " + (ingredient[0]?.quantity ?? 0) + " " + (ingredient[0]?.unit ?? "") + " de cet item"}
                    </Typography>
                </Stack>
            </Stack>
            <Button onClick={() => setItemEditOpen(true)}>Modifier cet item</Button>
            <Divider sx={{marginBottom: 2, marginTop: 5}}/>
            <AllItemsView hook={recipeFunction} itemComponent={RecipeComponent} />
            {itemEditOpen &&
                <IngredientEdit ingredient={i ?? emptyIngredient} isNew={false} closeEdit={() => {setItemEditOpen(false)}}
                                onSubmitCallback={ingredientAdder}
                                onRemoveCallback={ingredientRemover}
                                onModifyCallback={ingredientModifier} />}
        </Container>
    )
}
