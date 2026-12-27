import {Container, Divider, Stack, Typography} from "@mui/material";
import {useCurrentUser} from "../hooks/userHooks.ts";

export default function Profile() {
    const user = useCurrentUser();

    return (<Container>
        <Typography variant={"h2"} sx={{mt: 2}}>Mon profile</Typography>
        <Divider sx={{mb: 5}}/>
        <Stack spacing={3} >
            <Typography sx={{mt: 2}}>{user?.username}</Typography>
            <Typography sx={{mt: 2}}>{user?.email}</Typography>
            <Typography sx={{mt: 2}}>Mon profile</Typography>

        </Stack>
    </Container>)
}