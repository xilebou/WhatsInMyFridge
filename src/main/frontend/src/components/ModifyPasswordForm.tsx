import {type ModifyPasswordRequest, modifyUserPassword} from "../hooks/userHooks.ts";
import {Alert, Button, Stack, TextField} from "@mui/material";
import type {User} from "../models/User.ts";
import {useState} from "react";

export default function ModifyPasswordForm({user}: {user : User | null}) {
    const [Feedback, setFeedback]: [any, any] = useState(null)

    function modifyPassword(ev: React.SubmitEvent) {
        ev.preventDefault();
        const modifyPasswordRequest: ModifyPasswordRequest = {
            currentPassword: (document.getElementById("f-currentPassword") as any).value,
            newPassword: (document.getElementById("f-newPassword") as any).value,
            newPasswordConfirm: (document.getElementById("f-newPasswordConfirm") as any).value,
            username: user?.username ?? ""
        }
        modifyUserPassword(modifyPasswordRequest).then(success => {
            if (success) {
                setFeedback(<Alert severity={"success"}>Mot de passe modifié avec succès</Alert>);
            } else {
                setFeedback(<Alert severity={"error"}>Nous n'avons pas pu modifier le mot de passe</Alert>);
            }
        });
    }

    return (<form onSubmit={modifyPassword}>
        {Feedback && Feedback}
        <Stack spacing={2} sx={{backgroundColor: "background.paper", mb: 2, p:2}}>
            <TextField type={"password"} label={"Mot de passe actuel"} id={"f-currentPassword"}/>
            <TextField type={"password"} label={"Nouveau mot de passe"} id={"f-newPassword"}/>
            <TextField type={"password"} label={"Confirmer le nouveau mot de passe"} id={"f-newPasswordConfirm"}/>
            <Button sx={{sm: {alignSelf: "center"}, md: {alignSelf: "flex-end"}, width: 0.4}} type="submit" variant="contained">Modifier mon mot de passe</Button>
        </Stack>
    </form>);
}