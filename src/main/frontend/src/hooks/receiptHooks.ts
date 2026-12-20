import type {ReceiptResult} from "../models/Receipt.ts";

export async function getReceiptResult(file: File, then: (result: ReceiptResult) => void) {
    if (file) {
        await convertTobase64String(file, (base64string) => {
            fetch("api/vision", {
                method: "POST",
                body: base64string
            }).then(async (res) => {
                const json: ReceiptResult = await res.json()
                then(json)
            });
        })
    }

}

export async function convertTobase64String(file: File, then: (str: string) => void) {
    let reader = new FileReader();
    let base64String = "";
    reader.onload = function () {
        base64String = (reader.result as string).replace("data:", "")
            .replace(/^.+,/, "");
        then(base64String)
    }
    reader.readAsDataURL(file);

}
