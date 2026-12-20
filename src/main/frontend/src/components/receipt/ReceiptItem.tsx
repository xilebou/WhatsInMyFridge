import {Typography} from "@mui/material";

export default function ReceiptItem({barcode, amount}: {barcode: string, amount: string}) {
    return <Typography>{barcode} - {amount}</Typography>
}