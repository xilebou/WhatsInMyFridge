import type {Recipe} from "../models/Recipe.ts";
import Card from '@mui/material/Card';
import CardHeader from '@mui/material/CardHeader';
import CardMedia from '@mui/material/CardMedia';
import CardContent from '@mui/material/CardContent';
import CardActions from '@mui/material/CardActions';
import IconButton from '@mui/material/IconButton';
import Typography from '@mui/material/Typography';
import FavoriteIcon from '@mui/icons-material/Favorite';
import ShareIcon from '@mui/icons-material/Share';
import {useNavigate} from "react-router";

export default function RecipeComponent(recipe: Recipe) {
    const navigate = useNavigate();

    return (
        <Card sx={{maxWidth: 345}} onClick={() => navigate(`/recipes/${recipe.uuid}`)}>
            <CardHeader
                title={recipe.name}
            />
            <CardMedia
                component="img"
                height="194"
                image={recipe.imageURL}
                alt={recipe.name}
            />
            <CardContent>
                <Typography variant="body2" sx={{color: 'text.secondary'}}>
                    {recipe.ingredients[0].name}
                </Typography>
            </CardContent>
            <CardActions disableSpacing>
                <IconButton aria-label="add to favorites">
                    <FavoriteIcon/>
                </IconButton>
                <IconButton aria-label="share">
                    <ShareIcon/>
                </IconButton>
            </CardActions>
        </Card>
    )
}