# Mini-Editeur AB

## Authors

1. [BAH Hadja Sory Binta (hbah)](https://gitlab2.istic.univ-rennes1.fr/hbah)
2. [AGBAHOLOU Romaric Armel (ragbaholou)](https://gitlab2.istic.univ-rennes1.fr/ragbaholou)

---

## Overview

The **Mini-Editeur AB** is a lightweight text editor project implemented in Java. It follows the Command design pattern and includes a Memento-based architecture to enable undo/redo functionalities and a macro recorder. The editor is structured into modular packages for clean separation of concerns, making it easy to extend and maintain.

The development process uses a spiral model to manage three successive versions:
1. **Version 1**: Provides the basic functionalities of the editor (inserting, deleting, selecting, etc.).
2. **Version 2**: Adds the ability to record and replay user actions.
3. **Version 3**: Introduces advanced undo/redo functionality with unlimited history, allowing the user to restore the editor's content to its initial state.

Each version is maintained on its own branch:
- **`Version 1`**: [branch v1](https://gitlab2.istic.univ-rennes1.fr/hbah/miniediteurab/-/tree/v1)
- **`Version 2`**: [branch v2](https://gitlab2.istic.univ-rennes1.fr/hbah/miniediteurab/-/tree/v2)
- **`Version 3`**: [branch v3](https://gitlab2.istic.univ-rennes1.fr/hbah/miniediteurab/-/tree/v3)

---

## File Structure

### 1. **`Editor`**
**File:** `fr.istic.aco.editor.Editor`

- **Purpose:**  
  Acts as the entry point for interacting with the Mini-Editeur. Manages overall application logic and ties together the various components such as commands, undo/redo functionality, and user interactions.

- **Key Logic:**  
  - Provides a seamless interface to execute commands such as insert, delete, cut, copy, paste, undo, and redo.
  - Integrates the `Recorder` for recording and replaying macros.

---

### 2. **`classes`**

**Files:**
- `EngineImpl.java`  
- `RecorderImpl.java`  
- `SelectionImpl.java`  
- `UndoManagerImpl.java`  
- `UserInterfaceImpl.java`

**Purpose:**  
Contains the core implementations of the main components of the editor:
- **EngineImpl:** Manages the text buffer and clipboard functionality.
- **RecorderImpl:** Handles recording and replaying of user command sequences.
- **SelectionImpl:** Manages selection ranges in the buffer.
- **UndoManagerImpl:** Implements undo/redo logic.
- **UserInterfaceImpl:** Simulates user interaction with the editor.

---

### 3. **`commands`**

**Files:**
- `Command.java` (interface)  
- `CopySelectedText.java`  
- `CutSelectedText.java`  
- `Delete.java`  
- `Exit.java`  
- `Insert.java`  
- `PasteClipboard.java`  
- `Redo.java`  
- `Replay.java`  
- `SelectionChange.java`  
- `Start.java`  
- `Stop.java`  
- `Undo.java`

**Purpose:**  
Implements the Command design pattern, where each file represents a discrete editor action:
- **Insert:** Inserts text at the current selection.
- **Delete:** Deletes the selected text.
- **Copy/Cut/Paste:** Clipboard operations.
- **Undo/Redo:** Allows reversing or reapplying changes.
- **Replay:** Replays recorded macros.

---

### 4. **`helpers`**

**Files:**
- `Pair.java`

**Purpose:**  
Provides utility classes for internal helper logic:
- **Pair:** Encapsulates a pair of objects for managing command and memento storage.

---

### 5. **`interfaces`**

**Files:**
- `Engine.java`  
- `Recorder.java`  
- `Selection.java`  
- `UndoManager.java`  
- `UserInterface.java`

**Purpose:**  
Defines interfaces for key components:
- **Engine:** Manages the text buffer, clipboard, and selection logic.
- **Recorder:** Handles command recording and playback.
- **UndoManager:** Provides undo/redo functionality.
- **UserInterface:** Abstracts user interaction with the editor.

---

### 6. **`mementos`**

**Files:**
- `CopyMemento.java`  
- `CutMemento.java`  
- `DeleteMemento.java`  
- `InsertMemento.java`  
- `PasteClipboardMemento.java`  
- `SelectionChangeMemento.java`

**Purpose:**  
Implements the Memento design pattern to capture and restore object states:
- Used by commands like `Undo`, `Redo`, and `Replay`.

---

### 7. **`tests`**

**Files:**  
- `EngineTest.java`  
- `RecorderImplTest.java`  
- `UndoManagerImplTest.java`  
- `UserInterfaceImplTest.java`

**Purpose:**  
Unit tests for verifying the functionality of each component in the Mini-Editeur.

---

## How It Works

1. **Command Design Pattern:**  
Each editor action is encapsulated as a `Command` object, enabling clear separation of logic and extensibility.

2. **Memento for Undo/Redo:**  
Commands save their state using `Mementos`, allowing seamless undo/redo and replay functionality.

3. **Macro Recording:**  
Users can record a sequence of commands, save it, and replay the macro at any time.

4. **User Interaction:**  
The `UserInterface` component allows simulated user inputs, which are then executed via corresponding commands.

---

## Getting Started

0. **Documentation**
Refer to the [Javadoc](https://gitlab2.istic.univ-rennes1.fr/hbah/miniediteurab/-/tree/main/docs) for detailed class and method documentation.

1. **Run the Application:**
   - Use an IDE like IntelliJ IDEA or Eclipse to open the project.
   - Ensure the required Java version (e.g., JDK 8+) is installed.
   - Execute the main `Editor` class.

2. **Run Tests:**
   - Navigate to the `tests` directory.
   - Use a testing framework like JUnit to execute all test cases.

3. **Use the Editor:**
   - Perform operations like `insert`, `delete`, `copy`, `cut`, `paste`, `undo`, and `redo` via commands.
   - Record and replay macros using `Start`, `Stop`, and `Replay` commands.

---
