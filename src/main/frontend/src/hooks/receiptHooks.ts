import type {ReceiptResult} from "../models/Receipt.ts";
import authFetch from "./authRequest.ts";

export async function getReceiptResult(file: File): Promise<ReceiptResult> {
    const base64string = await convertTobase64String(file);
    const res = await authFetch(`${import.meta.env.BASE_URL}api/vision`, {
        method: "POST",
        body: base64string
    });
    if (!res.ok) {
        throw new Error(`Receipt scan failed (HTTP ${res.status})`);
    }
    return await res.json();
}

export function convertTobase64String(file: File): Promise<string> {
    return new Promise((resolve, reject) => {
        const reader = new FileReader();
        reader.onload = function () {
            const base64String = (reader.result as string).replace("data:", "")
                .replace(/^.+,/, "");
            resolve(base64String);
        }
        reader.onerror = () => reject(reader.error ?? new Error("Unable to read file"));
        reader.readAsDataURL(file);
    });
}
