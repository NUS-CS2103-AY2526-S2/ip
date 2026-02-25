Use of AI for GUI Improvements

I used an AI assistant to help refine the visual design and usability of my JavaFX graphical user interface. The AI was not used to generate the core application logic or task-management functionality. Instead, it served primarily as a design consultant to improve layout efficiency, readability, and visual consistency.

First, I provided the assistant with screenshots of my existing GUI and described my goal of making the interface more space-efficient, since the application window typically occupies only a small portion of the screen while bot responses may contain long text. Based on this, the AI suggested adjustments to layout structure, including reducing avatar sizes, tightening padding between components, improving alignment of chat bubbles, and ensuring the scroll container expands properly to use available width. These recommendations helped reduce wasted background space and improve message density.

Second, the AI advised on typography and styling choices. It recommended using a consistent font size hierarchy, rounded chat bubbles, improved colour contrast between user and bot messages, and CSS-based styling rather than inline formatting. I implemented these ideas manually in my JavaFX CSS file, adapting the suggestions where necessary to match JavaFX’s -fx- styling system.

Finally, I reviewed all AI suggestions critically and only adopted changes that I understood and could maintain. I adjusted several values (such as padding, widths, and colours) through trial-and-error testing inside my own project environment to ensure the final GUI remained readable and compatible with my existing codebase.

Overall, AI was used as a UI design aid and productivity tool, while all integration, testing, and final implementation decisions were performed by me.