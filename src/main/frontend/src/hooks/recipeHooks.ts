import useSWR from "swr";
import type {Recipe} from "../models/Recipe.ts";
import authFetch from "./authRequest.ts";

const fetcher = async (input: RequestInfo | URL, init?: RequestInit) => {
    const res = await authFetch(input, init);
    return await res.json();
};

export function useRecipes(): Recipe[] {
    const {data, error, isLoading} = useSWR('/api/recipes', fetcher);
    if (error) return [];
    if (isLoading) return [];
    return data;
}

export function useRecipe(uuid: string | undefined): Recipe | null {
    const {data, error, isLoading} = useSWR(`/api/recipes/${uuid}`, fetcher);
    if (error) return null;
    if (isLoading) return null;
    return data;
}

export function useRecipesContainingIngredient(ingredientUuids: (string | undefined)[]): Recipe[] {
    const params = new URLSearchParams();
    if (ingredientUuids) {
        ingredientUuids.forEach((uuid) => {
            params.append("pantryIngredientUuid", uuid ?? "");
        });
    }
    const {
        data,
        error,
        isLoading
    } = useSWR(ingredientUuids && ingredientUuids.length > 0 ? `/api/recipes/search?${params.toString()}` : null, fetcher);
    if (isLoading) return [];
    if (error) return [];
    if (data.error) return [];
    return data ?? [];
}

export function useAvailableRecipes() {
    const {data, error, isLoading} = useSWR(`/api/recipes/available`, fetcher);
    if (isLoading) return [];
    if (error) return [];
    if (data.error) return [];
    return data ?? [];
}

export function useRecipeAdder() {
    return async function (recipe: Recipe) {
        const request: RequestInit = {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(recipe)
        }
        return await authFetch(`${import.meta.env.BASE_URL}api/recipes`, request);
    }
}

export function useRecipeCooker(uuid: string) {
    return async function () {
        return await authFetch(`${import.meta.env.BASE_URL}api/recipes/cook/${uuid}`, {
            method: "POST"
        });
    }
}

export async function canCookRecipe(uuid: string) {
    return await fetch(`${import.meta.env.BASE_URL}api/recipes/cancook/${uuid}`);
}