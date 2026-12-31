export type Ingredient = {
    uuid: string;
    barcode: string;
    description: string;
    quantity: number;
    unit: string;
    expiryDate: string;
    name: string;
    genericUuid: string | undefined;
    pantryUuid: string;
    imageURL: string;
    defaultServing?: number;
}

export const emptyIngredient: Ingredient = {
    barcode: "",
    description: "",
    expiryDate: "",
    genericUuid: undefined,
    imageURL: "",
    name: "",
    pantryUuid: "",
    quantity: 0,
    unit: "UNIT",
    uuid: "",
    defaultServing: 1
}