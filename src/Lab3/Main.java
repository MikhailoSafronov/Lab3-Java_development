package Lab3;

import java.util.Arrays;

/**
 * Головний клас програми.
 * Виконує створення масиву NPC, вивід інформації про них
 * та сортування за різними критеріями (ім'я, рівень).
 */
public class Main {

    /**
     * Точка входу в програму.
     * @param args аргументи командного рядка (не використовуються)
     */
    public static void main(String[] args) {

        // Створення масиву NPC з початковими даними
        NPC[] npcs = {
                new NPC(
                        "Тралл",
                        "Шаман, лідер Орди",
                        "Орк",
                        "Союзник",
                        70
                ),
                new NPC(
                        "Сільвана Вітрогін",
                        "Королева Банші",
                        "Нежить (ельф)",
                        "Ворог",
                        80
                ),
                new NPC(
                        "Джайна Праудмур",
                        "Маг, лідер Кірін-Тора",
                        "Людина",
                        "Союзник",
                        75
                ),
                new NPC(
                        "Артас Менетіл",
                        "Король-лич",
                        "Нежить (людина)",
                        "Ворог",
                        100
                ),
                new NPC(
                        "Андуїн Рінн",
                        "Король Штормграду",
                        "Людина",
                        "Союзник",
                        60
                )
        };

        // Виведення початкових даних
        for (NPC npc : npcs) {
            System.out.println(
                    npc.name + " | " +
                            npc.type + " | " +
                            npc.race + " | " +
                            npc.relationshipWithMe + " | " +
                            "Рівень: " + npc.level
            );
        }

        System.out.println();
        System.out.println("Масив після сортування:");

        // Сортування масиву за ім'ям
        Arrays.sort(npcs, (a, b) -> a.name.compareTo(b.name));
        System.out.println("За іменем: " + Arrays.toString(npcs));

        // Сортування масиву за рівнем
        Arrays.sort(npcs, (a, b) -> Integer.compare(a.level, b.level));
        System.out.println("За рівнем: " + Arrays.toString(npcs));
    }
}
