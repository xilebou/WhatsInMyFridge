import {useNavigate} from "react-router";
import {useState} from "react";
import {Alert, Box, Button, Stack, TextField, Typography} from "@mui/material";
import {getJWT} from "../hooks/userHooks.ts";

export default function LoginPage() {
    const navigate = useNavigate();
    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState<string | null>(null);
    const [loading, setLoading] = useState(false);

    async function _login(event: React.FormEvent<HTMLFormElement>) {
        event.preventDefault();
        setError(null);
        setLoading(true);

        try {
            const response = await getJWT(username, password);
            const token = typeof response === "string"
                ? response
                : response?.token ?? response?.jwt ?? response?.accessToken;

            if (!token) {
                setError("Identifiants invalides");
                return;
            }

            localStorage.setItem("authToken", token);
            navigate("/");
        } catch {
            setError("Impossible de se connecter. Réessayez plus tard.");
        } finally {
            setLoading(false);
        }
    }

    return (
        <Box
            sx={{
                minHeight: "100vh",
                display: "flex",
                alignItems: "center",
                justifyContent: "center",
                backgroundColor: "background.default",
                p: 2,
            }}
        >
            <Box
                component="form"
                onSubmit={_login}
                sx={{
                    width: "100%",
                    maxWidth: 400,
                    p: 4,
                    backgroundColor: "background.paper",
                    border: "1px solid",
                    borderColor: "divider",
                }}
            >
                <Stack spacing={3}>
                    <Typography variant="h4" component="h1" align="center">
                        Connexion
                    </Typography>
                    <Typography variant="body2" color="text.secondary" align="center">
                        Accédez à votre garde-manger
                    </Typography>

                    {error && <Alert severity="error">{error}</Alert>}

                    <TextField
                        label="Nom d'utilisateur"
                        value={username}
                        onChange={(event) => setUsername(event.target.value)}
                        required
                        autoFocus
                        fullWidth
                    />
                    <TextField
                        label="Mot de passe"
                        type="password"
                        value={password}
                        onChange={(event) => setPassword(event.target.value)}
                        required
                        fullWidth
                    />

                    <Button
                        type="submit"
                        variant="contained"
                        size="large"
                        fullWidth
                        disabled={loading || !username || !password}
                    >
                        {loading ? "Connexion..." : "Se connecter"}
                    </Button>
                </Stack>
            </Box>
        </Box>
    );
}
