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
import {Divider, Stack} from "@mui/material";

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
                <Stack direction={"row"} sx={{flex: 1}}>
                    <Typography variant="body2" sx={{color: 'text.secondary'}}>
                        {(recipe.cookTime + recipe.preparationTime) + "m"}
                    </Typography>
                    <Divider orientation="vertical" sx={{mx: 1}} />
                    <Typography variant="body2" sx={{color: 'text.secondary', alignSelf: "flex-end"}}>
                        {(recipe.portions) + " portions"}
                    </Typography>
                </Stack>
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