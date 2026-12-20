import {Button, Dialog, DialogActions, DialogContent, DialogTitle} from "@mui/material";
import {useRef, useState} from "react";

import {WebCamera, type WebCameraHandler} from "@shivantra/react-web-camera";
import {getReceiptResult} from "../../hooks/receiptHooks.ts";
import type {ReceiptResult} from "../../models/Receipt.ts";
import ReceiptRecap from "./ReceiptRecap.tsx";

export default function ReceiptScanner({setScannerOpen}: any) {
    const cameraHandler = useRef<WebCameraHandler>(null);
    const [showRecap, setShowRecap] = useState(false);
    const [recapData, setRecapData]: [ReceiptResult | null, any] = useState(null);

    async function handleCapture() {
        const file = await cameraHandler.current?.capture();
        if (file) {
            getReceiptResult(file, (receipt: ReceiptResult) => {
                setRecapData(receipt);
                setShowRecap(true);
            });
        }
        // setScannerOpen(false);
    }

    return (
        <>
            {!showRecap &&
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
            }
            {showRecap &&
                <ReceiptRecap setReceiptOpen={setShowRecap} receipt={recapData}/>
            }

        </>

    );
}
