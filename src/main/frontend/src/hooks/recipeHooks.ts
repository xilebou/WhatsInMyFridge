import useSWR from "swr";
import type {Recipe} from "../models/Recipe.ts";

const fetcher = async (input: RequestInfo | URL, init?: RequestInit) => {
    const res = await fetch(input, init);
    return await res.json();
};

export function useRecipes(): Recipe[] {
    const { data, error, isLoading } = useSWR('/api/recipes', fetcher);
    if (error) return [];
    if (isLoading) return [];
    return data;
}