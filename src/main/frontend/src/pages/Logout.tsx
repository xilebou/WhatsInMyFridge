import {useNavigate} from "react-router";
import {useEffect} from "react";

export function Logout() {
    const navigate = useNavigate();

    useEffect(() => {
        localStorage.clear()
        navigate("/")
    }, [])

    return <h4>Don't worry, we are logging you out...</h4>
}