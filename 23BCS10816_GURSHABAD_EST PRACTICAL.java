import java.util.*;

class Card {
    private String symbol; // e.g. Hearts, Spades, Diamonds, Clubs
    private String value;  // e.g. A, 2, 3, ... , K

    public Card(String symbol, String value) {
        this.symbol = symbol;
        this.value = value;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value + " of " + symbol;
    }
}

public class CardCollectionFinder {
    public static void main(String[] args) {
        // Step 1: Create a list to store all cards
        List<Card> cards = new ArrayList<>();

        // Step 2: Define possible symbols and values
        String[] symbols = {"Hearts", "Spades", "Clubs", "Diamonds"};
        String[] values = {"A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K"};

        // Step 3: Generate the deck of cards
        for (String symbol : symbols) {
            for (String value : values) {
                cards.add(new Card(symbol, value));
            }
        }

        // Step 4: Ask user for a symbol to search
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter symbol to find (Hearts / Spades / Clubs / Diamonds): ");
        String searchSymbol = sc.nextLine().trim();

        // Step 5: Use Collections to filter all cards of that symbol
        List<Card> result = new ArrayList<>();
        for (Card c : cards) {
            if (c.getSymbol().equalsIgnoreCase(searchSymbol)) {
                result.add(c);
            }
        }

        // Step 6: Display the result
        if (result.isEmpty()) {
            System.out.println("No cards found for symbol: " + searchSymbol);
        } else {
            System.out.println("Cards found for " + searchSymbol + ":");
            for (Card c : result) {
                System.out.println(" - " + c);
            }
        }

        sc.close();
    }
}
