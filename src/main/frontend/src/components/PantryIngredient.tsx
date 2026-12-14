import Card from '@mui/material/Card';
import CardHeader from '@mui/material/CardHeader';
import CardMedia from '@mui/material/CardMedia';
import CardContent from '@mui/material/CardContent';
import Typography from '@mui/material/Typography';
import type {Ingredient} from "../models/Ingredient.ts";
import {useNavigate} from "react-router";

export default function PantryIngredient(ingredient: Ingredient) {
    const navigate = useNavigate();

    return (
        <Card sx={{ maxWidth: 345 }} onClick={() => {
            navigate(`/ingredient/${ingredient.uuid}`)
        }}>
            <CardHeader
                title={ingredient.name}
                subheader={ingredient.expiryDate + " - " + ingredient.barcode}
            />
            <CardMedia
                component="img"
                height="194"
                image={"/static/images/cards/" + ingredient.imageURL}
                alt={ingredient.name}
            />
            <CardContent>
                <Typography variant="body2" sx={{ color: 'text.secondary' }}>
                    {ingredient.description}
                </Typography>
            </CardContent>
        </Card>
    );
}
