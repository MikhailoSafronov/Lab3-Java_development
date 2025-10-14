package Lab3;

/**
 * Клас NPC (Non-Player Character).
 * Використовується для зберігання інформації про персонажів.
 */
public class NPC {
    /** Ім'я персонажа */
    String name;

    /** Тип або опис (роль персонажа) */
    String type;

    /** Раса персонажа */
    String race;

    /** Стосунки з головним героєм (Союзник / Ворог) */
    String relationshipWithMe;

    /** Рівень персонажа */
    int level;

    /**
     * Конструктор класу NPC.
     *
     * @param name ім'я персонажа
     * @param type тип або роль
     * @param race раса
     * @param relationshipWithMe стосунки (союзник/ворог)
     * @param level рівень
     */
    NPC(String name, String type, String race, String relationshipWithMe, int level) {
        this.name = name;
        this.type = type;
        this.race = race;
        this.relationshipWithMe = relationshipWithMe;
        this.level = level;
    }

    /**
     * Повертає строкове представлення об'єкта.
     *
     * @return ім'я персонажа та його рівень
     */
    @Override
    public String toString() {
        return name + " (" + level + ")";
    }
}
