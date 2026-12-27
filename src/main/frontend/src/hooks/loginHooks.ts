export type LoginType = {
    username: string,
    password: string
}

export async function getJWT(username: string, password: string) {
    const login: LoginType = {
        username: username,
        password: password
    }

    const request: RequestInit = {
        method: "POST",
        headers: {
            "Content-Type":  "application/json"
        },
        body: JSON.stringify(login)
    }
    const jwt = await fetch("api/auth", request);
    return await jwt.json()
}