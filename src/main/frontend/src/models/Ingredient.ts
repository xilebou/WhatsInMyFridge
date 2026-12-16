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
}