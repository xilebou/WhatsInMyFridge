import {
    Button,
    Dialog,
    DialogActions,
    DialogContent,
    DialogTitle,
    Divider,
    List,
    ListItemButton, ListItemText,
    Typography
} from "@mui/material";
import type {ReceiptResult} from "../../models/Receipt.ts";
import {useState} from "react";
import {type Ingredient} from "../../models/Ingredient.ts";
import {useIngredientAdder} from "../../hooks/ingredientHooks.ts";
import {IngredientEdit} from "../IngredientEdit.tsx";

/**
 * All arrays should be ordered
 * @param barcodes list of barcodes
 * @param names list of ingredient names
 * @param amounts list of amounts
 */
function useIngredientFromBarcodeAndName(barcodes: string[], names: string[], amounts: number[]) {
    let ingredients: Ingredient[] = []

    let i = 0;
    for (const barcode of barcodes) {
        ingredients.push({
            uuid: "",
            barcode: barcode,
            description: "",
            quantity: amounts[i],
            unit: "",
            expiryDate: "",
            name: names[i],
            genericUuid: undefined,
            pantryUuid: "",
            imageURL: ""
        });
        i++;
    }
    return useState(ingredients)
}

export default function ReceiptRecap(receipt: { setReceiptOpen: any, receipt: ReceiptResult | null }) {
    const keys = Object.keys(receipt.receipt?.barcodeAndAmount);
    const [ingredients, setIngredients]: [Ingredient[], any] = useIngredientFromBarcodeAndName(
        keys,
        Object.values(receipt.receipt?.barcodeAndName),
        Object.values(receipt.receipt?.barcodeAndAmount)
    )
    const ingredientAdder = useIngredientAdder();
    const [selectedIngredient, setSelectedIngredient]: [Ingredient | null, any] = useState(null);

    function addIngredients() {
        const res = ingredientAdder(ingredients)
        res.then(r => {
            if (r.ok) {
                alert("ingredients added successfuly");
            }
        })

        receipt.setReceiptOpen(false);
    }

    function removeIngredient(ingredient: Ingredient) {
        setIngredients((ingredients: Ingredient[]) => {
            return ingredients.filter(i => i.barcode !== ingredient.barcode);
        })
    }

    function modifyIngredient(ingredient: Ingredient) {
        setIngredients((ingredients: Ingredient[]) => {
            const a = ingredients.filter(i => i.barcode !== ingredient.barcode);
            return [...a, ingredient]
        });
    }

    return (
        <Dialog
            open={true} onClose={() => receipt.setReceiptOpen(false)} maxWidth="md" fullWidth>
            <DialogTitle>Récapitulatif de la facture</DialogTitle>
            <DialogContent
                sx={{pl: 10}}
            >
                <Typography variant="h4">Items</Typography>
                <Divider sx={{mb: 2}}/>
                <List>
                    {ingredients.map(i => (
                        <ListItemButton key={i.barcode ?? i.uuid}
                                        onClick={() => setSelectedIngredient(i)}
                                        sx={{borderRadius: 0}}>
                            <ListItemText primary={i.name} secondary={i.expiryDate}/>
                        </ListItemButton>
                    ))}
                </List>

                {ingredients.length == 0 && <Typography>Aucun item n'a été detecté dans cette facture</Typography>}
            </DialogContent>
            <DialogActions>
                <Button color={"error"} variant={keys.length == 0 ? "contained" : "outlined"}
                        onClick={() => receipt.setReceiptOpen(false)}>Annuler</Button>
                {ingredients.length > 0 &&
                    <Button variant={"contained"}
                            onClick={addIngredients}
                    >Confirmer et ajouter ces ingrédient</Button>}
            </DialogActions>
            {selectedIngredient !== null &&
                <IngredientEdit
                    ingredient={selectedIngredient}
                    onSubmitCallback={modifyIngredient}
                    onModifyCallback={modifyIngredient}
                    onRemoveCallback={removeIngredient}
                    closeEdit={() => setSelectedIngredient(null)}/>}
        </Dialog>
    );
}