import {Dialog, DialogContent, DialogTitle, Divider, Typography} from "@mui/material";
import type {ReceiptResult} from "../../models/Receipt.ts";
import ReceiptItem from "./ReceiptItem.tsx";

export default function ReceiptRecap(receipt: {setReceiptOpen: any, receipt: ReceiptResult | null}) {
    const keys = Object.keys(receipt.receipt?.barcodeAndAmount);
    return (
        <Dialog
            open={true} onClose={() => receipt.setReceiptOpen(false)} maxWidth="md" fullWidth>
            <DialogTitle>Récapitulatif de la facture</DialogTitle>
            <DialogContent
                sx={{pl: 10}}
            >
                <Typography variant="h4">Items</Typography>
                <Divider sx={{mb: 2}}/>
                {keys.map(r => {
                    const amount = receipt.receipt?.barcodeAndAmount[r];
                    const name = receipt.receipt?.barcodeAndName[r];
                    return <ReceiptItem barcode={r} key={r} amount={amount} name={name}/>
                })}
                {keys.length == 0 && <Typography>Aucun item n'a été detecté dans cette facture</Typography>}
            </DialogContent>
        </Dialog>
    );
}