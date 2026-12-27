import {Alert, Button, Dialog, DialogActions, DialogContent, DialogTitle} from "@mui/material";
import {useRef, useState} from "react";

import {WebCamera, type WebCameraHandler} from "@shivantra/react-web-camera";
import {getReceiptResult} from "../../hooks/receiptHooks.ts";
import type {ReceiptResult} from "../../models/Receipt.ts";
import ReceiptRecap from "./ReceiptRecap.tsx";

export default function ReceiptScanner({setScannerOpen}: any) {
    const cameraHandler = useRef<WebCameraHandler>(null);
    const [showRecap, setShowRecap] = useState(false);
    const [recapData, setRecapData]: [ReceiptResult | null, any] = useState(null);
    const [isUploading, setIsUploading] = useState(false);
    const [scanError, setScanError] = useState<string | null>(null);

    async function handleCapture() {
        if (isUploading) return;
        const file = await cameraHandler.current?.capture();
        if (!file) return;

        setIsUploading(true);
        setScanError(null);
        try {
            const receipt = await getReceiptResult(file);
            setRecapData(receipt);
            setShowRecap(true);
        } catch {
            setScanError("Impossible d'analyser la facture. Veuillez réessayer.");
        } finally {
            setIsUploading(false);
        }
        // setScannerOpen(false);
    }

    return (
        <>
            {!showRecap &&
                <Dialog open={true} onClose={() => {if (!isUploading) setScannerOpen(false)}} maxWidth="md" fullWidth>
                    <DialogTitle>Scanner une facture</DialogTitle>
                    <DialogContent>
                        {scanError !== null && <Alert severity="error" sx={{mb: 2}}>{scanError}</Alert>}
                        <WebCamera

                            style={{padding: 10}}
                            videoStyle={{borderRadius: 5}}
                            captureMode="back"
                            ref={cameraHandler}
                        />
                    </DialogContent>
                    <DialogActions>
                        <Button
                            disabled={isUploading}
                            onClick={handleCapture}
                        >{isUploading ? "Analyse en cours..." : "Envoyer"}</Button>
                    </DialogActions>
                </Dialog>
            }
            {showRecap &&
                <ReceiptRecap setReceiptOpen={setShowRecap} receipt={recapData}/>
            }

        </>

    );
}
