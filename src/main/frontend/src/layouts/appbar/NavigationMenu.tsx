import {Drawer} from "@mui/material";

import * as React from 'react';
import ListSubheader from '@mui/material/ListSubheader';
import List from '@mui/material/List';
import ListItemButton from '@mui/material/ListItemButton';
import ListItemIcon from '@mui/material/ListItemIcon';
import ListItemText from '@mui/material/ListItemText';
import Collapse from '@mui/material/Collapse';
import ExpandLess from '@mui/icons-material/ExpandLess';
import ExpandMore from '@mui/icons-material/ExpandMore';
import StarBorder from '@mui/icons-material/StarBorder';
import {Dashboard, Kitchen, QrCode2, Restaurant} from "@mui/icons-material";
import {useState} from "react";
import Box from "@mui/material/Box";
import {useNavigate} from "react-router";

export default function NavigationMenu({drawerState}: any) {
    const [drawerOpen, setDrawerOpen] = drawerState;
    return (
        <>
            {drawerOpen &&
                <Drawer open={drawerOpen} onClose={() => setDrawerOpen(false)}>
                    <NestedList setDrawerOpen={setDrawerOpen}/>
                </Drawer>}
        </>
    );
}

function NestedList({setDrawerOpen}: any) {
    const [itemOpen, setItemOpen] = useState(false);
    const navigate = useNavigate();

    function toggleSubMenu(ev: React.MouseEvent<HTMLDivElement>) {
        setItemOpen(b => !b);
        ev.stopPropagation();
    }

    return (
        <List
            onClick={() => setDrawerOpen(false)}
            sx={{width: '100%', maxWidth: 360, bgcolor: 'background.paper', marginRight: 5}}
            component="nav"
            aria-labelledby="nested-list-subheader"
            subheader={
                <ListSubheader component="div" id="nested-list-subheader">
                    Navigation
                </ListSubheader>
            }
        >
            <ListItemButton onClick={() => navigate("/")}>
                <ListItemIcon>
                    <Dashboard/>
                </ListItemIcon>
                <ListItemText primary="Tableau de bord"/>
            </ListItemButton>
            <ListItemButton onClick={() => navigate("/pantry")}>
                <ListItemIcon>
                    <Kitchen/>
                </ListItemIcon>
                <ListItemText primary="Garde-Manger"/>
            </ListItemButton>
            <ListItemButton onClick={() => navigate("/recipes")}>
                <ListItemIcon>
                    <Restaurant/>
                </ListItemIcon>
                <ListItemText primary="Recettes"/>
            </ListItemButton>
            <ListItemButton onClick={() => navigate("/add-ingredients")}>
                <ListItemIcon>
                    <QrCode2/>
                </ListItemIcon>
                <ListItemText primary="Ajouter des ingrédients"/>
                <Box onClick={toggleSubMenu}>
                    {itemOpen ? <ExpandLess/> : <ExpandMore/>}
                </Box>
            </ListItemButton>
            <Collapse in={itemOpen} timeout="auto" unmountOnExit>
                <List component="div" disablePadding>
                    <ListItemButton sx={{pl: 4}}
                                    onClick={() => navigate("/add-ingredients/favorite")}>
                        <ListItemIcon>
                            <StarBorder/>
                        </ListItemIcon>
                        <ListItemText primary="Favorites"/>
                    </ListItemButton>
                </List>
            </Collapse>
        </List>
    );
}
