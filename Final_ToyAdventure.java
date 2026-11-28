/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package final_toyadventure;

import java.util.Scanner;

/**
 * Final_ToyAdventure
 * A rhyming, text-based choose-your-own-adventure game built with AP CSA Units 1-4
 * (primitives, Strings, Scanner, conditionals, loops, and basic classes/methods).
 *
 * @author aramos2027
 */

/**
 * Stores all game variables so they can be updated by scenes and reset cleanly.
 */
class GameState {
    // Starting item booleans (only one can be true at a time)
    boolean withIris = false;
    boolean withStick = false;
    boolean withBasket = false;

    // Companion, item, and story flags
    boolean giveIris = false;
    boolean withBoy = false;
    boolean poisonKnowledge = false;
    boolean withBerries = false;
    boolean hasPoisonPie = false;
    boolean visitedScene3_3 = false;
    boolean visitedScene4 = false;

    // Ending trackers
    int irisEnding = 0;
    int hyacinEnding = 0;

    // Active scene and main loop flag
    String currentScene = "TITLE";
    boolean running = true;

    /**
     * Resets all game variables back to their starting defaults.
     */
    public void reset() {
        withIris = false;
        withStick = false;
        withBasket = false;

        giveIris = false;
        withBoy = false;
        poisonKnowledge = false;
        withBerries = false;
        hasPoisonPie = false;
        visitedScene3_3 = false;
        visitedScene4 = false;

        irisEnding = 0;
        hyacinEnding = 0;

        currentScene = "TITLE";
    }

    /**
     * Sets the chosen starting item to true and guarantees the other two are false.
     * @param itemChoice "1" for Iris, "2" for Stick, "3" for Basket
     */
    public void selectStartingItem(String itemChoice) {
        withIris = itemChoice.equals("1");
        withStick = itemChoice.equals("2");
        withBasket = itemChoice.equals("3");
    }
}

/**
 * Holds reusable text screens and the scene border helper.
 */
class StoryText {

    /**
     * Encloses any scene's narrative text in matching top and bottom borders.
     */
    public void printScene(String sceneText) {
        System.out.println("\n=====================================");
        System.out.println(sceneText.trim());
        System.out.println("=====================================");
    }

    /**
     * Prints clear instructions telling the user every valid command and how to play.
     */
    public void printInstructions() {
        printScene("""
                HOW TO PLAY & CONTROLS:

                - Type the NUMBER next to an option (e.g., 1, 2, 3, or 4)
                  and press ENTER to make your choice.
                - ?     : Open this Controls menu at any time
                - ok    : Close this Controls menu and return to the game
                - reset : Restart the game from the beginning (resets all items)
                - end   : Quit the program immediately""");
    }

    /**
     * Prints the opening title verse introducing the TOY, WIZARD, and CARPENTER.
     */
    public void printIntroText() {
        printScene("""
                There once was a TOY, a TOY made of wood,
                Brought to life by a WIZARD cloaked in a hood.
                With a grudge on the CARPENTER, bitter and deep,
                Over something the CARPENTER shouldn't have kept.

                So with box in his hands—and told not to peek—
                He sets out for the WIZARD he's destined to seek.
                A wind-up nutcracker, longing to know
                Why the WIZARD's dark magic had woken him so.""");
    }
}

/**
 * Safely reads user input as a String so invalid entries (like letters or blanks)
 * never crash the program.
 */
class InputHandler {

    /**
     * Loops until the user enters a valid option number (1 through maxOption)
     * or a global command (?, reset, end).
     */
    public String getMenuChoice(Scanner scanner, StoryText text, GameState state, int maxOption) {
        while (true) {
            System.out.print("Enter your choice (1-" + maxOption + ", or '?' for controls): ");
            String response = scanner.nextLine().trim();

            // Check global commands first
            if (response.equalsIgnoreCase("?")) {
                text.printInstructions();
                return handleControlsMenu(scanner, state);
            } else if (response.equalsIgnoreCase("reset")) {
                state.reset();
                System.out.println("\n[Game reset to defaults.]\n");
                return "RESET";
            } else if (response.equalsIgnoreCase("end")) {
                state.running = false;
                return "END";
            }

            // Validate against every valid option number from 1 to maxOption
            for (int i = 1; i <= maxOption; i++) {
                if (response.equals("" + i)) {
                    return response;
                }
            }

            System.out.println("Invalid input. Please enter a number from 1 to " + maxOption + ", or type '?' for controls.");
        }
    }

    /**
     * Keeps the player inside the Controls menu until they type "ok", "reset", or "end".
     */
    public String handleControlsMenu(Scanner scanner, GameState state) {
        while (true) {
            System.out.print("Type \"ok\" to close CONTROLS: ");
            String close = scanner.nextLine().trim();

            if (close.equalsIgnoreCase("ok")) {
                return "REPEAT";
            } else if (close.equalsIgnoreCase("reset")) {
                state.reset();
                System.out.println("\n[Game reset to defaults.]\n");
                return "RESET";
            } else if (close.equalsIgnoreCase("end")) {
                state.running = false;
                return "END";
            } else {
                System.out.println("Please type \"ok\" to return to the game, \"reset\" to restart, or \"end\" to quit.");
            }
        }
    }
}

/**
 * Contains a separate method for each scene and ending in the story.
 */
class SceneManager {

    public void runTitle(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printIntroText();
        System.out.println("[1] Play");
        System.out.println("[?] Controls | [end] Quit\n");

        String choice = input.getMenuChoice(scanner, text, state, 1);
        if (choice.equals("1")) {
            state.currentScene = "INTRO";
        }
    }

    public void runIntro(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                A wind-up nutcracker, carved out of wood,
                Was magicked to life by a WIZARD in a hood.
                The WIZARD held beef with the CARPENTER's name,
                For something once stolen—a secret of shame.

                A glowing dark note left a curse on the door:
                "Return what is mine, or you'll breathe nevermore!"
                The CARPENTER trembled and handed a box:
                "Give this to the WIZARD—don't break open its locks."

                Before the TOY leaves, he may take just one thing:""");

        System.out.println("[1] A yellow IRIS");
        System.out.println("[2] A long STICK");
        System.out.println("[3] A woven BASKET\n");

        String choice = input.getMenuChoice(scanner, text, state, 3);
        if (choice.equals("1") || choice.equals("2") || choice.equals("3")) {
            state.selectStartingItem(choice);
            state.currentScene = "INTRO_CONTINUE";
        }
    }

    public void runIntroContinue(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                With item in hand, the TOY stepped out the door,
                To search for the WIZARD and settle the score.
                Yet deep in his gears, a small question grew bright:
                Why wake a wood toy in the dead of the night?""");

        System.out.println("[1] Continue\n");

        String choice = input.getMenuChoice(scanner, text, state, 1);
        if (choice.equals("1")) {
            state.currentScene = "SCENE_2";
        }
    }

    public void runScene2(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                Lost deep in the woods where the tall shadows bend,
                The TOY met a crossroads that split at the end.
                The left path was trampled, quite recent and clear,
                While the right path lay tangled, forgotten, and drear.""");

        System.out.println("[1] Go left");
        System.out.println("[2] Go right\n");

        String choice = input.getMenuChoice(scanner, text, state, 2);
        if (choice.equals("1")) {
            state.currentScene = "SCENE_3_1";
        } else if (choice.equals("2")) {
            state.currentScene = "SCENE_3_2";
        }
    }

    public void runScene3_1(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                Along the left road, 'neath a canopy blue,
                Sat a BOY in a coat who was weeping right through.
                Alone in the forest, his shoulders shook wide,
                With nobody near him to stand by his side.""");

        System.out.println("[1] Talk to the Boy");
        System.out.println("[2] Keep moving forward\n");

        String choice = input.getMenuChoice(scanner, text, state, 2);
        if (choice.equals("1")) {
            state.currentScene = "SCENE_3_1_1";
        } else if (choice.equals("2")) {
            state.currentScene = "SCENE_3_2";
        }
    }

    public void runScene3_1_1(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                The BOY wiped his eyes: "My FATHER was kind,
                With wonders and stories that lit every mind.
                He made children smile, then vanished one day,
                And ran to these woods without much to say.\"""");

        System.out.println("[1] Invite the BOY to travel with him");

        int maxOption = 1;
        if (state.withIris) {
            System.out.println("[2] Give IRIS");
            maxOption = 2;
        }
        System.out.println();

        String choice = input.getMenuChoice(scanner, text, state, maxOption);
        if (choice.equals("1")) {
            text.printScene("""
                    The TOY held his hand out: "Come walk along too,
                    Perhaps in these woods we'll find FATHER for you.\"""");
            state.giveIris = false;
            state.withBoy = true;
            state.currentScene = "SCENE_3_2";
        } else if (choice.equals("2") && state.withIris) {
            text.printScene("""
                    The TOY gave the IRIS, a petal of gold:
                    "You won't be alone in this forest so cold.\"""");
            state.giveIris = true;
            state.withBoy = true;
            state.currentScene = "SCENE_3_2";
        }
    }

    public void runScene3_2(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        int eatOpt = -1;
        int walkOpt = -1;
        int basketOpt = -1;
        int handkerchiefOpt = -1;
        int nextNum = 1;

        if (!state.withBoy) {
            String sceneText = """
                    The TOY wandered deeper where wild brambles grew,
                    And spotted a bushel of berries in view.
                    A wooden-made toy shouldn't hunger at all,
                    Yet something about them still tempted his call.""";
            if (state.withBasket) {
                sceneText += "\nHe looked at his BASKET—it's woven and wide,\nA fine place to keep a few berries inside.";
            }
            text.printScene(sceneText);

            if (state.withIris) {
                walkOpt = nextNum;
                System.out.println("[" + walkOpt + "] Keep walking");
                nextNum++;
            } else {
                if (!state.poisonKnowledge) {
                    eatOpt = nextNum;
                    System.out.println("[" + eatOpt + "] Eat berries");
                    nextNum++;
                }
                walkOpt = nextNum;
                System.out.println("[" + walkOpt + "] Keep walking");
                nextNum++;
                if (state.withBasket) {
                    basketOpt = nextNum;
                    System.out.println("[" + basketOpt + "] Put berries in basket");
                    nextNum++;
                }
            }
        } else {
            String sceneText = """
                    The TOY and the BOY wandered deep in the trees,
                    And found a bright bushel of berries with ease.
                    The BOY felt quite famished, his stomach was tight,
                    Yet thought he could save them for later that night.""";
            if (state.withIris) {
                sceneText += "\nThe BOY drew a handkerchief, folded and neat,\nJust big enough there for one person's sweet treat.";
            }
            text.printScene(sceneText);

            if (!state.poisonKnowledge) {
                eatOpt = nextNum;
                System.out.println("[" + eatOpt + "] Eat berries");
                nextNum++;
            }
            walkOpt = nextNum;
            System.out.println("[" + walkOpt + "] Keep walking");
            nextNum++;
            if (state.withBasket) {
                basketOpt = nextNum;
                System.out.println("[" + basketOpt + "] Put berries in basket");
                nextNum++;
            }
            if (state.withIris) {
                handkerchiefOpt = nextNum;
                System.out.println("[" + handkerchiefOpt + "] Put berries in handkerchief");
                nextNum++;
            }
        }
        System.out.println();

        int maxOption = nextNum - 1;
        String choice = input.getMenuChoice(scanner, text, state, maxOption);

        if (eatOpt != -1 && choice.equals("" + eatOpt)) {
            state.currentScene = "SCENE_3_2_1";
        } else if (walkOpt != -1 && choice.equals("" + walkOpt)) {
            state.currentScene = "SCENE_4";
        } else if (basketOpt != -1 && choice.equals("" + basketOpt)) {
            if (state.withBoy) {
                state.withBerries = true;
            }
            state.currentScene = "SCENE_3_2_3";
        } else if (handkerchiefOpt != -1 && choice.equals("" + handkerchiefOpt)) {
            state.irisEnding = 1;
            state.currentScene = "SCENE_3_2_3";
        }
    }

    public void runScene3_2_1(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        if (!state.withBoy) {
            text.printScene("""
                    A heaviness fell as the TOY clasped his head,
                    His painted eyes drooping like weights made of lead.
                    Far off in the distance, a voice seemed to call—
                    The CARPENTER's voice, echoing over it all.""");

            System.out.println("[1] Say the CARPENTER's name");
            System.out.println("[2] Stay silent\n");

            String choice = input.getMenuChoice(scanner, text, state, 2);
            if (choice.equals("1")) {
                text.printScene("""
                        He whispered the CARPENTER's name to the air,
                        Heard leaves softly rustle, then blacked out right there.""");
                state.poisonKnowledge = true;
                state.currentScene = "SCENE_3_3";
            } else if (choice.equals("2")) {
                state.currentScene = "SCENE_3_2_1_SILENT";
            }
        } else {
            String sceneText = """
                    Both TOY and the BOY felt a terrible ache,
                    Their knees growing heavy, their visions a-shake.""";
            if (state.withIris) {
                sceneText += "\nThe BOY dropped down first to the moss on the ground,\nLeaving the TOY with no comfort around.";
            }
            text.printScene(sceneText);

            System.out.println("[1] Say the CARPENTER's name");
            System.out.println("[2] Stay silent\n");

            String choice = input.getMenuChoice(scanner, text, state, 2);
            if (choice.equals("1")) {
                text.printScene("""
                        He called for his maker, the CARPENTER's name,
                        Heard rustling leaves as the dark softly came.""");
                state.poisonKnowledge = true;
                state.currentScene = "SCENE_3_3";
            } else if (choice.equals("2")) {
                String silentText = "The BOY's heavy eyelids fell shut to the night.";
                if (state.irisEnding == 1) {
                    silentText += "\nThen gently he nudged you back into the light.";
                }
                text.printScene(silentText);
                state.poisonKnowledge = true;
                state.currentScene = "SCENE_3_3";
            }
        }
    }

    public void runScene3_2_1_Silent(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                The TOY blinked awake on a path strange and new,
                Now knowing those berries were poisonous brew.""");

        System.out.println("[1] Continue\n");

        String choice = input.getMenuChoice(scanner, text, state, 1);
        if (choice.equals("1")) {
            state.poisonKnowledge = true;
            state.currentScene = "SCENE_3_1";
        }
    }

    public void runScene3_2_3(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        if (state.irisEnding == 1) {
            text.printScene("""
                    They tied up the berries in cloth white and neat,
                    Enough for one soul to partake of the sweet.
                    With bundle secured, they moved on through the trees,
                    Toward the sound of a river carried on breeze.""");
        } else {
            text.printScene("""
                    The berries were packed in the basket with care,
                    A harvest of wildwood to carry from there.
                    They stepped from the brambles and followed the ground,
                    Where rushing cold water made an echoing sound.""");
        }
        System.out.println("[1] Continue\n");

        String choice = input.getMenuChoice(scanner, text, state, 1);
        if (choice.equals("1")) {
            state.currentScene = "SCENE_4";
        }
    }

    public void runScene3_3(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        state.visitedScene3_3 = true;

        String introText;
        if (state.withBoy) {
            introText = """
                    The TOY and the BOY woke inside a strange room,
                    Where three hooded WITCHES stirred pots in the gloom.
                    They feared they were trapped in a wicked old snare,
                    With bubbling cauldrons and herbs in the air.""";
        } else {
            introText = """
                    The TOY woke alone in a crooked old room,
                    Where three hooded WITCHES stirred pots in the gloom.
                    He feared he was trapped in a wicked old snare,
                    With bubbling cauldrons and herbs in the air.""";
        }

        // Branch 1: Basket of berries allows poisoning the witches
        if (state.withBerries) {
            introText += "\n\nThe basket of berries still sat by his knee—\nA chance to slip poison and try to break free!";
            text.printScene(introText);
            System.out.println("[1] Poison the witches' stew");
            System.out.println("[2] Wait and see what they're really making\n");

            String choice = input.getMenuChoice(scanner, text, state, 2);
            if (choice.equals("1")) {
                text.printScene("""
                        He tossed in the berries; the three fell asleep,
                        And out through the doorway they hurried to creep!""");
                state.withBerries = false;
                state.currentScene = state.visitedScene4 ? "SCENE_5" : "SCENE_4";
                return;
            } else if (!choice.equals("2")) {
                return;
            }
        } else {
            text.printScene(introText);
        }

        // Otherwise, learn the witches are kind bakers
        String witchesText = """
                The witches just laughed—they weren't evil at all!
                They only baked pastries and sweets in their hall.""";

        // Branch 2: Handkerchief of berries makes the Poisoned Pie
        if (state.irisEnding == 1) {
            state.hasPoisonPie = true;
            witchesText += """

                    They took the small cloth of wild berries and smiled,
                    And baked a soft PIE that was drowsy and mild—
                    A pie that brings dreams both peaceful and deep,
                    To lull any heart to a slumbering sleep.""";
        }

        // Branch 3: Boy talks about magic (sets irisEnding = 2 or hyacinEnding = 1)
        if (state.withBoy) {
            witchesText += """


                    The BOY's eyes lit up at each shimmering spell:
                    "In town, magic's banned—I could never cast well!
                    My dad and I brewed little charms in the past!"
                    He looked at the TOY, hoping friendship would last.""";
            text.printScene(witchesText);

            System.out.println("[1] Say his interest in magic is weird");
            System.out.println("[2] Say his interest in magic is cool\n");

            String choice = input.getMenuChoice(scanner, text, state, 2);
            if (choice.equals("1")) {
                text.printScene("""
                        "That's weird," said the TOY, and the BOY's smile fell,
                        His gaze turning cold as he stepped from the spell.""");
                if (state.irisEnding == 1) {
                    state.irisEnding = 2;
                }
            } else if (choice.equals("2")) {
                text.printScene("""
                        "That's cool!" said the TOY, and the BOY beamed with pride,
                        Delighted to have such a friend by his side.""");
                state.hyacinEnding = 1;
            } else {
                return;
            }
        } else {
            text.printScene(witchesText);
            System.out.println("[1] Thank the witches and head out\n");
            String choice = input.getMenuChoice(scanner, text, state, 1);
            if (!choice.equals("1")) {
                return;
            }
        }

        // Route depending on whether they already visited the river
        if (state.visitedScene4) {
            text.printScene("""
                    The witches then guided them over the span,
                    Right across the old bridge where the mountain began.""");
            state.currentScene = "SCENE_5";
        } else {
            text.printScene("""
                    They bid the three witches a warm-hearted bye,
                    And walked till a river appeared to the eye.""");
            state.currentScene = "SCENE_4";
        }
    }

    public void runScene4(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        state.visitedScene4 = true;

        text.printScene("""
                A wide rushing river cut straight through the land,
                A small wooden rowboat lay moored on the sand.
                Far off in the distance, a bridge stretched on high,
                Where three hooded figures were crossing the sky.""");

        System.out.println("[1] Paddle to the other side");
        System.out.println("[2] Walk to the bridge in the distance\n");

        String choice = input.getMenuChoice(scanner, text, state, 2);
        if (choice.equals("1")) {
            state.currentScene = "SCENE_4_1";
        } else if (choice.equals("2")) {
            if (state.visitedScene3_3) {
                text.printScene("""
                        They waved to the witches and crossed the high span,
                        Straight onto the path where the mountain began.""");
                state.currentScene = "SCENE_5";
            } else {
                state.currentScene = "SCENE_3_3";
            }
        }
    }

    public void runScene4_1(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        if (state.visitedScene3_3) {
            text.printScene("""
                    They rowed with their might through the foaming white spray,
                    And landed ashore on the opposite bay!""");
            System.out.println("[1] Continue\n");

            String choice = input.getMenuChoice(scanner, text, state, 1);
            if (choice.equals("1")) {
                state.currentScene = "SCENE_5";
            }
        } else if (state.withStick) {
            text.printScene("""
                    Mid-river, a crack split the floor of the boat,
                    Cold water poured in—they could barely stay afloat!
                    The TOY gripped his STICK as the current grew strong:
                    It fit the small hole if he jammed it along!""");

            System.out.println("[1] Plug the hole with the STICK and row across");
            System.out.println("[2] Ignore it and keep rowing faster\n");

            String choice = input.getMenuChoice(scanner, text, state, 2);
            if (choice.equals("1")) {
                text.printScene("""
                        He wedged the long STICK tight inside of the leak,
                        And paddled ashore to the foot of the peak!""");
                state.currentScene = "SCENE_5";
            } else if (choice.equals("2")) {
                text.printScene("""
                        The river swept hard, pulling oars from their grasp,
                        They slammed on the bridge and passed out with a gasp!""");
                state.currentScene = "SCENE_3_3";
            }
        } else {
            text.printScene("""
                    They rowed just as fast as their arms could endure,
                    Yet caught in the current, the boat spun unsure.
                    They struck the low bridge with a thunderous crack,
                    And drifted away as the world faded black.""");
            System.out.println("[1] Continue\n");

            String choice = input.getMenuChoice(scanner, text, state, 1);
            if (choice.equals("1")) {
                state.currentScene = "SCENE_3_3";
            }
        }
    }

    public void runScene5(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                A steep mountain trail climbed up into the gray,
                Dark storm clouds were gathering fast on the way.
                The wind started howling, the thunder rolled near—
                They'd have to decide how to face what was here.""");

        System.out.println("[1] Wait the storm out");
        System.out.println("[2] Try to beat the storm\n");

        String choice = input.getMenuChoice(scanner, text, state, 2);
        if (choice.equals("1")) {
            if (state.withBoy) {
                text.printScene("""
                        Beneath a dry ledge, the BOY softly confessed:
                        "I like being with you—this journey's the best.
                        My dad hates the CARPENTER's craft, it is true;
                        He sent me to kidnap a toy just like you...
                        Yet I couldn't do it—my heart wouldn't bend.\"""");

                System.out.println("[1] Say you're glad to be alive with him");
                System.out.println("[2] Walk away with the package into the storm\n");

                String chatChoice = input.getMenuChoice(scanner, text, state, 2);
                if (chatChoice.equals("1")) {
                    state.hyacinEnding = 2;
                    if (state.irisEnding == 1) {
                        state.hyacinEnding = 3;
                        text.printScene("""
                                "I'm glad I'm alive just to walk here with you!"
                                The BOY's tears fell warm, and their friendship rang true.
                                Together they climbed as the storm broke apart,
                                Ready to soften the WIZARD's dark heart.""");
                        state.currentScene = "ENDING_HYACINTH";
                    } else {
                        text.printScene("""
                                "I'm glad I'm alive just to walk here with you!"
                                The storm passed them by, and the mountain came through.""");
                        state.currentScene = "SCENE_6";
                    }
                } else if (chatChoice.equals("2")) {
                    if (state.irisEnding == 2) {
                        state.irisEnding = 3;
                    }
                    state.currentScene = "SCENE_5_STORM";
                }
            } else {
                text.printScene("""
                        The TOY waited quietly under a pine,
                        Then climbed up the peak to the WIZARD's dark shrine.""");
                state.currentScene = "SCENE_6";
            }
        } else if (choice.equals("2")) {
            state.currentScene = "SCENE_5_STORM";
        }
    }

    public void runScene5_Storm(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        if (state.irisEnding == 3) {
            text.printScene("""
                    They raced through the rain as the gale whipped around,
                    The box turned all soggy, its paper unbound.
                    The wet lid was loose—just a peek, just a pry,
                    To see what the CARPENTER hid from the sky.""");

            System.out.println("[1] Open the package");
            System.out.println("[2] Leave it closed and go to the shrine\n");

            String choice = input.getMenuChoice(scanner, text, state, 2);
            if (choice.equals("1")) {
                state.irisEnding = 4;
                text.printScene("""
                        He peeled back the paper—inside lay a flame:
                        A small silver LIGHTER engraved with a name.""");
                state.currentScene = "ENDING_IRIS";
            } else if (choice.equals("2")) {
                state.currentScene = "SCENE_6";
            }
        } else {
            text.printScene("""
                    They raced through the rain as the gale whipped around,
                    The box turned all soggy, its paper unbound.
                    They held the wet package tight under their chin,
                    And marched to the shrine where the WIZARD stayed in.""");

            System.out.println("[1] Continue to the shrine\n");

            String choice = input.getMenuChoice(scanner, text, state, 1);
            if (choice.equals("1")) {
                state.currentScene = "SCENE_6";
            }
        }
    }

    public void runScene6(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                They pushed the shrine door with a shuddering creak,
                And there stood the WIZARD, shadowed and bleak.
                He flicked up a LIGHTER, a spark in his eye,
                About to set fire to the TOY standing by!""");

        System.out.println("[1] Run away");
        System.out.println("[2] Shield the BOY\n");

        String choice = input.getMenuChoice(scanner, text, state, 2);
        if (choice.equals("1")) {
            state.currentScene = "ENDING_NORMAL";
        } else if (choice.equals("2")) {
            if (state.withBoy && state.hyacinEnding == 2 && state.irisEnding == 1) {
                state.hyacinEnding = 3;
                state.currentScene = "ENDING_HYACINTH";
            } else {
                state.currentScene = "ENDING_NORMAL";
            }
        }
    }

    public void runEndingNormal(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        String endingText = """
                ENDING 1: NORMAL ENDING

                They left the small box on the doorstep of stone,
                And turned from the shrine to walk onward alone.""";

        if (state.withBoy) {
            endingText += """

                    The BOY softly sighed: "That's my father in there—
                    Though he left me behind, I still wish him good care."
                    They parted their ways: to the baker's went he,
                    While the TOY hurried home where his maker would be.""";
        } else {
            endingText += """

                    The TOY hurried down from the cold mountain crest,
                    Returning at last to the home he knew best.""";
        }

        endingText += """

                The CARPENTER healed from the curse of the night,
                And the TOY turned a real boy, alive in the light.""";

        text.printScene(endingText);
        System.out.println("[1] Play Again (or type \"end\" to quit)\n");

        String choice = input.getMenuChoice(scanner, text, state, 1);
        if (choice.equals("1")) {
            state.reset();
        }
    }

    public void runEndingHyacinth(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                ENDING 2: HYACINTH ENDING

                No battle broke out at the top of the steep—
                Just a WIZARD whose heart had been wounded too deep.
                Rejected by townsfolk, he'd hidden away,
                Till his son and the TOY brought the light of the day.

                The CARPENTER followed, and opened the box:
                A WAND from their youth, free of curses and locks—
                A token of friendship they'd shared long before,
                Now mended and bright as it had been of yore.

                The WIZARD saw then he need never do ill,
                For his son, his old friend, and the TOY loved him still.""");

        System.out.println("[1] Play Again (or type \"end\" to quit)\n");

        String choice = input.getMenuChoice(scanner, text, state, 1);
        if (choice.equals("1")) {
            state.reset();
        }
    }

    public void runEndingIris(Scanner scanner, StoryText text, InputHandler input, GameState state) {
        text.printScene("""
                ENDING 3: IRIS ENDING

                They climbed up the cliff to the WIZARD's lone hall,
                Where he sat in his exile, regretful of all.
                The BOY acted sweet, offering up the soft PIE—
                The WIZARD felt guilt, took a bite, and closed eye.

                While his father slept deep, the BOY struck the small flame
                From the LIGHTER inside, near a dusty old frame
                Of the WIZARD and CARPENTER smiling in youth—
                Then fireworks burst through the shrine and the roof!

                They ran out and held each other's hands in the glow,
                As the TOY felt his wind-up gears fading out slow.
                "All returns as it was," said the BOY through the spark:
                "We'll never have met, and no magic will mark
                The normal new life I will live from this day."
                And the TOY closed his eyes as the light slipped away.""");

        System.out.println("[1] Play Again (or type \"end\" to quit)\n");

        String choice = input.getMenuChoice(scanner, text, state, 1);
        if (choice.equals("1")) {
            state.reset();
        }
    }
}

public class Final_ToyAdventure {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StoryText text = new StoryText();
        GameState state = new GameState();
        InputHandler input = new InputHandler();
        SceneManager scenes = new SceneManager();

        // Main game loop: routes to the active scene until the player types "end"
        while (state.running) {
            if (state.currentScene.equals("TITLE")) {
                scenes.runTitle(scanner, text, input, state);
            } else if (state.currentScene.equals("INTRO")) {
                scenes.runIntro(scanner, text, input, state);
            } else if (state.currentScene.equals("INTRO_CONTINUE")) {
                scenes.runIntroContinue(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_2")) {
                scenes.runScene2(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_3_1")) {
                scenes.runScene3_1(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_3_1_1")) {
                scenes.runScene3_1_1(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_3_2")) {
                scenes.runScene3_2(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_3_2_1")) {
                scenes.runScene3_2_1(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_3_2_1_SILENT")) {
                scenes.runScene3_2_1_Silent(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_3_2_3")) {
                scenes.runScene3_2_3(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_3_3")) {
                scenes.runScene3_3(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_4")) {
                scenes.runScene4(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_4_1")) {
                scenes.runScene4_1(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_5")) {
                scenes.runScene5(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_5_STORM")) {
                scenes.runScene5_Storm(scanner, text, input, state);
            } else if (state.currentScene.equals("SCENE_6")) {
                scenes.runScene6(scanner, text, input, state);
            } else if (state.currentScene.equals("ENDING_NORMAL")) {
                scenes.runEndingNormal(scanner, text, input, state);
            } else if (state.currentScene.equals("ENDING_HYACINTH")) {
                scenes.runEndingHyacinth(scanner, text, input, state);
            } else if (state.currentScene.equals("ENDING_IRIS")) {
                scenes.runEndingIris(scanner, text, input, state);
            }
        }

        scanner.close();
        System.out.println("Program ended. Thanks for playing!");
    }
}