import dayjs from "dayjs";
import {Button, Dialog, DialogActions, DialogContent, DialogTitle, Stack, TextField} from "@mui/material";
import {DateField} from '@mui/x-date-pickers/DateField';
import ImagePicker from "./ImagePicker.tsx";
import React from "react";
import type {Ingredient} from "../models/Ingredient.ts";
import {v4} from "uuid";
import {LocalizationProvider} from "@mui/x-date-pickers";
import {AdapterDayjs} from "@mui/x-date-pickers/AdapterDayjs";
import GenericIngredientPicker from "./GenericIngredientPicker.tsx";

export interface ItemEditType extends Ingredient {
    setEditOpen: (value: (((prevState: boolean) => boolean) | boolean)) => void,
}

export const emptyItem: ItemEditType = {
    barcode: "",
    description: "",
    expiryDate: "",
    genericUuid: "",
    imageURL: "",
    name: "",
    pantryUuid: "",
    quantity: 0,
    unit: "UNIT",
    uuid: "",
    setEditOpen: () => {
    }
}

function useIngredientAdder() {
    return (_i: Ingredient) => {

    }
}

function useIngredientRemover() {
    return (_i: string) => {
    }
}

export default function ItemEdit({ingredient = emptyItem}: { ingredient?: ItemEditType }) {
    const ingredientAdder = useIngredientAdder();
    const ingredientRemover = useIngredientRemover();


    function getFormIngredient(ev: React.FormEvent<HTMLFormElement>): Ingredient {
        const formData = new FormData(ev.currentTarget);
        const f = Object.fromEntries(formData.entries());

        return {
            uuid: v4(),
            barcode: f.barcode.toString(),
            description: f.description.toString(),
            quantity: parseFloat(f.quantity as string),
            unit: f.unit.toString(),
            expiryDate: f.expiryDate.toString(),
            name: f.name.toString(),
            genericUuid: "",
            pantryUuid: "",
            imageURL: ""
        };
    }

    function handleForm(ev: React.FormEvent<HTMLFormElement>) {
        ev.preventDefault();
        ingredientAdder(getFormIngredient(ev))
        hideItemEditDialog();
    }

    function handleDeleteForm(ev: React.MouseEvent<HTMLButtonElement>) {
        ev.preventDefault();
        const formElement = document.getElementById("ingredient-form") as HTMLFormElement;
        if (formElement) {
            const formData = new FormData(formElement);
            const f = Object.fromEntries(formData.entries());
            ingredientRemover({
                uuid: v4(),
                barcode: f.barcode?.toString() || "",
                description: f.description?.toString() || "",
                quantity: parseFloat(f.quantity as string) || 0,
                unit: f.unit?.toString() || "",
                expiryDate: f.expiryDate?.toString() || "",
                name: f.name?.toString() || "",
                genericUuid: "",
                pantryUuid: "",
                imageURL: ""
            }.uuid);
        }
        hideItemEditDialog();
    }

    function hideItemEditDialog() {
        ingredient.setEditOpen(false);
    }

    return (
        <Dialog open={true} onClose={hideItemEditDialog} maxWidth="md" fullWidth>
            <DialogTitle>Ingrédient</DialogTitle>
            <LocalizationProvider dateAdapter={AdapterDayjs} adapterLocale={"ca"}>

                <DialogContent>
                    <Stack direction={{xs: "column", sm: "row"}} spacing={3} sx={{width: "100%"}}>
                        <ImagePicker name="photoHref" label="URL de l'image"/>
                        <form onSubmit={handleForm} id="ingredient-form" style={{flex: 1, minWidth: 280}}>
                            <Stack spacing={1}>

                                <TextField name={"barcode"} id="standard-basic" label="Code barre" variant="standard"
                                           defaultValue={ingredient.barcode}
                                           required
                                />
                                <TextField name={"name"} id="standard-basic" label="Nom" variant="standard"
                                           defaultValue={ingredient.name}
                                           required
                                />
                                <TextField name="quantity" id="standard-basic" label="Quantité" variant="standard"
                                           defaultValue={ingredient.quantity}
                                           required
                                />
                                <TextField name="description" id="standard-basic" label="Description"
                                           variant="standard"
                                           defaultValue={ingredient.description}
                                />
                                <TextField name="unit" id="standard-basic" label="Unité de mesure" variant="standard"
                                           defaultValue={ingredient.unit}
                                />
                                <GenericIngredientPicker/>
                                <DateField
                                    format="YYYY-MM-DD"
                                    name="expiryDate" id="standard-basic" label="Date expiration" variant="standard"
                                    defaultValue={ingredient.expiryDate ? dayjs(ingredient.expiryDate) : undefined}
                                />

                            </Stack>
                        </form>
                    </Stack>

                </DialogContent>
                <DialogActions>
                    <Button onClick={hideItemEditDialog}>Annuler</Button>
                    {ingredient.name &&
                        <Button
                            color="error"
                            onClick={handleDeleteForm}
                        >Supprimer l'item
                        </Button>
                    }
                    <Button type="submit" form="ingredient-form" variant="contained">
                        Confirmer
                    </Button>
                </DialogActions>
            </LocalizationProvider>
        </Dialog>
    );
}