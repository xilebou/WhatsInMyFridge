import {Button, Container, Stack, Typography} from "@mui/material";
import {IngredientEdit} from "../components/IngredientEdit.tsx";
import {useState} from "react";
import ReceiptScanner from "../components/receipt/ReceiptScanner.tsx";
import {emptyIngredient} from "../models/Ingredient.ts";
import {useIngredientAdder, useIngredientModifier, useIngredientRemover} from "../hooks/ingredientHooks.ts";

export default function AddIngredientPage() {
    const [editOpen, setEditOpen] = useState(false);
    const [scannerOpen, setScannerOpen] = useState(false);
    const ingredientAdder = useIngredientAdder();
    const ingredientModifier = useIngredientModifier();
    const ingredientRemover = useIngredientRemover();

    return (<Container>
            <Typography variant="h2" sx={{mb: 5}}>Ajouter des ingrédients</Typography>
            <Stack direction={{xs: "column", md: "row"}} spacing={4}
                   sx={{alignItems: "center", border: "2px solid blue", padding: 2, backgroundColor: "lightgrey"}}>
                <Stack sx={{flex: 1}}>
                    <Button variant={"contained"}
                    >Scanner un ingrédient</Button>
                </Stack>
                <Stack sx={{flex: 1}}>
                    <Button variant={"contained"}
                            color={"info"}
                            onClick={() => setScannerOpen(true)}
                    >Scanner une facture</Button>
                </Stack>
                <Stack sx={{flex: 1}}>
                    <Button variant={"contained"}
                            color="secondary"
                            onClick={() => setEditOpen(true)}
                    >Ajouter un ingrédient manuellement</Button>
                </Stack>
            </Stack>
            {editOpen &&
                <IngredientEdit ingredient={emptyIngredient} isNew={true} closeEdit={() => {setEditOpen(false)}}
                                onSubmitCallback={ingredientAdder}
                                onRemoveCallback={ingredientRemover}
                                onModifyCallback={ingredientModifier} />            }
            {scannerOpen &&
                <ReceiptScanner setScannerOpen={setScannerOpen}/>
            }

        </Container>
    );
}