import {Alert, Button, Container, Divider, ListItemText, Stack, Typography} from "@mui/material";
import {useParams} from "react-router";
import {useEffect, useState} from "react";
import {useRecipe, useRecipeCooker, canCookRecipe} from "../hooks/recipeHooks.ts";
import type {Recipe} from "../models/Recipe.ts";
import List from "@mui/material/List";
import WarningConfirmDialog from "../components/modals/WarningConfirmDialog.tsx";

export default function FullRecipeView() {
    const {recipeUuid} = useParams();
    const recipeData = useRecipe(recipeUuid);
    const recipe: [Recipe | null, any] = useState(null);
    const r = recipe[0];
    const [cookModeOn, setCookModeOn] = useState(false);
    const cooker = useRecipeCooker(r?.uuid ?? "");
    const [cookable, setCookable] = useState(null);
    const [cookWarningDialogOpen, setCookWarningDialogOpen] = useState(false);
    const [uncookWarningDialogOpen, setUncookWarningDialogOpen] = useState(false);
    canCookRecipe(r?.uuid ?? "")
        .then(res => res.json())
        .then(setCookable);
    useEffect(() => {
        if (recipeData) {
            recipe[1](recipeData);
        }
    }, [recipeData, cookModeOn]);

    function cook(force: boolean) {
        if (!cookable && !force) {
            setCookWarningDialogOpen(true);
            return;
        }
        cooker()
        setCookModeOn(true);
    }

    function uncook() {
        setCookModeOn(false)
    }

    return (
        <Container sx={{backgroundColor: "background.paper"}}>
            <Stack direction={{xs: "column", md: "row"}} spacing={4}
                   sx={{alignItems: "center", padding: 2}}>
                <img
                    srcSet={`${r?.imageURL}?w=164&h=164&fit=crop&auto=format&dpr=2 2x`}
                    src={`${r?.imageURL}?w=600h=600&fit=crop&auto=format`}
                    alt={r?.name}
                    loading="lazy"
                    style={{maxWidth: "100%", height: "auto", objectFit: "cover"}}
                    height={600}
                    width={600}
                />
                <Stack sx={{flex: 1, flexGrow: 1}}>
                    <Typography variant="h3">{recipe[0]?.name ?? "Sans nom"}</Typography>
                    {cookable !== null && <Alert severity={cookable? "success": "warning"}>
                        {cookable? "Vous avez tous les ingrédients pour cuisiner cette recette!":
                            "Il vous manque peut-être des ingrédients pour cuisiner cette recette"}
                    </Alert> }
                    <Divider sx={{mb: 2}}/>
                    <Stack sx={{alignSelf: "flex-end"}}>
                        <Typography >Préparation: {recipe[0]?.preparationTime + "m"}</Typography>
                        <Typography >Cuisson: {recipe[0]?.cookTime + "m"}</Typography>
                        <Typography >Portions: {recipe[0]?.portions}</Typography>
                    </Stack>
                    <Typography variant="h5" color="text.secondary">Ingredients</Typography>
                    <List>
                        {r?.ingredients.map(i => {
                            return <ListItemText sx={{pl: 5}}
                                                 key={i.uuid}>- {i.name} {i.quantity} {i.unit}</ListItemText>;
                        })}
                    </List>
                    <Typography component="p">
                        {r?.instructions}
                    </Typography>
                    <Stack direction={{xs: "column", md: "row"}} sx={{alignSelf: "flex-end", justifySelf: "flex-end"}}>
                        <Button
                            disabled={!cookModeOn}
                            color="warning"
                            variant="outlined"
                            onClick={() => {
                                setUncookWarningDialogOpen(true);
                            }}
                        >Annuler</Button>
                        <Button
                            disabled={cookModeOn}
                            color="success"
                            variant="contained"
                            onClick={() => cook(false)}
                        >Cuisiner</Button>
                    </Stack>
                </Stack>
            </Stack>
            <WarningConfirmDialog
                onAgree={() => cook(true)}
                onDisagree={() => {}}
                open={cookWarningDialogOpen}
                setOpen={setCookWarningDialogOpen}
                message={"Attention! Vous n'avez peut-être pas tous les ingrédients nécéssaire pour cuisiner cette recette. Les ingrédients que vous avez seront quand même déduits. Voulez vous procéder?"}/>
            <WarningConfirmDialog
                onAgree={uncook}
                onDisagree={() => {}}
                open={uncookWarningDialogOpen}
                setOpen={setUncookWarningDialogOpen}
                message={"" +
                    "CETTE FONCTIONALITÉ N'EST PAS ENCORE IMPLÉMENTÉE" +
                    "Les ingrédients utilisés dans la recette seront remis dans votre garde manger. Voulez-vous continuer?"}
            >

            </WarningConfirmDialog>
        </Container>
    );
}