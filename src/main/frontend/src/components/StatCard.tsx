import {Card, CardContent, Typography} from "@mui/material";

export default function StatCard({label, value}: { label: string; value: number }) {
    return (
        <Card variant="outlined" sx={{flex: 1, borderRadius: 0, minWidth: 160}}>
            <CardContent>
                <Typography variant="h3">{value}</Typography>
                <Typography variant="body2" sx={{color: "text.secondary"}}>{label}</Typography>
            </CardContent>
        </Card>
    );
}
