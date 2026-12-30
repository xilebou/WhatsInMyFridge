import authFetch from "./authRequest.ts";
import useSWR from "swr";
import type {User} from "../models/User.ts";

export type LoginType = {
    username: string,
    password: string
}

const fetcher = async (input: RequestInfo | URL, init?: RequestInit) => {
    const res = await authFetch(input, init);
    return await res.json();
};

export async function getJWT(username: string, password: string) {
    const login: LoginType = {
        username: username,
        password: password
    }

    const request: RequestInit = {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(login)
    }
    const jwt = await fetch("api/auth", request);
    return await jwt.json()
}

export function useCurrentUser(): User | null {
    const {data, error, isLoading} = useSWR('/api/auth/current', fetcher);
    if (error) return null;
    if (isLoading) return null;
    return data;
}

export type ModifyPasswordRequest = {
    username: string, currentPassword: string, newPassword: string, newPasswordConfirm: string
}

export async function modifyUserPassword(requestBody: ModifyPasswordRequest): Promise<boolean> {
    const request: RequestInit = {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(requestBody)
    }
    const res = await fetch("api/auth/modify-password", request);
    return res.ok;
}