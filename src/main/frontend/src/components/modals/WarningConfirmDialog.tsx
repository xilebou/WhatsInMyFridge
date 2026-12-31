import Button from '@mui/material/Button';
import Dialog from '@mui/material/Dialog';
import DialogActions from '@mui/material/DialogActions';
import DialogContent from '@mui/material/DialogContent';
import DialogContentText from '@mui/material/DialogContentText';
import DialogTitle from '@mui/material/DialogTitle';

export type WarningConfirmDialogProps = {
    open: boolean,
    setOpen: (open: boolean) => void,
    message: string,
    onAgree: () => void,
    onDisagree: () => void,
}

export default function WarningConfirmDialog({setOpen, open, onDisagree, onAgree, message}: WarningConfirmDialogProps) {
    const handleClose = () => {
        setOpen(false);
    };

    function handleAgree() {
        onAgree()
        handleClose()
    }

    function handleDisagree() {
        onDisagree()
        handleClose()
    }

    return (
        <Dialog
            open={open}
            onClose={handleClose}
            aria-labelledby="alert-dialog-title"
            aria-describedby="alert-dialog-description"
            role="alertdialog"
        >
            <DialogTitle id="alert-dialog-title">
                {"Attention"}
            </DialogTitle>
            <DialogContent>
                <DialogContentText id="alert-dialog-description">
                    {message}
                </DialogContentText>
            </DialogContent>
            <DialogActions>
                <Button onClick={handleDisagree}
                        color="warning"
                        autoFocus>
                    Annuler
                </Button>
                <Button onClick={handleAgree}
                        variant={"contained"}
                >
                    Continuer
                </Button>
            </DialogActions>
        </Dialog>
    );
}
