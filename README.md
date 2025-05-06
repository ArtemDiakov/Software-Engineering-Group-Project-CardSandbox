# CardSandbox

This project is a card manipulation game where players can shuffle, move, flip, reveal, rotate, and manage cards in various ways. It includes advanced features such as selecting single or multiple cards, managing card positions (top, bottom, or random), and controlling music, sound effects, recording, and grid display settings.

## Table of Contents

1. Project Description
2. Team
3. Current Status
4. Setting Up the Project
5. Running Unit Tests
6. Credits for Sources
7. License

## Project Description

The uk.ac.aber.dcs.gp16.System.Card Manipulation Game allows players to interact with a deck of cards in dynamic and strategic ways. Players can:
- **Shuffle** the deck randomly.
- **Move cards** to the top, bottom, or a random position.
- **Flip, reveal, or rotate** single or multiple cards.
- **Select single or multiple cards** and perform actions on them.
- **Manage settings** such as music, sound effects, recording, and grid display through an accessible UI at any point during the game.

- **Objective**: Provide a flexible card manipulation system for strategic gameplay.
- **Challenges**: Designing an intuitive UI for multiple actions and maintaining game state consistency.
- **Controls**: Use mouse clicks or touch gestures for selecting and manipulating cards.

## Team

- **Project Leader (PL)**: Ewan Begley(ewb5)
- **Deputy Project Leader (DPL)**: Artem Diakov(ard38)
- **Quality Assurance Manager (QAM)**: Kacper Szymanczyk(kas149)
- **Deputy Quality Assurance Manager (DQAM)**: Kye Howard(kyh15)
- **Team Coach**: Yasir Saleem Shaikh(yss1)
- **Team Members**:
    - Kenu Sumanasiri(kes36)
    - Ranithu Yamasinghege(ray13)
    - Ryan Dunn(ryd15)
    - Thomas Newcombe(thn29)

## Current Status

- **Completed:**
    - DS1: UI preview (in slides) for US1-18
    - DS2: deployment diagram, package diagram, sequence diagram and pseudo code
    - US1: complete coding logic and UI, unit testing, system testing
    - US2: complete coding logic and UI, unit testing, system testing
    - US3: complete coding logic and UI, unit testing, system testing
    - US4: complete coding logic and UI, unit testing, system testing
    - US5: complete coding logic
    - US6: system test is written up but not tested
    - US7: partial coding logic and UI, system testing 
    - US8: partial coding logic and UI, system testing
    - US9: partial coding logic and UI, system testing
    - US10: partial coding logic and UI, system testing
    - US11: partial coding logic and UI, system testing
    - US12: partial coding logic and UI, system testing
    - US13: partial coding logic and UI, system testing
    - US18: complete coding logic and UI, unit testing, system testing
  
- **In Progress:**
    - DS2: UML diagram, Discussion of key data structures, Table mapping user stories, State diagram
    - Final report

- **Upcoming:**
  - no further updates

### Setting Up the Project

1. **Clone the Repository:**
   ```bash
   git clone git@gitlab.aber.ac.uk:ard38/group16.git
   cd card_Sandbox

2. Open the project in IntelliJ IDEA. If it's your first time opening it, IntelliJ should detect the Maven project automatically. Look for a pop-up in the bottom right corner prompting to import Maven or enable auto-import. Click **Import** or **Enable Auto-Import** to let IntelliJ set up the project.

3. **If the pop-up does not appear, or if it is accidentally closed or ignored:**
  - Navigate to **File > Project Structure > Project** and ensure the correct SDK is selected (Java 23 or higher is recommended).
  - Open the Maven tool window by going to **View > Tool Windows > Maven**.
  - In the Maven window (typically on the right sidebar), click the **Reload All Maven Projects** button (circular arrow icon) to manually import the project and download dependencies.

4. Confirm that Java is installed and configured in IntelliJ. If it is not, download it from the official JDK website and add it in **Project Structure > SDKs**.

5. Once Maven has finished resolving dependencies and indexing is complete, you can build and run the project using IntelliJ's **Run** button.

## Running Unit Tests

All unit tests are located in:  
`src/test/java/uk/ac/aber/dsc/gp16/System/`

### Recommended (Using IntelliJ IDEA)

Tests are easiest to run directly inside IntelliJ:

1. Navigate to any test class or method.
2. Click the green **Run** icon next to the class or method, or right-click the file and choose **Run**.
3. IntelliJ takes care of JavaFX and classpath handling automatically.

> **Note**: This is the recommended way, especially for tests involving JavaFX components, as Maven may cause issues with JavaFX initialization.

## Credits for Sources

- **Code**: Developed by the project team.
- **Images and Icons**:
  - Playing Cards:
    - [elvgames - Playing Cards Pixelart Asset Pack](https://elvgames.itch.io/playing-cards-pixelart-asset-pack)
    - [ddant1100 - TTRPG Legacy Cards 1](https://ddant1100.itch.io/ttrpg-legacy-cards-1)
    - [hazmat-game-studios - Hand Drawn Playing Cards](https://hazmat-game-studios.itch.io/hand-drawn-playing-cards)
    - [cazwolf - Pixel Fantasy Cards](https://cazwolf.itch.io/pixel-fantasy-cards)
  - Poker Table Background: Designed by [Freepik](https://www.freepik.com/free-vector/flat-design-poker-table-background_88532181.htm), used under a [Freepik License](https://www.freepik.com).
  - Icons: PNG images sourced from [PNGEgg #1](https://www.pngegg.com/en/png-crrve) and [PNGEgg #2](https://www.pngegg.com/en/png-czrqi).
- **Fonts**:
    - Font used: [Press Start 2P](https://fonts.google.com/specimen/Press+Start+2P) from Google Fonts.
- **Sound Effects and Music**: Licensed from [Freesound](https://freesound.org) and [OpenGameArt](https://opengameart.org), [Shuffling](https://www.youtube.com/watch?v=mGlJKooVPYM&ab_channel=HDSoundEffects), [SoundFX](https://www.youtube.com/watch?v=OHSUmbCtPd4&ab_channel=RoyaltyFreeSoundFX), [Background](youtube.com/watch?v=Q7HjxOAU5Kc&ab_channel=BreakingCopyright--RoyaltyFreeMusic).
- **UI Components**: Utilizes components from various open-source libraries.
- **Ideas and Inspiration**: Inspired by traditional card games and modern card manipulation mechanics.


## License

This project is licensed under the MIT License. See the [LICENSE.md](LICENSE) file for details.
