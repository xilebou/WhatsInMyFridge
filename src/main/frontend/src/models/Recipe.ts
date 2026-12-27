import type {Ingredient} from "./Ingredient.ts";

export type Recipe = {
    name: string;
    instructions: string;
    imageURL: string;
    uuid: string | null;
    ingredients: Ingredient[];
    cookTime: number
    preparationTime: number
    portions: number
}