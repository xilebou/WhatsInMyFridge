import {useEffect, useState} from "react";
import type {Ingredient} from "../models/Ingredient.ts";
import {usePantryIngredient} from "../hooks/ingredientHooks.ts";
import {Container, Stack, Typography} from "@mui/material";
import {useParams} from "react-router";

export default function FullIngredientView() {
    const {ingredientUuid} = useParams();
    const ingredientData = usePantryIngredient(ingredientUuid);
    const ingredient: [Ingredient | null, any] = useState(null);
    const i = ingredient[0];
    useEffect(() => {
        if (ingredientData) {
            ingredient[1](ingredientData);
        }
    }, [ingredientData])


    return (
        <Container>
            <Stack>
                <Typography variant="h3">{ingredient[0]?.name ?? "No name"}</Typography>
                <Typography variant="h5">{ingredient[0]?.description}</Typography>
                <Typography variant="h5">{ingredient[0]?.barcode}</Typography>
                <img
                    srcSet={`${i?.imageURL}?w=164&h=164&fit=crop&auto=format&dpr=2 2x`}
                    src={`${i?.imageURL}?w=164&h=164&fit=crop&auto=format`}
                    alt={i?.name}
                    loading="lazy"
                    height={675}
                    width={675}
                />
            </Stack>
        </Container>
    )
}