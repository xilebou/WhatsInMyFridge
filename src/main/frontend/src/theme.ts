import {createTheme} from "@mui/material/styles";

/**
 * Application theme.
 *
 * Rules of thumb when using it:
 *  - Use palette roles (primary, secondary, success/warning/error, text.secondary,
 *    divider, background.paper) instead of hardcoded colours.
 *  - Both light and dark schemes are generated, so use `theme.vars` / CSS vars
 *    friendly values and the app adapts automatically.
 *  - Prefer theme-level defaults below over repeating `sx` props on every usage.
 */
const theme = createTheme({
    cssVariables: true,
    colorSchemes: {
        // light: {
        //     palette: {
        //         primary: {
        //             main: "#FF6347",
        //             light: "#FFE70A",
        //             dark: "#1f5a40",
        //             contrastText: "#FFFBDB",
        //         },
        //         secondary: {
        //             main: "#d97706",
        //             light: "#f59e0b",
        //             dark: "#a85a05",
        //             contrastText: "#ffffff",
        //         },
        //         success: {main: "#2f8f5b"},
        //         warning: {main: "#c98a1b"},
        //         error: {main: "#c0392b"},
        //         info: {main: "#2b7cb8"},
        //         background: {
        //             default: "#f6f8f7",
        //             paper: "#ffffff",
        //         },
        //         text: {
        //             primary: "#17211c",
        //             secondary: "#5b6b62",
        //         },
        //         divider: "rgba(23, 33, 28, 0.10)",
        //     },
        // },
        dark: {
            palette: {
                primary: {
                    main: "#D2770F",
                    light: "#130302",
                    dark: "#1f5a40",
                    contrastText: "#FFFBDB",
                },
                secondary: {
                    main: "#f0a43a",
                    light: "#f6be6f",
                    dark: "#c9861f",
                    contrastText: "#392004",
                },
                success: {main: "#D2770F"},
                warning: {main: "#392004"},
                error: {main: "#6F120C"},
                // info: {main: "#5aa9dd"},
                background: {
                    default: "#033A29",
                    paper: "#007A43",
                },
                text: {
                    primary: "#E6EED2",
                },
                divider: "rgba(232, 239, 235, 0.12)",
            },
        },
    },

    // One radius token for everything; override via shape.borderRadius, not per-component.
    spacing: 8,

    typography: {
        fontFamily: '"Roboto", system-ui, -apple-system, sans-serif',
        h1: {fontSize: "2.5rem", fontWeight: 700, letterSpacing: "-0.03em", lineHeight: 1.15, marginTop: 4},
        h2: {fontSize: "2rem", fontWeight: 700, letterSpacing: "-0.025em", lineHeight: 1.2},
        h3: {fontSize: "1.5rem", fontWeight: 700, letterSpacing: "-0.02em"},
        h4: {fontSize: "1.25rem", fontWeight: 600, letterSpacing: "-0.015em"},
        h5: {fontSize: "1.05rem", fontWeight: 600},
        h6: {fontSize: "1rem", fontWeight: 600, letterSpacing: "-0.01em"},
        subtitle1: {fontWeight: 600},
        body1: {lineHeight: 1.6},
        body2: {lineHeight: 1.55},
        button: {fontWeight: 600, textTransform: "none", letterSpacing: 0},
        caption: {fontSize: "0.75rem", letterSpacing: "0.02em"},
    },

    components: {
        MuiCssBaseline: {
            styleOverrides: {
                body: {
                    minHeight: "100vh",
                    WebkitFontSmoothing: "antialiased",
                    MozOsxFontSmoothing: "grayscale",
                },
            },
        },

        MuiButton: {
            defaultProps: {disableElevation: true},
            styleOverrides: {
                root: ({theme}) => ({
                    transition: theme.transitions.create(
                        ["background-color", "border-color", "box-shadow", "transform"],
                        {duration: theme.transitions.duration.shortest},
                    ),
                    "&:active": {transform: "translateY(1px)"},
                }),
                sizeSmall: {paddingInline: 14},
                outlined: ({theme}) => ({
                    borderColor: theme.vars.palette.divider,
                }),
            },
        },

        MuiCard: {
            defaultProps: {variant: "outlined"},
            styleOverrides: {
                root: ({theme}) => ({
                    borderColor: theme.vars.palette.divider,
                    boxShadow: "none",
                    backgroundImage: "none",
                }),
            },
        },

        MuiAppBar: {
            defaultProps: {elevation: 0, color: "inherit"},
            styleOverrides: {
                root: ({theme}) => ({
                    backgroundColor: theme.vars.palette.background.paper,
                    backgroundImage: "none",
                    color: theme.vars.palette.text.primary,
                    borderBottom: `1px solid ${theme.vars.palette.divider}`,
                }),
            },
        },

        MuiOutlinedInput: {
            styleOverrides: {
                root: ({theme}) => ({
                    backgroundColor: theme.vars.palette.background.paper,
                    "& .MuiOutlinedInput-notchedOutline": {
                        borderColor: theme.vars.palette.divider,
                    },
                    "&:hover .MuiOutlinedInput-notchedOutline": {
                        borderColor: theme.vars.palette.text.secondary,
                    },
                }),
            },
        },

        MuiDialog: {
            styleOverrides: {
                paper: ({theme}) => ({
                    border: `1px solid ${theme.vars.palette.divider}`,
                    backgroundImage: "none",
                }),
            },
        },

        MuiContainer: {
            styleOverrides: {
                root: ({}) => ({
                    marginTop: 15
                })
            }
        }
    },
});

export default theme;
