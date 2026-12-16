import {type RefObject, useState} from "react";
import type {Ingredient} from "../models/Ingredient.ts";
import Autocomplete from '@mui/material/Autocomplete';
import {TextField} from "@mui/material";
import {useGenericIngredients} from "../hooks/ingredientHooks.ts";

export default function GenericIngredientPicker({ref}: {ref: RefObject<Ingredient | null>}) {
    const [open, setOpen] = useState(false);
    const [loading, setLoading] = useState(false);
    const fetchGenericIngredients = useGenericIngredients();
    const [options, setOptions]: [Ingredient[], (a: any) => (any)] = useState([]);

    function handleOpen() {
        setOpen(true);
        (async () => {
            setLoading(true);
            const ingredients = await fetchGenericIngredients(); // For demo purposes.
            setLoading(false);

            setOptions([...ingredients]);
        })();
    }

    function handleClose() {
        setOpen(false);
        setOptions([]);
    }


    return (
        <Autocomplete
            sx={{ width: 300 }}
            open={open}
            onOpen={handleOpen}
            onClose={handleClose}
            options={options}
            loading={loading}
            getOptionKey={o => o.uuid}
            getOptionLabel={o => o.name}
            onChange={(_event, newValue) => {
                ref.current = newValue;
            }}
            renderInput={(params) => (
                <TextField
                    {...params}

                    label="Générique"
                />
            )}
        />
    );
}