package krex;

/**
 * Enumerates all supported command types that can be parsed from user input.
 * Each value corresponds to a distinct user action recognised by the Krex chatbot.
 */
public enum CommandType {
    BYE,
    LIST,
    TODO,
    DEADLINE,
    EVENT,
    MARK,
    UNMARK,
    DELETE,
    FIND
}
