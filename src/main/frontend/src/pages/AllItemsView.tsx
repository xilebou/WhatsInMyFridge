import {Grid} from "@mui/material";

export default function AllItemsView(itemViewData: ItemViewData) {
    const items: Item[] = itemViewData.hook();
    const Component = itemViewData.itemComponent;

    return (
        <Grid container spacing={5} sx={{alignContent: "center"}}>
            {items.map((i: Item) => {
                return (
                    <Component {...i} key={i.uuid}/>
                );
            })}
        </Grid>
    );
}

export type ItemViewData = {
    hook: () => any;
    itemComponent: any;
}

export type Item = {
    uuid: string;
}