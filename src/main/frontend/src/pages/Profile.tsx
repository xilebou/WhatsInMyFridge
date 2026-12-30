import {Container, Divider, Stack, Typography} from "@mui/material";
import {useCurrentUser} from "../hooks/userHooks.ts";
import ModifyPasswordForm from "../components/ModifyPasswordForm.tsx";

export default function Profile() {
    const user = useCurrentUser();

    return (<Container>
        <Typography variant={"h2"} sx={{mt: 2}}>Mon profil</Typography>
        <Divider sx={{mb: 5}}/>
        <Stack spacing={3}>
            <Stack direction="row" sx={{mt: 2}}>
                <Typography sx={{fontStyle: "italic"}}>{user?.username} - {user?.email}</Typography>
            </Stack>
            <Typography variant={"h3"} sx={{mt: 2}}>Sécurité</Typography>
            <Typography variant={"h4"} sx={{mt: 2}}>Modifier mon mot de passe</Typography>
            <ModifyPasswordForm user={user}/>
        </Stack>
    </Container>)
}