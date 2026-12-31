import type {Ingredient} from "../models/Ingredient.ts";
import useSWR from "swr";
import authFetch from "./authRequest.ts";

const fetcher = async (input: RequestInfo | URL, init?: RequestInit) => {
    const res = await authFetch(input, init);
    return await res.json();
};

export function usePantryIngredients(): Ingredient[] {
    const {data, error, isLoading} = useSWR('/api/pantry-ingredients', fetcher);
    if (error) return [];
    if (isLoading) return [];
    return data;
}

export function usePantryIngredient(uuid: string | undefined) {
    const {data, error, isLoading} = useSWR(`/api/pantry-ingredients/${uuid}`, fetcher);
    if (error) throw new Error("error while fetching ingredient");
    if (isLoading) return null;
    return data;
}

export function useGenericIngredients(): () => Promise<Ingredient[]> {
    return async function (): Promise<Ingredient[]> {
        const response = await authFetch(`${import.meta.env.BASE_URL}api/ingredients`);
        const json = await response.json();
        return [
            ...json
        ]
    }
}

export function applyDefaultServing(quantity: number, unit: string, generic: Ingredient | null | undefined): number {
    if (!generic || !generic.unit || generic.unit === "UNIT") return quantity;
    if (unit.trim().toUpperCase() !== "UNIT") return quantity;
    const serving = generic.defaultServing && generic.defaultServing > 0 ? generic.defaultServing : 1;
    return quantity * serving;
}

export function useIngredientAdder() {
    return async function (ingredient: Ingredient | Ingredient[]) {
        const request: RequestInit = {
            method: "POST",
            headers: {
                "Content-Type":  "application/json"
            },
            body: JSON.stringify(ingredient)
        }
        return await authFetch(`${import.meta.env.BASE_URL}api/pantry-ingredients`, request);
    }
}

export function useIngredientModifier() {
    return async function (ingredient: Ingredient) {
        const request: RequestInit = {
            method: "PUT",
            headers: {
                "Content-Type":  "application/json"
            },
            body: JSON.stringify(ingredient)
        }
        return await authFetch(`${import.meta.env.BASE_URL}api/pantry-ingredients/${ingredient.uuid}`, request);
    }
}

export function useIngredientRemover() {
    return (_ingredient: Ingredient) => {

    }
}

