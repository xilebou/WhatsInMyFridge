export default function authRequest(url: RequestInfo | URL, init?: RequestInit) {
    const newInit: RequestInit = {
        ...init,
        headers: {
            ...init?.headers,
            "Authorization": "Bearer " + localStorage.getItem("authToken")
        }
    }
    return fetch(url, newInit)
}
