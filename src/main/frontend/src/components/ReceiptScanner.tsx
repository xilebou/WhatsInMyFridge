import {Button, Dialog, DialogActions, DialogContent, DialogTitle} from "@mui/material";
import {useRef} from "react";

import {WebCamera, type WebCameraHandler} from "@shivantra/react-web-camera";

export default function ReceiptScanner({setScannerOpen} : any) {
    const cameraHandler = useRef<WebCameraHandler>(null);

    async function handleCapture() {
        const file = await cameraHandler.current?.capture();
        if (file) {
            getReceiptResult(file, (receipt) => {
                console.log(receipt)
            })
        }
        setScannerOpen(false);
    }

    return (
        <Dialog open={true} onClose={() => setScannerOpen(false)} maxWidth="md" fullWidth>
            <DialogTitle>Scanner une facture</DialogTitle>
            <DialogContent>
                <WebCamera

                    style={{padding: 10}}
                    videoStyle={{borderRadius: 5}}
                    captureMode="back"
                    ref={cameraHandler}
                />
            </DialogContent>
            <DialogActions>
                <Button
                    onClick={handleCapture}
                >Envoyer</Button>
            </DialogActions>
        </Dialog>
    );
}


export interface ReceiptResult {
    barcodeAndAmount: any
    address: string;
    parserUsed: string;
}
async function getReceiptResult(file: File, then: (result: ReceiptResult) => void) {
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
async function convertTobase64String(file: File, then: (str: string) => void) {
    let reader = new FileReader();
    let base64String = "";
    reader.onload = function () {
        base64String = (reader.result as string).replace("data:", "")
            .replace(/^.+,/, "");
        then(base64String)
    }
    reader.readAsDataURL(file);

}
