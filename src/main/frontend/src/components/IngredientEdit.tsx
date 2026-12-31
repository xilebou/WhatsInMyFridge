import dayjs from "dayjs";
import {Button, Dialog, DialogActions, DialogContent, DialogTitle, Stack, TextField} from "@mui/material";
import {DateField} from '@mui/x-date-pickers/DateField';
import ImagePicker from "./ImagePicker.tsx";
import {type RefObject, useRef} from "react";
import {emptyIngredient, type Ingredient} from "../models/Ingredient.ts";
import {LocalizationProvider} from "@mui/x-date-pickers";
import {AdapterDayjs} from "@mui/x-date-pickers/AdapterDayjs";
import GenericIngredientPicker from "./GenericIngredientPicker.tsx";
import {applyDefaultServing, useIngredientAdder, useIngredientModifier, useIngredientRemover} from "../hooks/ingredientHooks.ts";

export interface BetterItemEditType {
    ingredient: Ingredient,
    isNew?: boolean,
    closeEdit: () => void,
    onSubmitCallback: (value: any) => any,
    onRemoveCallback: (value: any) => any,
    onModifyCallback: (value: any) => any,
}

export function IngredientEdit(itemEdit: BetterItemEditType = {ingredient: emptyIngredient,
    onSubmitCallback: useIngredientAdder(),
    onRemoveCallback: useIngredientRemover(),
    onModifyCallback: useIngredientModifier(),
    closeEdit: () => {}
}) {
    const {ingredient, closeEdit, onSubmitCallback, onRemoveCallback, onModifyCallback} = itemEdit;
    const isNew = itemEdit.isNew ?? !ingredient.uuid;
    const genericIngredientRef: RefObject<Ingredient | null> = useRef(null);
    const imageValueRef: RefObject<string | null> = useRef(null)


    function getFormIngredient(): Ingredient {
        const formElement = document.getElementById("ingredient-form") as HTMLFormElement;
        const formData = new FormData(formElement);
        const f = Object.fromEntries(formData.entries());
        const unit = f.unit?.toString() || "UNIT";
        const rawQuantity = parseFloat(f.quantity as string) || 0;
        return {
            uuid: ingredient.uuid,
            barcode: f.barcode?.toString() || "",
            description: f.description?.toString() || "",
            quantity: isNew ? applyDefaultServing(rawQuantity, unit, genericIngredientRef.current) : rawQuantity,
            unit,
            expiryDate: f.expiryDate?.toString() || "",
            name: f.name?.toString() || "",
            genericUuid: genericIngredientRef.current?.uuid,
            pantryUuid: "",
            imageURL: imageValueRef?.current ?? "",
            defaultServing: 1
        };
    }

    function handleForm() {
        const callback = isNew ? onSubmitCallback : onModifyCallback;
        (async () => {
            await callback(getFormIngredient());
        })();

        hideItemEditDialog();
    }

    function handleDeleteForm() {
        (async () => {
            onRemoveCallback(getFormIngredient());
        })();
        hideItemEditDialog();
    }

    function hideItemEditDialog() {
        if (closeEdit) {
            closeEdit()
        }
    }

    return (
        <Dialog open={true} onClose={hideItemEditDialog} maxWidth="md" fullWidth>
            <DialogTitle>Ingrédient</DialogTitle>
            <LocalizationProvider dateAdapter={AdapterDayjs} adapterLocale={"ca"}>

                <DialogContent>
                    <Stack direction={{xs: "column", sm: "row"}} spacing={3} sx={{width: "100%"}}>
                        <ImagePicker name="photoHref" label="URL de l'image" imageValueRef={imageValueRef}/>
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
                                <DateField
                                    format="YYYY-MM-DD"
                                    name="expiryDate" id="standard-basic" label="Date expiration" variant="standard"
                                    defaultValue={ingredient.expiryDate ? dayjs(ingredient.expiryDate) : undefined}
                                />
                                <GenericIngredientPicker ref={genericIngredientRef}/>

                            </Stack>
                        </form>
                    </Stack>

                </DialogContent>
                <DialogActions>
                    <Button onClick={hideItemEditDialog}>Annuler</Button>
                    {!isNew &&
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