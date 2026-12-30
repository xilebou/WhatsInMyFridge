import {Alert, Button, Container, Divider, Stack, TextField, Typography} from "@mui/material";
import {type ModifyPasswordRequest, modifyUserPassword, useCurrentUser} from "../hooks/userHooks.ts";
import {useState} from "react";

export default function Profile() {
    const user = useCurrentUser();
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

    return (<Container>
        <Typography variant={"h2"} sx={{mt: 2}}>Mon profil</Typography>
        <Divider sx={{mb: 5}}/>
        <Stack spacing={3}>
            <Stack direction="row" sx={{mt: 2}}>
                <Typography sx={{fontStyle: "italic"}}>{user?.username} - {user?.email}</Typography>
            </Stack>
            <Typography variant={"h3"} sx={{mt: 2}}>Sécurité</Typography>
            <Typography variant={"h4"} sx={{mt: 2}}>Modifier mon mot de passe</Typography>
            <form onSubmit={modifyPassword} >
                {Feedback && Feedback}
                <Stack spacing={1}>
                    <TextField type={"password"} label={"Mot de passe actuel"} id={"f-currentPassword"}/>
                    <TextField type={"password"} label={"Nouveau mot de passe"} id={"f-newPassword"}/>
                    <TextField type={"password"} label={"Confirmer le nouveau mot de passe"} id={"f-newPasswordConfirm"}/>
                </Stack>
                <Button type={"submit"}>Modifier mon mot de passe</Button>
            </form>

        </Stack>
    </Container>)
}