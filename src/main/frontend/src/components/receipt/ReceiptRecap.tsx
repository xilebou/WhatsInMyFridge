import {
    Alert,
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
import {mutate} from "swr";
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
    const ingredients: Ingredient[] = []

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
            imageURL: "",
            defaultServing: 1
        });
        i++;
    }
    return useState(ingredients)
}

export default function ReceiptRecap(receipt: { setReceiptOpen: any, receipt: ReceiptResult | null }) {
    const barcodeAndAmount: Record<string, number> = receipt.receipt?.barcodeAndAmount ?? {};
    const barcodeAndName: Record<string, string> = receipt.receipt?.barcodeAndName ?? {};
    const keys = Object.keys(barcodeAndAmount);
    const [ingredients, setIngredients]: [Ingredient[], any] = useIngredientFromBarcodeAndName(
        keys,
        keys.map(k => barcodeAndName[k] ?? ""),
        keys.map(k => barcodeAndAmount[k])
    )
    const ingredientAdder = useIngredientAdder();
    const [selectedIngredient, setSelectedIngredient]: [Ingredient | null, any] = useState(null);
    const [isSubmitting, setIsSubmitting] = useState(false);
    const [submitError, setSubmitError] = useState<string | null>(null);

    async function addIngredients() {
        setIsSubmitting(true);
        setSubmitError(null);
        try {
            const res = await ingredientAdder(ingredients);
            if (!res.ok) {
                setSubmitError("Impossible d'ajouter les ingrédients. Veuillez réessayer.");
                return;
            }
            mutate('/api/pantry-ingredients');
            receipt.setReceiptOpen(false);
        } catch {
            setSubmitError("Erreur réseau lors de l'ajout des ingrédients. Veuillez réessayer.");
        } finally {
            setIsSubmitting(false);
        }
    }

    function removeIngredient(ingredient: Ingredient) {
        setIngredients((ingredients: Ingredient[]) => {
            return ingredients.filter(i => i.uuid !== ingredient.uuid);
        })
    }

    function modifyIngredient(ingredient: Ingredient) {
        setIngredients((ingredients: Ingredient[]) => {
            return ingredients.map(i => i.uuid === ingredient.uuid ? ingredient : i);
        });
    }

    return (
        <Dialog
            open={true} onClose={() => {if (!isSubmitting) receipt.setReceiptOpen(false)}} maxWidth="md" fullWidth>
            <DialogTitle>Récapitulatif de la facture</DialogTitle>
            <DialogContent
                sx={{pl: 10}}
            >
                {submitError !== null && <Alert severity="error" sx={{mb: 2}}>{submitError}</Alert>}
                <Typography variant="h4">Items</Typography>
                <Divider sx={{mb: 2}}/>
                <List>
                    {ingredients.map(i => (
                        <ListItemButton key={i.barcode+i.name+i.quantity}
                                        onClick={() => setSelectedIngredient(i)}
                                        sx={{borderRadius: 0}}>
                            <ListItemText primary={i.name} secondary={i.expiryDate}/>
                        </ListItemButton>
                    ))}
                </List>

                {ingredients.length == 0 && <Typography>Aucun item n'a été détecté dans cette facture</Typography>}
            </DialogContent>
            <DialogActions>
                <Button color={"error"} variant={ingredients.length == 0 ? "contained" : "outlined"}
                        disabled={isSubmitting}
                        onClick={() => receipt.setReceiptOpen(false)}>Annuler</Button>
                {ingredients.length > 0 &&
                    <Button variant={"contained"}
                            disabled={isSubmitting}
                            onClick={addIngredients}
                    >{isSubmitting ? "Ajout en cours..." : "Confirmer et ajouter ces ingrédient"}</Button>}
            </DialogActions>
            {selectedIngredient !== null &&
                <IngredientEdit
                    ingredient={selectedIngredient}
                    isNew={false}
                    onSubmitCallback={modifyIngredient}
                    onModifyCallback={modifyIngredient}
                    onRemoveCallback={removeIngredient}
                    closeEdit={() => setSelectedIngredient(null)}/>}
        </Dialog>
    );
}