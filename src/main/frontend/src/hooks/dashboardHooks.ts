import dayjs from "dayjs";
import type {Ingredient} from "../models/Ingredient.ts";
import {usePantryIngredients} from "./ingredientHooks.ts";

export const EXPIRING_SOON_DAYS = 7;

export function useExpiringIngredients(withinDays: number = EXPIRING_SOON_DAYS): Ingredient[] {
    return usePantryIngredients()
        .filter(i => i.expiryDate && dayjs(i.expiryDate).diff(dayjs().startOf("day"), "day") <= withinDays)
        .sort((a, b) => dayjs(a.expiryDate).diff(dayjs(b.expiryDate)));
}
