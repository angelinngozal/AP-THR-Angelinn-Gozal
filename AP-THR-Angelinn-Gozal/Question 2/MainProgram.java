public class MainProgram {

public static void main(String[] arguments) {

    try (java.util.Scanner inputScanner = new java.util.Scanner(System.in)) {
        String standUserName = inputScanner.nextLine();
        String namesLine = inputScanner.nextLine();

        String[] namesArray = namesLine.split(" ");

        java.util.Queue<String> nameQueue = new java.util.LinkedList<>();
        java.util.Stack<String> nameStack = new java.util.Stack<>();

        java.util.Collections.addAll(nameQueue, namesArray);

        Stand stand;

        if (standUserName.equalsIgnoreCase("Josuke")) {
            stand = new JosukeStand();
        } else if (standUserName.equalsIgnoreCase("Jotaro")) {
            stand = new JotaroStand();
        } else if (standUserName.equalsIgnoreCase("Okuyasu")) {
            stand = new OkuyasuStand();
        } else if (standUserName.equalsIgnoreCase("Koichi")) {
            stand = new KoichiStand();
        } else {
            stand = new RohanStand();
        }

        java.util.List<String> arrestedList = new java.util.ArrayList<>();

        while (!nameQueue.isEmpty()) {
            String currentName = nameQueue.poll();
            nameStack.push(currentName);

            if (stand.canExpose(currentName)) {
                arrestedList.add(currentName);
            }
        }

        if (arrestedList.isEmpty()) {
            System.out.println(standUserName + " exposed no one.");
        } else {
            System.out.println(standUserName + " exposed someone!");
        }

        System.out.println("Arrested: " + arrestedList);
    }
}

}

abstract class Stand {
public abstract boolean canExpose(String name);
}

class JosukeStand extends Stand {
@Override
public boolean canExpose(String name) {
return name.toLowerCase().startsWith("k");
}
}

class JotaroStand extends Stand {
@Override
public boolean canExpose(String name) {
return name.length() <= 3;
}
}

class OkuyasuStand extends Stand {
@Override
public boolean canExpose(String name) {
for (int index = 0; index < name.length() - 1; index++) {
if (name.charAt(index) == name.charAt(index + 1)) {
return true;
}
}
return false;
}
}

class KoichiStand extends Stand {
@Override
public boolean canExpose(String name) {
int vowelCount = 0;
String lowerCaseName = name.toLowerCase();

    for (int index = 0; index < lowerCaseName.length(); index++) {
        char character = lowerCaseName.charAt(index);
        if (character == 'a' || character == 'i' || character == 'u' || character == 'e' || character == 'o') {
            vowelCount++;
        }
    }

    return vowelCount >= 3;
}

}

class RohanStand extends Stand {
@Override
public boolean canExpose(String name) {
String reversedName = new StringBuilder(name).reverse().toString();
return name.equalsIgnoreCase(reversedName);
}
}