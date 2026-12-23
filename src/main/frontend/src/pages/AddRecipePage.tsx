import {Button, Container, Divider, Stack, TextField, Typography} from "@mui/material";
import ImagePicker from "../components/ImagePicker.tsx";
import {createRef, type RefObject, useEffect, useRef, useState} from "react";
import GenericIngredientPicker from "../components/GenericIngredientPicker.tsx";
import {emptyIngredient, type Ingredient} from "../models/Ingredient.ts";
import CloseIcon from '@mui/icons-material/Close';
import {v4} from "uuid";
import {useRecipeAdder} from "../hooks/recipeHooks.ts";
import type {Recipe} from "../models/Recipe.ts";

export default function AddRecipePage() {
    const imageValueRef = useRef(null);
    const [ingredients, setIngredients]: [{ id: string, ref: RefObject<Ingredient> }[], any] = useState([{
        id: v4(),
        ref: createRef<Ingredient>() as RefObject<Ingredient>
    }]);
    const addRecipe = useRecipeAdder();

    useEffect(() => {
        if (ingredients[0].ref.current === null) {
            ingredients[0].ref.current = emptyIngredient;
        }
    }, [ingredients]);

    function addIngredient() {
        setIngredients((ingredients: { id: string, ref: RefObject<Ingredient> }[]) => {
            if (ingredients.length != 0 &&
                (ingredients[ingredients.length - 1].ref.current?.uuid === "")) return ingredients;
            const iRef = createRef<Ingredient>();
            iRef.current = emptyIngredient;
            return [...ingredients, {id: v4(), ref: iRef}];
        });
    }

    function removeIngredient(id: string) {
        setIngredients((ingredients: { id: string, ref: RefObject<Ingredient> }[]) => {
            return ingredients.filter(i => i.id !== id);
        });
    }

    function handleForm() {
        const instructions = document.getElementById("recipe-instructions") as any;
        const recipeName = document.getElementById("recipe-name") as any;

        const recipe: Recipe = {
            imageURL: imageValueRef.current ?? "",
            ingredients: ingredients.map(i => i.ref.current),
            instructions: instructions.value ?? "",
            name: recipeName.value ?? "",
            uuid: null
        }
        addRecipe(recipe)
    }

    function setIngredientQuantity(toUpdate: { id: string, ref: RefObject<Ingredient> }, qtt: number) {
        setIngredients((ingredients: { id: string, ref: RefObject<Ingredient> }[]) => {
            return ingredients.map(i => {
                if (i === toUpdate) {
                    const newRef = createRef<Ingredient>();
                    newRef.current = {...i.ref.current!, quantity: qtt};
                    return {...i, ref: newRef};
                }
                return i;
            });
        });
    }

    return (
        <Container>
            <Typography
                sx={{mt: 2, mb: 5}}
                variant="h2">Ajouter une recette</Typography>
            <Stack direction={{xs: "column", sm: "row"}} spacing={3} sx={{width: "100%"}}>
                <ImagePicker name="photoHref" label="URL de l'image" imageValueRef={imageValueRef} width={500}
                             height={500}/>
                <form onSubmit={handleForm} id="recipe form" style={{flex: 1, minWidth: 280}}>
                    <Stack spacing={1}>
                        <TextField
                            required
                            id="recipe-name"
                            name="recipe-name"
                            label="Nom de la recette"
                        />
                        <Button
                            variant="contained"
                            onClick={addIngredient}
                        >Ajouter un ingrédient</Button>
                        <Divider/>
                        {ingredients.map(i => {
                            return (
                                <Stack sx={{flexDirection: "row", alignItems: "center"}} key={i.id}>
                                    <GenericIngredientPicker
                                        ref={i.ref} label={`Ingrédient`}/>
                                    <TextField
                                        label={`Quantité (${i.ref.current?.unit ?? "Unités"})`}
                                        onChange={ev => {
                                            setIngredientQuantity(i, parseInt(ev.currentTarget.value));
                                        }} value={i.ref.current?.quantity || ""}/>
                                    <CloseIcon sx={{color: "red"}}
                                               onClick={() => removeIngredient(i.id)}
                                    />

                                </Stack>
                            );
                        })}
                        <Divider/>
                        <TextField
                            multiline={true}
                            name="recipe-instructions"
                            id="recipe-instructions"
                            label={"instructions"}/>
                        <TextField
                            id="recipe-source"
                            name="recipe-source"
                            label="Source"
                        />
                        <Button type="submit" form="recipe-form" variant="contained"
                                onClick={handleForm}
                        color={"success"}
                        >Confirmer l'ajout
                        </Button>
                    </Stack>
                </form>
            </Stack>
        </Container>
    );
}