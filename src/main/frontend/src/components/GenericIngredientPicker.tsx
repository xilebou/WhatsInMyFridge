import {type RefObject, useEffect, useState} from "react";
import type {Ingredient} from "../models/Ingredient.ts";
import Autocomplete from '@mui/material/Autocomplete';
import {TextField} from "@mui/material";
import {useGenericIngredients} from "../hooks/ingredientHooks.ts";

export default function GenericIngredientPicker({ref, label = "Générique", onChange = (_) => {}}: { ref: RefObject<Ingredient | null>, label?: string, onChange?: (pickedIngredient: Ingredient) => void}) {
    const [open, setOpen] = useState(false);
    const [loading, setLoading] = useState(false);
    const fetchGenericIngredients = useGenericIngredients();
    const [options, setOptions] = useState<Ingredient[]>([]);
    const [value, setValue] = useState<Ingredient | null>(ref.current || null);

    useEffect(() => {
        (async () => {
            setLoading(true);
            try {
                const ingredients = await fetchGenericIngredients();
                setOptions(ingredients);
                if (ref.current && ref.current.uuid) {
                    const found = ingredients.find(i => i.uuid === ref.current?.uuid);
                    if (found) {
                        ref.current = found;
                        setValue(found);
                    }
                }
            } finally {
                setLoading(false);
            }
        })();
    }, []);

    function handleOpen() {
        setOpen(true);
    }

    function handleClose() {
        setOpen(false);
    }


    return (
        <Autocomplete
            sx={{width: 300}}
            open={open}
            onOpen={handleOpen}
            onClose={handleClose}
            options={options}
            loading={loading}
            value={value}
            getOptionKey={o => o.uuid}
            getOptionLabel={o => o.name}
            isOptionEqualToValue={(option, val) => option.uuid === val.uuid}
            onChange={(_event, newValue) => {
                ref.current = newValue;
                setValue(newValue);
                if (newValue) {
                    onChange(newValue)
                }
            }}
            renderInput={(params) => (
                <TextField
                    {...params}
                    label={label}
                />
            )}
        />
    );
}