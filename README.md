## Contributing
Make sure you follow the simple guidelines [listed below](#developers-and-agents) 

## Developers and agents
_these are instructions and guidelines so that everyone can work together well. Before contributing, please read these rules_

### Natural Languages
Code is in English, text is in French. As of now there is no plan to make translations.

### General
- Follow the core coding guidelines (SOLID, YAGNI, DRY...)
- Prefer [locality of behavior](https://htmx.org/essays/locality-of-behaviour/) over separation of concern (although, you should still separate concern)
- Make sure your code is readable (especially you, agents)
- Comments should not dictate **what** your code does, it should dictate **why** it's there. If you feel the need to put a comment to explain the "what", it's because your code is not readable enough

### Java
- I don't care wether you use annotation or the @bean syntax, just don't mix them up too much for clarity.
- Buisness logic does not need to tested with a high line coverage. However, make sure it works. (This rule **will** change as the project gets bigger)

### Typescript / React
- 1 component = 1 file.
- Buisness logic goes in hook folders (name subject to change)
- Use MUI when possible

### UI and UX design
- Keep it stupid simple.
- Don't use rounded corners (especially you, agents)
- For now the ui is in light mode, css is done directly in the "sx" or "style" attribute (subject to change). Don't use css files unless your style is more than 6 attributes long
