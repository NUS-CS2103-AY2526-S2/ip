## AI Tool Usage Log

### Test Cases Generation (January 30, 2026)
**Tool Used:** GitHub Copilot

**Increment:** Unit test cases

**What worked:**
- AI quickly generated appropriate test structure with minimal guidance
- Generated assertions that match the expected behavior of each command

**What didn't work:**
- Initial generation required some context about task classes to ensure correct test assertions

**Time saved:**
- Estimated ~30-40 minutes saved compared to manual test writing
- Would have taken 45-60 minutes manually, completed in ~5 minutes with AI assistance

### Javadoc Documentation (January 30, 2026)
**Tool Used:** GitHub Copilot

**Increment:** Added comprehensive Javadoc comments to all public classes and methods

**Time saved:**
- Estimated ~45-60 minutes saved writing Javadoc for all classes and methods

### GUI Polishing (February 21, 2026)
**Tool Used:** GitHub Copilot

**Increment:** Visual improvements to the JavaFX interface

**What was done:**
- Added background image with transparent chat bubbles themed to Charmander (user) and Squirtle (bot)
- Restyled input bar with pill-shaped text field and round send button
- Reduced avatar size and aligned it with the chat bubble
- Made window resizable with content reflowing correctly
- Custom scrollbar with transparent track and semi-transparent thumb via CSS
- Reformatted help output into a readable list

**What worked:**
- AI accurately translated design intent into concrete FXML/CSS/Java changes
- Iterative refinements (opacity, button icon, bubble transparency) were applied quickly with no regressions

**What didn't work:**
- First attempt at the background used `this` instead of the injected `mainPane` node, requiring a follow-up fix

**Time saved:**
- Estimated ~2 hours saved on manual FXML/CSS trial-and-error