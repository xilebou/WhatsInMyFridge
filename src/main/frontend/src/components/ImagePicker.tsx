import {useState} from "react";
import {Stack, TextField} from "@mui/material";

const placeHolderImage = "https://t4.ftcdn.net/jpg/06/57/37/01/360_F_657370150_pdNeG5pjI976ZasVbKN9VqH1rfoykdYU.jpg";

export default function ImagePicker({name, label, defaultValue = placeHolderImage, imageValueRef, height = 350, width = 350}: any) {
    let [currentImage, setCurrentImage] = useState(defaultValue);
    imageValueRef.current = currentImage;

    async function isValidImage(src: string) {
        const img = new Image();

        return new Promise((resolve) => {
            img.onload = () => resolve(true);
            img.onerror = () => resolve(false);

            img.src = src ?? null;
        });
    }

    try {
        isValidImage(currentImage).then((isValid) => {
            if (isValid) {
                setCurrentImage(currentImage)
            } else {
                setCurrentImage(placeHolderImage);
            }
        });
    } catch (e) {
        setCurrentImage(placeHolderImage);
    }


    return (
        <>
            <Stack sx={{marginLeft: 10, marginRight: 40}}>
                <img src={currentImage === "" ? null: currentImage} loading={"lazy"} width={width} height={height}/>
                <TextField id="standard-basic" label={label} variant="standard"
                           sx={{width: width}}
                           name={name}
                           onChange={(ev) => {
                               setCurrentImage(ev.currentTarget.value ?? null)
                           }}/>
            </Stack>
        </>
    );
}

