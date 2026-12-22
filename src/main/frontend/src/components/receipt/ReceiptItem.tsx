import {Typography} from "@mui/material";

export default function ReceiptItem({barcode, amount, name}: {barcode: string, amount: string, name: string}) {
    return <Typography>{barcode} - {amount} - {name}</Typography>
}