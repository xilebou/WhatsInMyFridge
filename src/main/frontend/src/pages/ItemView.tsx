import {Container, Grid, Typography} from "@mui/material";

export default function ItemView(itemViewData: ItemViewData) {
    const items: Item[] = itemViewData.hook();
    const Component = itemViewData.itemComponent;

    return (
        <Container sx={{alignContent: "center"}}>
            <Typography variant="h2" sx={{mb: 5}}>{itemViewData.title}</Typography>

            <Grid container spacing={5} sx={{alignContent: "center"}}>
                {items.map((i: Item) => {
                    return (
                        <Component {...i} key={i.uuid}/>
                    );
                })}
            </Grid>
        </Container>
    );
}

export type ItemViewData = {
    hook: () => any;
    title: string;
    itemComponent: any;
}

export type Item = {
    uuid: string;
}