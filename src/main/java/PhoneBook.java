import java.util.HashMap;
import java.util.Map;

public class PhoneBook {
    private final Map<String, String> nameToNumber = new HashMap<>();
    private final Map<String, String> numberToName = new HashMap<>();

    public int add(String name, String number) {
        if (nameToNumber.containsKey(name)) {
            // Имя уже существует — не добавляем
            return nameToNumber.size();
        }
        nameToNumber.put(name, number);
        numberToName.put(number, name);
        return nameToNumber.size();
    }

    public String findByNumber(String number) {
        return null;
    }
}
