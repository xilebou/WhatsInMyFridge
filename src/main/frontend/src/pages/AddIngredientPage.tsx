import {Button, Container, Stack, Typography} from "@mui/material";

export default function AddIngredientPage() {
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
                    >Scanner une facture</Button>
                </Stack>
                <Stack sx={{flex: 1}}>
                    <Button variant={"contained"}
                            color="secondary"
                    >Ajouter un ingrédient manuellement</Button>
                </Stack>
            </Stack>
        </Container>
    );
}